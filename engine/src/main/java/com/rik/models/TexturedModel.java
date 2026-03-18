package com.rik.models;

import com.rik.textures.ModelTexture;
import com.rik.models.RawModel;

public class TexturedModel {
    
    private RawModel rawModel;
    private ModelTexture texture;
    
    public TexturedModel(RawModel model, ModelTexture texture){
        this.rawModel = model;
        this.texture = texture;
    }

    public RawModel getRawModel() {
        return rawModel;
    }

    public ModelTexture getTexture() {
        return texture;
    }
}