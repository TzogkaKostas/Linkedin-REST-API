package com.example.linkedin.MapStruct.DTO;

public class MultimediaDto {
    private Integer multimediaId;
    private String multimediaPath;

    public MultimediaDto(String multimediaPath) {
        this.multimediaPath = multimediaPath;
    }

    public Integer getMultimediaId() {
        return multimediaId;
    }

    public void setMultimediaId(Integer multimediaId) {
        this.multimediaId = multimediaId;
    }

    public String getMultimediaPath() {
        return multimediaPath;
    }

    public void setMultimediaPath(String multimediaPath) {
        this.multimediaPath = multimediaPath;
    }
}
