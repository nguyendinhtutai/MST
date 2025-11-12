import java.util.*;

public class topo_kahn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // số đỉnh
        int m = sc.nextInt(); // số cạnh
        // Danh sách kề
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        int[] bac = new int[n + 1];
        // Nhập cạnh u -> v
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            bac[v]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            if (bac[i] == 0)
                q.add(i);
        }

        List<Integer> toPo = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            toPo.add(u);
            List<Integer> neighbors = adj.get(u);
            for (int i = 0; i < neighbors.size(); i++) {
                int v = neighbors.get(i);
                bac[v]--;
                if (bac[v] == 0)
                    q.add(v);
            }
        }

        if (toPo.size() != n) {
            System.out.println("do thi co chu trinh");
        } else {
            System.out.print("Thu tu topo: ");
            for (int i = 0; i <toPo.size(); i++) {
                System.out.print(toPo.get(i) + " ");
            }
            System.out.println("\n do thi khong co chu trinh");
        }
        sc.close();
    }
}
