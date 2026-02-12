package com.sugarfit.template.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DataRequest {
    @JsonProperty("userId")
    private String userId;

    @JsonProperty("value")
    private String value;

}
