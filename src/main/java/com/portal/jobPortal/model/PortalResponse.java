package com.portal.jobPortal.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PortalResponse {

    @JsonProperty(value = "users")
    private List<User> userList;

    @JsonProperty(value = "cardList")
    private List<Card> cards;

    @Builder.Default
    private String responseCode = "";

    @Builder.Default
    private String responseMessage = "";
}
