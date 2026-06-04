package com.empmanagement.database.credentials;

public class DbCredentials {
	private String username;
	private String password;
	private String url;
	
	public DbCredentials(String u,String p,String ur) {
		username=u;
		password=p;
		url=ur;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public String getUrl() {
		return url;
	}
	
	
}
