package com.office.library.user.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

@Repository
public class UserMemberDao {

	final private String CLASS_NAME = "[UserMemberDao]";
	
	final private JdbcTemplate jdbcTemplate;
	final private PasswordEncoder passwordEncoder;
	
	
	@Autowired
	public UserMemberDao(JdbcTemplate jdbcTemplate,PasswordEncoder passwordEncoder ) {
		this.jdbcTemplate = jdbcTemplate;
		this.passwordEncoder = passwordEncoder;
	}
}
