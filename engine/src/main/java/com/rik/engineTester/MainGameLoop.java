package com.rik.engineTester;

import com.rik.models.TexturedModel;
import com.rik.renderEngine.DisplayManager;
import com.rik.renderEngine.Loader;
import com.rik.models.RawModel;
import com.rik.renderEngine.Renderer;
import com.rik.shaders.StaticShader;
import com.rik.textures.ModelTexture;

public class MainGameLoop {

    public static void main(String[] args) {
        DisplayManager.createDisplay();
        Loader loader = new Loader();
        Renderer renderer = new Renderer();
        StaticShader shader = new StaticShader();
        
        float[] vertices = {
            -0.5f, 0.5f, 0f,
            -0.5f, -0.5f, 0f,
             0.5f, -0.5f, 0f,
             0.5f, 0.5f, 0f
        };
        
        // Texture Coordinates (UV map)
        float[] textureCoords = {
            0, 1,
            0, 0,
            1, 0,
            1, 1
        };
        
        int[] indices = {
            0,1,3,
            3,1,2
        };
        
        RawModel model = loader.loadToVAO(vertices, textureCoords, indices);
        
        // Load Texture (Expects 'res/image.png')
        ModelTexture texture = new ModelTexture(loader.loadTexture("image"));
        
        // Combine into TexturedModel
        TexturedModel texturedModel = new TexturedModel(model, texture);
        
        while(!DisplayManager.isCloseRequested()) {
            renderer.prepare();
            shader.start();
            
            // Pass the textured model
            renderer.render(texturedModel);
            
            shader.stop();
            DisplayManager.updateDisplay();
        }
        
        shader.cleanUp();
        loader.cleanUp();
        DisplayManager.closeDisplay();
    }
}