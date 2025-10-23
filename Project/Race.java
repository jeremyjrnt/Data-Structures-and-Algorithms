public class Race {
    TreeRedBlack raceTree;
    TreeRedBlack minTree;
    TreeRedBlack avgTree;

    Race(){
        this.init();
    }
    /**
     * Initializes the race by creating new instances of TreeRedBlack for raceTree, minTree, and avgTree.
     */
    public void init()
    {
        raceTree = new TreeRedBlack();
        minTree = new TreeRedBlack();
        avgTree = new TreeRedBlack();
    }

    
    /**
     * Adds a runner to the race.
     * 
     * @param id the ID of the runner to be added
     * @throws IllegalArgumentException if the runner already exists in the race
     */
    public void addRunner(RunnerID id) {
        if (raceTree.search(id) != null) {
            throw new IllegalArgumentException("Runner already exist");
        }
        TreeRedBlack runnerTree = new TreeRedBlack();
        raceTree.addRunner(id, runnerTree);
        minTree.addRunner(new RunnerTime(Float.MAX_VALUE,id));
        avgTree.addRunner(new RunnerTime(Float.MAX_VALUE,id));
    }

    /**
     * Removes a runner from the race.
     * 
     * @param id the ID of the runner to be removed
     * @throws IllegalArgumentException if the runner does not exist in the race
     */
    public void removeRunner(RunnerID id) {
        Node node = raceTree.search(id);
        if (node == null) {
            throw new IllegalArgumentException("Runner not exist");
        }
        float avg;
        float min;
        if (node.getOtherTree().getRoot().isSentinel()){
            avg = Float.MAX_VALUE;
            min = Float.MAX_VALUE;
        }
        else {
            avg = node.getOtherTree().getAvg();
            min = ((RunnerTime) node.getOtherTree().getSmaller().getInfo()).getTime();
        }
        raceTree.deleteRunner(id);
        avgTree.deleteRunner(new RunnerTime(avg, id));
        minTree.deleteRunner(new RunnerTime(min, id));
    }

    /**
     * Adds a run to the specified runner.
     * 
     * @param id   the ID of the runner
     * @param time the time taken for the run
     * @throws IllegalArgumentException if the runner does not exist
     */
    public void addRunToRunner(RunnerID id, float time) {
        Node runner = raceTree.search(id);
        if (runner == null) {
            throw new IllegalArgumentException("Runner not exist");
        }
        float avg, min;
        try {
            avg = runner.getOtherTree().getAvg();
            min = ((RunnerTime) runner.getOtherTree().getSmaller().getInfo()).getTime();
            avgTree.deleteRunner(new RunnerTime(avg, id));
            minTree.deleteRunner(new RunnerTime(min, id));
        } catch (Exception e) {
            avgTree.deleteRunner(new RunnerTime(Float.MAX_VALUE, id));
            minTree.deleteRunner(new RunnerTime(Float.MAX_VALUE, id));
        }

        RunnerTime runtime = new RunnerTime(time, id);
        runner.getOtherTree().addRunner(runtime);
        avg = runner.getOtherTree().getAvg();
        min = ((RunnerTime) runner.getOtherTree().getSmaller().getInfo()).getTime();
        avgTree.addRunner(new RunnerTime(avg, id));
        minTree.addRunner(new RunnerTime(min, id));
    }

    /**
     * Removes a specific run from a runner's record.
     * 
     * @param id   the ID of the runner
     * @param time the time of the run to be removed
     * @throws IllegalArgumentException if the runner does not exist or the run does not exist for this runner
     */
    public void removeRunFromRunner(RunnerID id, float time) {
        Node runner = raceTree.search(id);
        if (runner == null) {
            throw new IllegalArgumentException("Runner not exist");
        }
        RunnerTime runtime = new RunnerTime(time, id);
        if (runner.getOtherTree().search(runtime)==null) {
            throw new IllegalArgumentException("Run not exist for this runner");
        }
        float avg = runner.getOtherTree().getAvg();
        float min = ((RunnerTime) runner.getOtherTree().getSmaller().getInfo()).getTime();
        runner.getOtherTree().deleteRunner(runtime);
        avgTree.deleteRunner(new RunnerTime(avg, id));
        minTree.deleteRunner(new RunnerTime(min, id));
        if (runner.getOtherTree().getRoot().isSentinel()){
            avg = Float.MAX_VALUE;
            min = Float.MAX_VALUE;
        }
        else {
            avg = runner.getOtherTree().getAvg();
            min = ((RunnerTime) runner.getOtherTree().getSmaller().getInfo()).getTime();
        }
        avgTree.addRunner(new RunnerTime(avg, id));
        minTree.addRunner(new RunnerTime(min, id));
    }


    /**
     * Returns the ID of the fastest runner based on average race time.
     * If the race tree is empty, returns null.
     * 
     * @return the ID of the fastest runner based on average race time, or null if the race tree is empty.
     */
    public RunnerID getFastestRunnerAvg()
    {
        if (this.raceTree.getRoot().isSentinel()){
            return null;
        }
        RunnerTime runTime = (RunnerTime)(avgTree.getSmaller().getInfo());
        return runTime.getId();
    }

    /**
     * Retrieves the ID of the fastest runner based on the minimum race time.
     *
     * @return The ID of the fastest runner, or null if the race tree is empty.
     */
    public RunnerID getFastestRunnerMin()
    {
        if (this.raceTree.getRoot().isSentinel()){
            return null;
        }
        RunnerTime runTime = (RunnerTime)(minTree.getSmaller().getInfo());
        return runTime.getId();
    }

    /**
     * Returns the minimum run time for a given runner ID.
     * 
     * @param id the ID of the runner
     * @return the minimum run time for the runner
     * @throws IllegalArgumentException if the runner does not exist
     */
    public float getMinRun(RunnerID id)
    {

        Node runner = raceTree.search(id);
        if (runner == null) {
            throw new IllegalArgumentException("Runner not exist");
        }
        Node node = runner.getOtherTree().getSmaller();
        if (node.isSentinel()) {
            return Float.MAX_VALUE;
    }
        return ((RunnerTime)(runner.getOtherTree().getSmaller().getInfo())).getTime();
    }


    /**
     * Calculates the average run of a runner with the given ID.
     * 
     * @param id the ID of the runner
     * @return the average run of the runner
     * @throws IllegalArgumentException if the runner does not exist
     */
    public float getAvgRun(RunnerID id){
        Node runner = raceTree.search(id);
        if (runner == null) {
            throw new IllegalArgumentException("Runner not exist");
        }
        Node node = runner.getOtherTree().getSmaller();
        if (node.isSentinel()) {
            return Float.MAX_VALUE;
        }
        return runner.getOtherTree().getAvg();
    }

    /**
     * Calculates the rank average for a given runner ID.
     * 
     * @param id the ID of the runner
     * @return the rank average for the runner
     * @throws IllegalArgumentException if the runner does not exist
     */
    public int getRankAvg(RunnerID id)
    {
        Node runner = raceTree.search(id);
        if (runner == null) {
            throw new IllegalArgumentException("Runner not exist");
        }
        float avg = runner.getOtherTree().getAvg();
        return avgTree.getRank(new RunnerTime(avg,id));
    }

    /**
     * Returns the rank of the runner with the minimum time.
     * 
     * @param id the ID of the runner
     * @return the rank of the runner with the minimum time
     * @throws IllegalArgumentException if the runner does not exist
     */
    public int getRankMin(RunnerID id)
    {
        Node runner = raceTree.search(id);
        float min;
        if (runner == null) {
            throw new IllegalArgumentException("Runner not exist");
        }
        try {
            min = ((RunnerTime) (runner.getOtherTree().getSmaller().getInfo())).getTime();
        }
        catch (Exception e){
            min = Float.MAX_VALUE;
        }
        return minTree.getRank(new RunnerTime(min,id));
    }
}
