package greedy;

import java.util.Arrays;

public class DeliveryScheduling {

    public static void schedule(int[] deliveries){

        Arrays.sort(deliveries);

        System.out.println(
                "Optimal Delivery Order");

        for(int d : deliveries)
            System.out.print(d+" ");
    }
}