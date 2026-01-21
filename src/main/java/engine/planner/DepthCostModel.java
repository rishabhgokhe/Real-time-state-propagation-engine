package engine.planner;

import engine.graph.StateNode;

public class DepthCostModel<T> implements PropagationCostModel<T> {

    @Override
    public int cost(StateNode<T> node) {
        return node.dependents().size();
    }
}
