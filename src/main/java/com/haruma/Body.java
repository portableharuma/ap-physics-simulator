package com.haruma;

public class Body {
    private double x, y;
    private double velX, velY;
    private double accelX, accelY;
    private double coefficientOfFriction;
    private double mass;

    public void update() {

    }
    public void updateAcceleration() {
    }
    public void updateVelocity() {
        velX = velX + accelX;
        velY = velY + accelY;
    }
    public void updatePosition() {
        x = x + velX + accelX / 2;
        y = y + velY + accelY / 2;
    }


}
