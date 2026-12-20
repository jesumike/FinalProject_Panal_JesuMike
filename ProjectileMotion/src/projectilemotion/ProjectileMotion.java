/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projectilemotion;

import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author jesumike
 */
public class ProjectileMotion {
    public static final double GRAVITY = 9.81; // m/s^2

    private final double initialVelocity; // v0 (m/s)
    private final double launchAngleDeg;  // theta (degrees)
    private final double launchAngleRad;  // theta (radians)
    private final double vx0;             // Horizontal velocity component (v0 * cos(theta))
    private final double vy0;             // Vertical velocity component (v0 * sin(theta))
 
     //Stores one moment in the flight (time, x, y).
    public static class TrajectoryPoint {
        private final double time;
        private final double x;
        private final double y;

        public TrajectoryPoint(double time, double x, double y) {
            this.time = time;
            this.x = x;
            this.y = y;
        }

        public double getTime() { return time; }
        public double getX() { return x; }
        public double getY() { return y; }
    }

    public ProjectileMotion(double initialVelocity, double launchAngleDeg) {
        if (initialVelocity < 0) {
            System.out.println("Initial velocity must be non-negative.");
        }
        if (launchAngleDeg < 0 || launchAngleDeg > 90) {
            System.out.println("Launch angle must be between 0 and 90 degrees.");
        }

        this.initialVelocity = initialVelocity;
        this.launchAngleDeg = launchAngleDeg;
        this.launchAngleRad = Math.toRadians(launchAngleDeg);

        //Calculates the horizontal and vertical velocities.
        this.vx0 = initialVelocity * Math.cos(launchAngleRad);
        this.vy0 = initialVelocity * Math.sin(launchAngleRad);
    }

    public double getInitialVelocity() { return initialVelocity; }
    public double getLaunchAngleDeg() { return launchAngleDeg; }
    public double getVx0() { return vx0; }
    public double getVy0() { return vy0; }

    //Time to reach maximum height: t_peak = v0y / g     
    public double getTimeToPeak() {
        return vy0 / GRAVITY;
    }

    //Total time of flight: T = (2 * v0y) / g
    public double getFlightTime() {
        return (2.0 * vy0) / GRAVITY;
    }

    //Maximum height: H = (v0y^2) / (2 * g)
    public double getMaxHeight() {
        return (vy0 * vy0) / (2.0 * GRAVITY);
    }

    //Total horizontal range: R = v0x * T     
    public double getRange() {
        return vx0 * getFlightTime();
    }
    //Computes x-position at time t: x(t) = v0x * t
    public double getXAtTime(double t) {
        return vx0 * t;
    }
    //Computes y-position at time t: y(t) = v0y * t - 0.5 * g * t^2
    public double getYAtTime(double t) {
        double y = (vy0 * t) - (0.5 * GRAVITY * t * t);
        return Math.max(0.0, y); // Keeps the height from going below zero.
    }
    // Table showing the projectile's position during flight.
    public List<TrajectoryPoint> generateTrajectoryTable(double timeStep) {
        if (timeStep <= 0) {
            throw new IllegalArgumentException("Time step must be greater than 0.");
        }
        List<TrajectoryPoint> points = new ArrayList<>();
        double totalTime = getFlightTime();
        if (totalTime == 0) {
            points.add(new TrajectoryPoint(0.0, 0.0, 0.0));
            return points;
        }

        for (double t = 0.0; t < totalTime; t += timeStep) {
            points.add(new TrajectoryPoint(t, getXAtTime(t), getYAtTime(t)));
        }

       //Landing point
        points.add(new TrajectoryPoint(totalTime, getRange(), 0.0));
        return points;
    }
}


