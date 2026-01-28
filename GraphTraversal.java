import java.util.*;

public class GraphTraversal {
    static int N = 20;
    static char[] names = new char[N];
    static int[][] adjMatrix = new int[N][N];
    static int[][] adjList = new int[N][N];
    static int[] degree = new int[N];

    static void addEdge(int u, int v) {
        adjMatrix[u][v] = 1;
        adjMatrix[v][u] = 1;
        adjList[u][degree[u]++] = v;
        adjList[v][degree[v]++] = u;
    }

    static void displayAdjList(int n) {
        System.out.println("Adjacency List:");
        for (int i = 0; i < n; i++) {
            System.out.print(names[i] + " -> ");
            for (int j = 0; j < degree[i]; j++) {
                System.out.print(names[adjList[i][j]] + " ");
            }
            System.out.println();
        }
    }

    static void displayAdjMatrix(int n) {
        System.out.println("Adjacency Matrix:");
        System.out.print("  ");
        for (int i = 0; i < n; i++) System.out.print(names[i] + " ");
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print(names[i] + " ");
            for (int j = 0; j < n; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void bfs(int start, int n) {
        boolean[] visited = new boolean[n];
        int[] queue = new int[n];
        int front = 0, rear = 0;
        visited[start] = true;
        queue[rear++] = start;
        System.out.print("BFS starting from " + names[start] + ": ");
        while (front < rear) {
            int u = queue[front++];
            System.out.print(names[u] + " ");
            for (int i = 0; i < degree[u]; i++) {
                int v = adjList[u][i];
                if (!visited[v]) {
                    visited[v] = true;
                    queue[rear++] = v;
                }
            }
        }
        System.out.println();
    }

    static void dfs(int start, boolean[] visited) {
        visited[start] = true;
        System.out.print(names[start] + " ");
        for (int v = 0; v < names.length; v++) {
            if (adjMatrix[start][v] == 1 && !visited[v]) {
                dfs(v, visited);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter vertex names (like A B C ...):");
        String[] temp = sc.nextLine().split(" ");
        for (int i = 0; i < n; i++) names[i] = temp[i].charAt(0);
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter each edge (Example: A B):");
        for (int i = 0; i < e; i++) {
            String[] edge = sc.nextLine().split(" ");
            char a = edge[0].charAt(0), b = edge[1].charAt(0);
            int u = -1, v = -1;
            for (int j = 0; j < n; j++) {
                if (names[j] == a) u = j;
                if (names[j] == b) v = j;
            }
            addEdge(u, v);
        }

        displayAdjList(n);
        displayAdjMatrix(n);

        System.out.print("Enter starting vertex for traversal: ");
        char startChar = sc.next().charAt(0);
        int start = -1;
        for (int i = 0; i < n; i++) if (names[i] == startChar) start = i;

        bfs(start, n);

        boolean[] visited = new boolean[n];
        System.out.print("DFS starting from " + names[start] + ": ");
        dfs(start, visited);
        System.out.println();
    }
}