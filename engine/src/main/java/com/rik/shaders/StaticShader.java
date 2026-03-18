package com.rik.shaders;

public class StaticShader extends ShaderProgram {
    
    private static final String VERTEX_FILE = "vertexShader.txt";
    private static final String FRAGMENT_FILE = "fragmentShader.txt";

    public StaticShader() {
        super(VERTEX_FILE, FRAGMENT_FILE);
    }

    @Override
    protected void bindAttributes() {
        // Bind attribute 0 (from Loader) to the variable "position" in vertexShader.txt
        super.bindAttribute(0, "position");
    }
}