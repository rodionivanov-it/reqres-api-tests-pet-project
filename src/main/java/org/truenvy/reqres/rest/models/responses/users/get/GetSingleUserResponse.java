package org.truenvy.reqres.rest.models.responses.users.get;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GetSingleUserResponse(
	UserData data,
	Support support,
	@JsonProperty("_meta") Meta meta
) {
}
