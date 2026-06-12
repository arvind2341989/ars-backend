package com.codegnan.app.arsbackend.resource;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Component
@RestController
@Path("/ars")
public class ArsResource {
	@GET
	@Path("/greet")
	public String greeting() {
		return "Hello";
	}
}