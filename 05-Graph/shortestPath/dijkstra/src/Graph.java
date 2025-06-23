import java.util.*;

public abstract class Graph<T, W extends Comparable<W>> {
    Map<T, Map<T, W>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    private void addNode(T node) {
        /* TODO: implement an adjacency list (map) creation */
    }

    public void connect(T srcNode, T dstNode, W weight) {
        if (!adjList.containsKey(srcNode))
            this.addNode(srcNode);

        if (!adjList.containsKey(dstNode))
            this.addNode(dstNode);

        /* TODO: create a directed edge */
    }

    public Map<T, W> neighborsOf(T node) {
        /* TODO: returns the adjacency list (map) of the node */
    }

    protected abstract W add(W a, W b);

    public Map<T, GraphDistance<T, W>> dijkstra(T startingNode, W startingDistance) {
        Map<T, GraphDistance<T, W>> dist = new HashMap<>();
        Map<T, Boolean> visited = new HashMap<>();
        Queue<DistanceInfo<T, W>> q = new PriorityQueue<>();

        // put the starting node to the queue
        dist.put(startingNode, new GraphDistance<>(startingNode, startingDistance));
        q.add(new DistanceInfo<>(startingNode, startingDistance));

        while (!q.isEmpty()) {
            /* TODO: implement the Dijkstra's shortest path algorithm */
        }

        return dist;
    }
}