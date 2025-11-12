import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class MST {
    static class Edge implements Comparable<Edge> {
        int u;
        int v;
        double weight;

        public Edge(int u, int v, double weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return Double.compare(this.weight, other.weight);
        }

        @Override
        public String toString() {
            return u + "-" + v + " " + weight;
        }
    }

        static class AdjEdge {
            int neighbor;
            double weight;
            public AdjEdge(int neighbor, double weight) {
                this.neighbor = neighbor;
                this.weight = weight;
            }
        }
        static  class Graph {
            int v;
            List<List<AdjEdge>> adj;
            public Graph(int v) {
                this.v = v;
                adj = new ArrayList<>(v);
                for (int i = 0; i < v; i++) {
                    adj.add(new ArrayList<>());
                }
            }
            public void addEdge(int u, int v, double weight) {
                    adj.get(u).add(new AdjEdge(v, weight));
                    adj.get(v).add(new AdjEdge(u, weight));
            }
        }
        private static void visit(Graph g, int u, boolean[] visited, PriorityQueue<Edge> pq) {
            visited[u] = true;
            for (AdjEdge adjEdge : g.adj.get(u)) {
                int v = adjEdge.neighbor;

                if (!visited[v]) {
                    pq.add(new Edge(u, v, adjEdge.weight));
                }
            }
        }
        public static void findPrimMST(Graph g) {
            int v = g.v;
            if (v == 0) {
                System.out.println("do thi rong");
                return;
            }
            boolean[] visited = new boolean[v];
            PriorityQueue<Edge> pq = new PriorityQueue<>();
            List<Edge> mstEdges = new ArrayList<>();
            double totalWeight = 0;
            visit(g, 0, visited, pq);
            while (!pq.isEmpty() && mstEdges.size() < v-1) {
                Edge edge = pq.poll();
                //int v1 = edge.v;
                if (visited[edge.v]) {
                    continue;
                }
                mstEdges.add(edge);
                totalWeight += edge.weight;
                visit(g, edge.v, visited, pq);
            }
                System.out.println("tong Trong So = " + totalWeight);
                System.out.println("canh trong cay");
                for (Edge e : mstEdges) {
                    System.out.println(e);
                }
                if (mstEdges.size() < v - 1) {
                    System.out.println("do thi co the co do thi");
                }
        }
        public static void main( String[] args) {
            String fileName = "g1_graph.txt";

            try (Scanner sc = new Scanner(new File(fileName))) {
                int V = sc.nextInt();
                int E = sc.nextInt();
                Graph g = new Graph(V);
                // Đọc E cạnh
                for (int i = 0; i < E; i++) {
                    int u = sc.nextInt();
                    int v = sc.nextInt();
                    double w = sc.nextDouble();
                    g.addEdge(u, v, w);
                }

                // Chạy thuật toán Prim
                findPrimMST(g);
            } catch (FileNotFoundException e) {
                System.err.println(" khong tim thay file" + fileName);
            } catch (Exception e) {
                System.err.println("loi");
                e.printStackTrace();
            }
        }
    }
