package block1.ex3;

public class Main {
    public static void main(String[] args) {
        Vector2D start = Vector2D.zero();
        Vector2D vel = new Vector2D(2.0, 1.0);
        Particle drone = new Particle("Drone", start, vel);

        drone.step(3.0);
        System.out.println(drone.status());      // Expected: Drone @ (6.0, 3.0) vel=(2.0, 1.0)
        System.out.println(start.format());      // Expected: (0.0, 0.0)  (immutable!)

        Particle.boost(drone, new Vector2D(1.0, 0.5));
        drone.step(2.0);
        System.out.println(drone.status());      // Expected: Drone @ (12.0, 6.0) vel=(3.0, 1.5)

        Particle.resetBroken(drone);
        System.out.println(drone.status());      // Expected: Drone @ (12.0, 6.0) vel=(3.0, 1.5)
        System.out.println(vel.lengthSquared()); // Expected: 5.0

    }
}
