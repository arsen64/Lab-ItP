public class Snake extends Animal {
    private final int venomDanger;

    public Snake(int id, String nickname, Owner owner, int venomDanger) {
        super(id, nickname, owner);
        this.venomDanger = venomDanger;
    }

    @Override
    protected String details() {
        return "venom danger: " + venomDanger;
    }
}
