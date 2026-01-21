package engine;

import engine.event.*;
import engine.graph.*;
import engine.planner.*;
import engine.scheduler.*;

public class Engine<T> {

    private final StateGraph<T> graph;
    private final EventLog<T> eventLog = new EventLog<>();
    private final PropagationPlanner<T> planner = new PropagationPlanner<>();

    private final EngineConfig config;
    private final PhaseScheduler<T> phaseScheduler = new PhaseScheduler<>();
    private final PriorityScheduler<T> priorityScheduler = new PriorityScheduler<>();
    private AsyncScheduler<T> asyncScheduler;

    public SignalMeshEngine(StateGraph<T> graph, EngineConfig config) {
        this.graph = graph;
        this.config = config;

        if (config.mode() == EngineMode.ASYNC) {
            this.asyncScheduler = new AsyncScheduler<>(config.asyncWorkers());
        }
    }

    public void emit(String nodeId, T payload) {
        StateNode<T> node = graph.node(nodeId);
        StateEvent<T> event = new StateEvent<>(nodeId, payload);
        eventLog.append(event);

        PropagationPlan<T> plan = planner.buildPlan(node);

        switch (config.mode()) {
            case PRIORITY -> priorityScheduler.execute(plan, event);
            case ASYNC -> asyncScheduler.execute(plan, event);
            default -> phaseScheduler.execute(plan, event);
        }
    }
}