package engine.planner;

import engine.graph.StateNode;

public interface PropagationCostModel<T> {

    int cost(StateNode<T> node);
}