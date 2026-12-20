package projectilemotion;
import java.util.List;
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jesumike
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Ideal 2D Projectile Motion Simulator ===");

        try {
            System.out.print("Enter initial velocity v0 (m/s): ");
            double v0 = scanner.nextDouble();

            System.out.print("Enter launch angle theta (0 - 90 degrees): ");
            double angle = scanner.nextDouble();

            System.out.print("Enter time step for table dt (seconds, e.g., 0.2): ");
            double dt = scanner.nextDouble();

            ProjectileMotion sim = new ProjectileMotion(v0, angle);

            //Summary sa results
            System.out.println("\n--- Launch Decomposition & Results ---");
            System.out.printf("Horizontal Velocity (v0*cosθ) : %.2f m/s%n", sim.getVx0());
            System.out.printf("Vertical Velocity   (v0*sinθ) : %.2f m/s%n", sim.getVy0());
            System.out.printf("Time to Max Height            : %.2f s%n", sim.getTimeToPeak());
            System.out.printf("Total Flight Time             : %.2f s%n", sim.getFlightTime());
            System.out.printf("Maximum Height                : %.2f m%n", sim.getMaxHeight());
            System.out.printf("Horizontal Range              : %.2f m%n", sim.getRange());

            // Display (x, y) Trajectory Table
            List<ProjectileMotion.TrajectoryPoint> trajectory = sim.generateTrajectoryTable(dt);

            System.out.println("\n--- Trajectory (x, y) Table ---");
            System.out.printf("%-12s | %-12s | %-12s%n", "Time (s)", "x (m)", "y (m)");
            System.out.println("-------------+--------------+-------------");

            for (ProjectileMotion.TrajectoryPoint point : trajectory) {
                System.out.printf("%-12.2f | %-12.2f | %-12.2f%n",
                        point.getTime(), point.getX(), point.getY());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Input Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numeric values.");
        } finally {
            scanner.close();
        }
    }
}