package com.alatka.messages.admin.model.message;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

@Schema(description = "报文构建请求实体")
public class MessageBuildReq {

    @Schema(description = "uri集合", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    private List<String> uris;

    @Schema(description = "部署/回退", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    private String type;

    public List<String> getUris() {
        return uris;
    }

    public void setUris(List<String> uris) {
        this.uris = uris;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
