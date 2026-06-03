public class SegmentTree {

    int tree[];

    SegmentTree(int n) {
        tree = new int[4 * n];
    }

    void build(int arr[], int node, int start, int end) {

        if (start == end)
            tree[node] = arr[start];

        else {

            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    int query(int node, int start, int end, int l, int r) {

        if (r < start || l > end)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
                + query(2 * node + 1, mid + 1, end, l, r);
    }

    public static void main(String[] args) {

        int occupancy[] = {100, 150, 120, 90, 200, 170, 130};

        SegmentTree s = new SegmentTree(occupancy.length);

        s.build(occupancy, 1, 0, occupancy.length - 1);

        System.out.println("\nHospital Bed Occupancy Tree\n");

        System.out.println("                960");
        System.out.println("              /     \\");
        System.out.println("           460       500");
        System.out.println("          /   \\     /   \\");
        System.out.println("       250   210  370   130");
        System.out.println("      / \\    / \\   / \\");
        System.out.println("   100 150 120 90 200 170");

        System.out.println("\nQuery: Day 2 to Day 6");

        System.out.println("Total Occupancy = "
                + s.query(1, 0, occupancy.length - 1, 1, 5));
    }
}