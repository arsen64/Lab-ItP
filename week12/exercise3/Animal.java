public abstract class Animal {
    private final int id;
    private final String nickname;
    private final Owner owner;

    protected Animal(int id, String nickname, Owner owner) {
        this.id = id;
        this.nickname = nickname;
        this.owner = owner;
    }

    public int getId() {
        return id;
    }

    public String getNickname() {
        return nickname;
    }

    public Owner getOwner() {
        return owner;
    }

    protected abstract String details();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " #" + id + " " + nickname + " (" + details()
                + "), owner: " + owner;
    }
}
