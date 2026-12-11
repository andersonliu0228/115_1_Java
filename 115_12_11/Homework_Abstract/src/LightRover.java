public class LightRover extends Rover {
    public LightRover(int energy, int samples){
        super(energy, samples);
    }

    @Override
    protected boolean spendEnergy(int amount) {
        return super.spendEnergy(amount);
    }

    protected int exploreYield() {
        return 1;
    }
}
