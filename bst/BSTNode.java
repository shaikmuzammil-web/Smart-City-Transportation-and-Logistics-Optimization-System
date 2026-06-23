
package bst;

import model.Vehicle;

public class BSTNode {

    Vehicle vehicle;
    BSTNode left;
    BSTNode right;

    public BSTNode(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.left = null;
        this.right = null;
    }
}