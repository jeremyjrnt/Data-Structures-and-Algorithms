/**
 * Represents a runner's time along with their ID.
 */
public class RunnerTime extends RunnerID{

    private final RunnerID id;
    private final float time;

    /**
     * Constructs a RunnerTime object with the specified time and ID.
     * 
     * @param time the runner's time
     * @param id the runner's ID
     */
    public RunnerTime(float time, RunnerID id){
        super();
        this.time = time;
        this.id = id;
    }

    @Override
    public boolean isSmaller(RunnerID other) {
        if (this.time == ((RunnerTime)other).time){
            return this.id.isSmaller(((RunnerTime) other).id);
        }
        return this.time < ((RunnerTime)other).time;
    }

    @Override
    public String toString() {
        return "time: " + String.valueOf(this.time) + " id: " + String.valueOf(this.id);
    }

    /**
     * Gets the runner's time.
     * 
     * @return the runner's time
     */
    public float getTime() {
        return time;
    }

    /**
     * Gets the runner's ID.
     * 
     * @return the runner's ID
     */
    public RunnerID getId(){
        return this.id;
    }
}
