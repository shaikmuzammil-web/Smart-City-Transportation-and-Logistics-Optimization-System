package bst;

import model.Vehicle;

public class VehicleBST {

    public BSTNode root;

    public BSTNode insert(BSTNode root, Vehicle v) {

        if(root == null)
            return new BSTNode(v);

        if(v.vehicleId < root.vehicle.vehicleId)
            root.left = insert(root.left, v);
        else
            root.right = insert(root.right, v);

        return root;
    }

    public Vehicle search(BSTNode root, int id) {

        if(root == null)
            return null;

        if(root.vehicle.vehicleId == id)
            return root.vehicle;

        if(id < root.vehicle.vehicleId)
            return search(root.left, id);

        return search(root.right, id);
    }
}