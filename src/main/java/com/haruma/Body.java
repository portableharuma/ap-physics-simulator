package com.haruma;

import java.util.ArrayList;

public class Body {
    private double x, y;
    private double velX, velY;
    private double accelX, accelY;
    private double coefficientOfFriction;
    private double mass;
    private ArrayList<Force> forces;


    public Body(double x, double y, double velX, double velY, double coefficientOfFriction, double mass) {
        this.x = x;
        this.y = y;
        this.velX = velX;
        this.velY = velY;
        this.coefficientOfFriction = coefficientOfFriction;
        this.mass = mass;
        forces = new ArrayList<>();
    }

    public void update() {
        updatePosition();
        updateVelocity();
        updateAcceleration();
    }

    public void updatePosition() {
        x = x + velX + accelX / 2;
        y = y + velY + accelY / 2;
    }

    public void updateVelocity() {
        velX = velX + accelX;
        velY = velY + accelY;
    }

    public void updateAcceleration() {
        double totalForceX = 0;
        double totalForceY = 0;

        for (Force force : forces) {
            totalForceX = totalForceX + force.getXComponent();
            totalForceY = totalForceY + force.getYComponent();
        }
        accelX = totalForceX / mass;
        accelY = totalForceY / mass;
    }


    public void addForce(Force force) {
        forces.add(force);
    }

    public void removeForce(Force force) {
        forces.remove(force);
    }
}
