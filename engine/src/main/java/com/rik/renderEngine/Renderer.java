package com.rik.renderEngine;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13; // New Import
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import com.rik.models.TexturedModel; // New Import
import com.rik.models.RawModel;

public class Renderer {
    
    public void prepare() {
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
        GL11.glClearColor(1, 0, 0, 1); 
    }
    
    public void render(TexturedModel texturedModel) {
        RawModel rawModel = texturedModel.getRawModel();
        
        GL30.glBindVertexArray(rawModel.getVaoID());
        GL20.glEnableVertexAttribArray(0); // Positions
        GL20.glEnableVertexAttribArray(1); // Texture Coords
        
        // Activate and Bind Texture
        GL13.glActiveTexture(GL13.GL_TEXTURE0);
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, texturedModel.getTexture().getID());
        
        GL11.glDrawElements(GL11.GL_TRIANGLES, rawModel.getVertexCount(), GL11.GL_UNSIGNED_INT, 0);
        
        GL20.glDisableVertexAttribArray(0);
        GL20.glDisableVertexAttribArray(1);
        GL30.glBindVertexArray(0);
    }
}