package graph;

import java.util.*;

public class Dijkstra {

    static class Edge {

        int destination;
        int weight;

        Edge(int d,int w){
            destination = d;
            weight = w;
        }
    }

    public static void shortestPath(
            List<List<Edge>> graph,
            int source){

        int n = graph.size();

        int[] dist = new int[n];

        Arrays.fill(dist,Integer.MAX_VALUE);

        dist[source] = 0;

        PriorityQueue<int[]> pq =
                new PriorityQueue<>(
                        (a,b)->a[1]-b[1]);

        pq.add(new int[]{source,0});

        while(!pq.isEmpty()){

            int[] current = pq.poll();

            int u = current[0];

            for(Edge edge : graph.get(u)){

                int v = edge.destination;
                int w = edge.weight;

                if(dist[u]+w < dist[v]){

                    dist[v] = dist[u]+w;

                    pq.add(new int[]{v,dist[v]});
                }
            }
        }

        System.out.println("Shortest Paths:");

        for(int i=0;i<n;i++)
            System.out.println(i+" -> "+dist[i]);
    }
}