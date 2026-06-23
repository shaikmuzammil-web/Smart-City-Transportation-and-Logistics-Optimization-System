import bst.VehicleBST;
import model.Vehicle;
import segmenttree.TrafficSegmentTree;
import dp.KnapsackOptimization;
import fenwick.FenwickTree;
import graph.Dijkstra;
import graph.PrimMST;
import greedy.DeliveryScheduling;

public class Main {

    public static void main(String[] args) {

        VehicleBST bst = new VehicleBST();

        bst.root = bst.insert(
                bst.root,
                new Vehicle(101,
                        "Ahmed",
                        "Ambulance"));

        bst.root = bst.insert(
                bst.root,
                new Vehicle(103,
                        "Rahul",
                        "Truck"));

        Vehicle found =
                bst.search(
                        bst.root,
                        103);

        System.out.println(found);

        int[] traffic =
                {100,120,90,150,200};

        TrafficSegmentTree st =
                new TrafficSegmentTree(
                        traffic);

        System.out.println(
                st.query(
                        1,
                        0,
                        4,
                        1,
                        3));

        int[] wt =
                {10,20,30};

        int[] profit =
                {60,100,120};

        System.out.println(
                KnapsackOptimization
                        .knapsack(
                                50,
                                wt,
                                profit));
    }
}