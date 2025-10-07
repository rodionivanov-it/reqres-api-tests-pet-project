package org.truenvy.reqres.rest.models.responses.users.get;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record Meta(
        @JsonProperty("powered_by") String poweredBy,
        @JsonProperty("upgrade_url") String upgradeUrl,
        @JsonProperty("docs_url") String docsUrl,
        @JsonProperty("template_gallery") String templateGallery,
        String message,
        List<String> features,
        @JsonProperty("upgrade_cta") String upgradeCta
) {
}
