package com.akshay.rest.webservices.restful_web_services.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Service
public class UserDaoService {

	private static List<User> users = new ArrayList<>();
	private static int count = 0;

	static {
		users.add(new User(count++, "Akshay", LocalDate.now().minusYears(24)));
		users.add(new User(count++, "Harshad", LocalDate.now().minusYears(24)));
		users.add(new User(count++, "Jadhav", LocalDate.now().minusYears(23)));
	}

	public List<User> findAll() {
		return users;
	}

	public User finOne(int id) {
		for (User el : users) {
			if (el.getId() == id) {
				return el;
			}
		}
		return null;
	}
	// or
//	public User findOnePredicate(int id) {
//		Predicate<? super User> predicate = user -> user.getId() == id; 
//		return users.stream().filter(predicate).findFirst().get();
//	}

	public User save(User user) {
		user.setId(count++);
		users.add(user);
		return user;
	}

	public void delete(int id) {
		users.removeIf(el -> el.getId() == id);
	}

}
