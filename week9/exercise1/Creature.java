public abstract class Creature {
    private String name = null;
    private boolean isAlive = false;

    public abstract void bear();

    public abstract void die();

    public void shoutName() {
        if (name != null) {
            System.out.println(name);
        } else {
            System.out.println("Error: this creature has no name yet");
        }
    }

    protected String getName() {
        return name;
    }

    protected void setName(String name) {
        this.name = name;
    }

    protected boolean isAlive() {
        return isAlive;
    }

    protected void setAlive(boolean alive) {
        this.isAlive = alive;
    }
}
