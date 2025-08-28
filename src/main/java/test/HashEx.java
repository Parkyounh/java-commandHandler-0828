package test;

import java.util.HashMap;
import java.util.Map;

class User{
	String name;
	String phone;
	public User(String name, String phone) {
		super();
		this.name = name;
		this.phone = phone;
	}
	
}

public class HashEx {
	public static void main(String[] args) {
		Map<String, User> map = new HashMap<>();
		map.put("100",new User("홍길동","010-0000-0000"));
		map.put("200",new User("김광규","010-1000-0000"));
		map.put("300",new User("박하나","010-2000-0000"));
		
		System.out.println(map.get("200").name);
		System.out.println(map.get("200").phone);
	}
}
