package com.rik;

import com.rik.engineTester.MainGameLoop;
import com.rik.renderEngine.DisplayManager;

public class Main {
    public static void main(String[] args) {
        
        MainGameLoop.main(args);
        DisplayManager.closeDisplay();

    }
}
