package engine;

public class EngineConfig {

    private EngineMode mode = EngineMode.SEQUENTIAL;
    private int asyncWorkers = 4;

    public EngineMode mode() {
        return mode;
    }

    public EngineConfig mode(EngineMode mode) {
        this.mode = mode;
        return this;
    }

    public int asyncWorkers() {
        return asyncWorkers;
    }

    public EngineConfig asyncWorkers(int workers) {
        this.asyncWorkers = workers;
        return this;
    }
}