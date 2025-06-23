import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashSet;

public abstract class Graph<T, W extends Number & Comparable<W>> {
    List<GraphEdge<T, W>> edgeList;
    HashSet<T> vertices;

    public Graph() {
        vertices = new HashSet<>();
        edgeList = new ArrayList<>();
    }

    public void connect(T srcNode, T dstNode, W weight) {
        vertices.add(srcNode);
        vertices.add(dstNode);

        /* TODO: create a new GraphEdge and add it to edgeList */
    }

    protected abstract W add(W a, W b);

    public Map<T, GraphDistance<T, W>> bellmanFord(T startingNode, W startingDistance) {
        HashMap<T, GraphDistance<T, W>> dist = new HashMap<>();

        dist.put(startingNode, new GraphDistance<>(startingNode, startingDistance));

        /* TODO: implement the Bellman-Ford algorithm here */

        return dist;
    }
}
