package block1.ex3;

public class Particle {

    private String label;
    private Vector2D position;
    private Vector2D velocity;

    public Particle(String label, Vector2D position, Vector2D velocity) {
        this.label = label;
        this.position = position;
        this.velocity = velocity;
    }

    public void step(double dt) {
        this.position = this.position.add(this.velocity.scale(dt));
    }

    public void accelerate(Vector2D deltaV) {
        this.velocity = this.velocity.add(deltaV);
    }

    public String status() {
        return String.format("%s @ %s vel=%s", label,position.format()  , velocity.format() );
    }

    public static void boost(Particle p, Vector2D dv) {
        p.accelerate(dv);
    }

    public static void resetBroken(Particle p) {
        p = new Particle("Reset", Vector2D.zero(), Vector2D.zero());
    }
}
