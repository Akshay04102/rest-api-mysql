package com.akshay.rest.webservices.restful_web_services.user;

import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.akshay.rest.webservices.restful_web_services.jpa.PostRepository;
import com.akshay.rest.webservices.restful_web_services.jpa.UserRepository;

import jakarta.validation.Valid;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
public class UserResourceJpa {

	@Autowired
	private MessageSource messagesource;

	@Autowired
	private UserDaoService service;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PostRepository postRepository;

	@GetMapping("users")
	public List<User> retireveAllUser() {
		return userRepository.findAll();
	}

//	@GetMapping("users/{id}")
//	public User retireveUser(@PathVariable int id){
//		return service.findOnePredicate(id);
//	}

//	@GetMapping("users/{id}")
//	public User retireveUser(@PathVariable int id){
//		if(service.finOne(id) == null) {
//		 throw new UserNotFoundException("id: "+ id);
//		}
//		return service.finOne(id);
//	}

//	@PostMapping("users")
//	public void createUser(@RequestBody User user) {
//	   service.save(user);
//	}

	@PostMapping("users")
	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
		User saveUser = userRepository.save(user);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest() // base: http://localhost:8080/users
				.path("/{id}") // adds /{id} to the path
				.buildAndExpand(saveUser.getId()) // replaces {id} with actual ID
				.toUri(); // converts to a URI object

		return ResponseEntity.created(location).build();
	}

//	Why do this?
//			This follows REST best practices — when you create something, you return:
//
//			201 Created status
//
//			A Location header so the client knows where to find the newly created resource.

	@DeleteMapping("/users/{id}")
	public void deleteSingleUser(@PathVariable int id) {
		userRepository.deleteById(id);
	}

	@GetMapping("/good-international")
	public String tryingInternalization() {
		// 👉 LocaleContextHolder is a Spring utility that automatically detects the
		// current locale of the request.
		// If the request has a header Accept-Language: fr, the locale will be fr.
//If it has Accept-Language: de, the locale will be de.
//If no header is provided, it uses the default locale (usually English or system default).
		Locale locale = LocaleContextHolder.getLocale();
		return messagesource.getMessage("good.morning.message", null, "Default Message", locale);

	}

	// Hateos
	@GetMapping(value = "/users/{id}")
	public EntityModel<User> retireveUserUsingHateos(@PathVariable int id) {
		Optional<User> user = userRepository.findById(id);
		if (user.isEmpty()) {
			throw new UserNotFoundException("id: " + id);
		}

		EntityModel<User> entitymodel = EntityModel.of(user.get()); // Wraps the found user object inside an
																	// EntityModel.
		// So now instead of just returning the user, you have a container that can hold
		// both the user and links.
		WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retireveAllUser()); // retireveAllUser is basicalyy
																						// method with link user so it
																						// give us link like -
																						// localthost//8080/users
		entitymodel.add(link.withRel("all-user")); // link name
		return entitymodel;
	}

	// post method
	@GetMapping("/users/{id}/post")
	public List<Post> retireveAllPostForAUser(@PathVariable int id) {
		Optional<User> user = userRepository.findById(id);
		if (user.isEmpty()) {
			throw new UserNotFoundException("id: " + id);
		}
		return user.get().getPost();

	}

	@PostMapping("/users/{id}/post")
	public ResponseEntity<Post> createPostForAUser(@PathVariable int id, @Valid @RequestBody Post post) {
		Optional<User> user = userRepository.findById(id);
		if (user.isEmpty()) {
			throw new UserNotFoundException("id: " + id);
		}
		post.setUser(user.get()); // this post is from requestbody This line links the new post to the user we
									// just found.
		Post savedPost = postRepository.save(post);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest() // base: http://localhost:8080/users
				.path("/{id}") // adds /{id} to the path
				.buildAndExpand(savedPost.getId()) // replaces {id} with actual ID
				.toUri(); // converts to a URI object

		return ResponseEntity.created(location).build();
	}

}
