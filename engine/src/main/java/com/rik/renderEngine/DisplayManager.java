package com.rik.renderEngine;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;

public class DisplayManager {
    
    private static long window;
    private static final int WIDTH = 1280;
    private static final int HEIGHT = 720;
    private static final int FPS_CAP = 60;

    // Used for the manual FPS sync
    private static long lastFrameTime;

    public static void createDisplay() {
        if (!GLFW.glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        GLFW.glfwDefaultWindowHints();
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE, GLFW.GLFW_TRUE);

        window = GLFW.glfwCreateWindow(WIDTH, HEIGHT, "Rik's engine", 0, 0);
        
        if (window == 0) {
            throw new RuntimeException("Failed to create the GLFW window");
        }

        GLFW.glfwMakeContextCurrent(window);
        
        // This line enables V-Sync
        GLFW.glfwSwapInterval(1); 
        
        GL.createCapabilities();
        
        GLFW.glfwShowWindow(window);
        
        // Initialize the time for the first frame
        lastFrameTime = getCurrentTime();
    }

    public static void updateDisplay() {
        GLFW.glfwSwapBuffers(window);
        GLFW.glfwPollEvents();
        
        // Manually govern the frame rate
        sync(FPS_CAP);
    }

    public static void closeDisplay() {
        GLFW.glfwDestroyWindow(window);
        GLFW.glfwTerminate();
    }

    public static boolean isCloseRequested() {
        return GLFW.glfwWindowShouldClose(window);
    }

    /**
     * A simple implementation of the old LWJGL2 Display.sync() method.
     * It tracks time and sleeps the thread to maintain the specific FPS.
     */
    private static void sync(int fps) {
        double timePerFrame = 1000d / fps;
        long currentTime = getCurrentTime();
        long passed = currentTime - lastFrameTime;
        
        if (passed < timePerFrame) {
            long timeToSleep = (long) (timePerFrame - passed);
            try {
                Thread.sleep(timeToSleep);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        lastFrameTime = getCurrentTime();
    }

    private static long getCurrentTime() {
        return System.currentTimeMillis();
    }
}