package graph;

import java.util.*;

public class PrimMST {

    static class Edge {

        int vertex;
        int weight;

        Edge(int v,int w){

            vertex = v;
            weight = w;
        }
    }

    public static void prim(List<List<Edge>> graph){

        int n = graph.size();

        boolean[] visited = new boolean[n];

        PriorityQueue<Edge> pq =
                new PriorityQueue<>(
                        (a,b)->a.weight-b.weight);

        pq.add(new Edge(0,0));

        int totalCost = 0;

        while(!pq.isEmpty()){

            Edge current = pq.poll();

            if(visited[current.vertex])
                continue;

            visited[current.vertex] = true;

            totalCost += current.weight;

            for(Edge next :
                    graph.get(current.vertex)){

                if(!visited[next.vertex])
                    pq.add(next);
            }
        }

        System.out.println(
                "Minimum Cost = " + totalCost);
    }
}