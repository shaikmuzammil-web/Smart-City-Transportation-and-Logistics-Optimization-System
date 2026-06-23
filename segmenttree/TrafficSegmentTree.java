package segmenttree;

public class TrafficSegmentTree {

    int[] tree;
    int n;

    public TrafficSegmentTree(int[] traffic) {

        n = traffic.length;
        tree = new int[4*n];

        build(1,0,n-1,traffic);
    }

    private void build(int node,int start,int end,int[] arr) {

        if(start == end)
            tree[node] = arr[start];

        else {

            int mid = (start+end)/2;

            build(2*node,start,mid,arr);
            build(2*node+1,mid+1,end,arr);

            tree[node] = tree[2*node] + tree[2*node+1];
        }
    }

    public int query(int node,int start,int end,int l,int r){

        if(r<start || end<l)
            return 0;

        if(l<=start && end<=r)
            return tree[node];

        int mid=(start+end)/2;

        return query(2*node,start,mid,l,r)
             + query(2*node+1,mid+1,end,l,r);
    }
}