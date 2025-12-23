package org.truenvy.reqres.rest.models.requests.users;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RequestUser {
	private String name;
	private String job;
}
