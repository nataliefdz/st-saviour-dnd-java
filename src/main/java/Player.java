// Step 1: Define your Class
public class Player {

    // Step 2: Define your data members and respective data types.
    public String name;
    public String role;
    public double health;
    // percentage of health.
    public int bag;
    public boolean isAlive;
    // Shows if the player is alive or not.

    // Step 3: Define constructor methods.
    // Creates a player based on the info given 
    public Player(String name, String role) {
        this.name = name;
        this.role = role;
        this.health = 100.00;
        this.bag = 4;
        this.isAlive = true;
    }

    // Step 4: Define supporting or auxillary methods
    public void takeDamage(double damage) {
        this.health -= damage;
        if(this.health <= 0) {
            this.isAlive = false;
            System.out.println(this.name + " the" + this.role + "took fathal damage ");
        }
    }
}