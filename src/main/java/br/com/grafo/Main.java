// Trabalho de Grafos - DFS e Dijkstra em Java (console)
// ----------------------------------------------------
// Este código implementa:
// 1) Grupo 4 – Busca em Profundidade (DFS)
//    - Usa recursão
//    - Usa grafo representado por matriz de adjacência (0/1)
//    - Mostra a sequência de vértices visitados
//
// 2) Atividade geral – Dijkstra
//    - Usa grafo ponderado representado por matriz de adjacência com pesos
//    - Calcula a distância mínima da origem até cada vértice
//    - Mostra também o caminho (sequência de vértices) para cada vértice
//
// Tudo é executado pelo terminal, com um menu simples.

package br.com.grafo;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    // =======================================================
    //  MATRIZ PARA A DFS (Grupo 4)
    // =======================================================
    // MATRIZ_DFS é uma matriz de adjacência NÃO PONDERADA.
    // - Cada linha/coluna representa um vértice.
    // - Valor 1  -> existe aresta entre os vértices.
    // - Valor 0  -> não existe aresta.
    //
    // Exemplo abaixo: grafo com vértices 0,1,2,3,4
    //
    // 0 - 1 - 2
    // |   |
    // 4 - 3
    //
    private static final int[][] MATRIZ_DFS = {
            //0 1 2 3 4
            {0,1,0,0,1}, // 0
            {1,0,1,1,0}, // 1
            {0,1,0,0,0}, // 2
            {0,1,0,0,1}, // 3
            {1,0,0,1,0}  // 4
    };

    // =======================================================
    //  MATRIZ PARA DIJKSTRA (Atividade Geral)
    // =======================================================
    // MATRIZ_DIJKSTRA é uma matriz de adjacência PONDERADA.
    // - Cada linha/coluna representa um vértice.
    // - Valor > 0 -> peso da aresta (custo/distância).
    // - Valor 0   -> não existe aresta entre os vértices.
    //
    // Exemplo: grafo com 5 vértices e pesos nas arestas.
    private static final int[][] MATRIZ_DIJKSTRA = {
            //0 1 2 3 4
            {0,2,4,0,0}, // 0
            {2,0,1,7,0}, // 1
            {4,1,0,0,3}, // 2
            {0,7,0,0,1}, // 3
            {0,0,3,1,0}  // 4
    };

    // Constante usada para representar "infinito"
    private static final int INF = 1_000_000_000;

    // =======================================================
    //  MÉTODO MAIN - MENU PRINCIPAL
    // =======================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao;
        do {
            System.out.println("========================================");
            System.out.println("   TRABALHO DE GRAFOS - TERMINAL JAVA   ");
            System.out.println("========================================");
            System.out.println("1 - Grupo 4: DFS (recursiva, matriz adj.)");
            System.out.println("2 - Dijkstra (distância mínima + caminho)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = lerInt(sc); // leitura segura de inteiro

            System.out.println();

            // Separação das funcionalidades
            switch (opcao) {
                case 1 -> executarDFS(sc);       // Parte da DFS (Grupo 4)
                case 2 -> executarDijkstra(sc);  // Parte do Dijkstra (atividade geral)
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida!");
            }

            System.out.println();
        } while (opcao != 0);

        sc.close();
    }

    // =======================================================
    //  PARTE 1 - GRUPO 4: DFS (Busca em Profundidade)
    // =======================================================

    // Função que organiza a execução da DFS
    private static void executarDFS(Scanner sc) {
        int n = MATRIZ_DFS.length;

        System.out.println("=== Grupo 4 – Busca em Profundidade (DFS) ===");
        System.out.println("Grafo com vértices de 0 até " + (n - 1));
        System.out.print("Digite o vértice inicial: ");
        int inicio = lerInt(sc);

        // Validação do vértice inicial
        if (inicio < 0 || inicio >= n) {
            System.out.println("Vértice inválido!");
            return;
        }

        // Vetor para controlar quais vértices já foram visitados
        boolean[] visitado = new boolean[n];

        // StringBuilder para guardar a ordem final de visita
        StringBuilder ordem = new StringBuilder();

        System.out.println();
        System.out.println(">>> Iniciando DFS a partir do vértice " + inicio);

        // Chamada recursiva inicial (nível 0 da árvore de recursão)
        dfsRec(inicio, visitado, ordem, 0);

        System.out.println();
        System.out.println("Ordem final de visita (DFS): " + ordem.toString().trim());
    }

    // Função recursiva da DFS
    //
    // Parâmetros:
    // v       -> vértice atual
    // visitado-> vetor que indica se um vértice já foi visitado
    // ordem   -> armazena a sequência de visita
    // nivel   -> nível de profundidade na recursão (usado só para identação do log)
    private static void dfsRec(int v, boolean[] visitado, StringBuilder ordem, int nivel) {
        // Cria uma identação visual para mostrar o nível da recursão
        String indent = "  ".repeat(nivel);

        // Marca o vértice como visitado e o adiciona na ordem de visita
        visitado[v] = true;
        ordem.append(v).append(" ");

        System.out.println(indent + "- Visitando vértice " + v);

        // Percorre todos os possíveis vizinhos do vértice v
        for (int i = 0; i < MATRIZ_DFS.length; i++) {
            // Se há aresta v -> i (valor 1 na matriz)
            if (MATRIZ_DFS[v][i] == 1) {
                // E o vértice i ainda não foi visitado, chamamos recursivamente
                if (!visitado[i]) {
                    System.out.println(indent + "  Há aresta " + v + " -> " + i +
                            " e " + i + " ainda não foi visitado. Chamando recursão...");
                    dfsRec(i, visitado, ordem, nivel + 1);
                } else {
                    // Caso contrário, a aresta é ignorada para evitar laço
                    System.out.println(indent + "  Há aresta " + v + " -> " + i +
                            " mas " + i + " já foi visitado. Ignorando.");
                }
            }
        }
    }

    // =======================================================
    //  PARTE 2 - DIJKSTRA (Distância mínima + Caminho)
    // =======================================================

    // Função que organiza a execução do algoritmo de Dijkstra
    private static void executarDijkstra(Scanner sc) {
        int n = MATRIZ_DIJKSTRA.length;

        System.out.println("=== Dijkstra – Distância mínima + caminho ===");
        System.out.println("Grafo com vértices de 0 até " + (n - 1));
        System.out.print("Digite o vértice origem: ");
        int origem = lerInt(sc);

        // Validação da origem
        if (origem < 0 || origem >= n) {
            System.out.println("Vértice inválido!");
            return;
        }

        // Vetor de distâncias mínimas
        int[] dist = new int[n];
        // Vetor para marcar se o vértice já foi incluído no conjunto das distâncias definitivas
        boolean[] visitado = new boolean[n];
        // Vetor que guarda o "anterior" no caminho mínimo (para reconstruir o caminho)
        int[] anterior = new int[n];

        // Inicialização: todas as distâncias começam em infinito,
        // e não há anteriores definidos (-1)
        Arrays.fill(dist, INF);
        Arrays.fill(anterior, -1);
        // A distância da origem para ela mesma é zero
        dist[origem] = 0;

        System.out.println();
        System.out.println(">>> Executando Dijkstra a partir da origem " + origem);
        System.out.println();

        // Laço principal do Dijkstra: em cada passo escolhemos o vértice
        // ainda não visitado com a menor distância atual.
        for (int k = 0; k < n - 1; k++) {
            int u = menorDistancia(dist, visitado);
            if (u == -1) {
                System.out.println("Não há mais vértices alcançáveis. Fim do algoritmo.");
                break;
            }

            // Marcamos o vértice escolhido u como "visitado/definitivo"
            visitado[u] = true;
            System.out.println("Iteração " + (k + 1) + ": vértice escolhido = " + u +
                    " (distância atual = " + dist[u] + ")");

            // Tentamos "relaxar" as arestas que saem de u
            for (int v = 0; v < n; v++) {
                int peso = MATRIZ_DIJKSTRA[u][v];

                // Só consideramos vizinhos v se:
                // - houver aresta (peso > 0)
                // - v ainda não foi fechado (visitado == false)
                if (peso > 0 && !visitado[v]) {
                    int novaDist = dist[u] + peso;
                    System.out.print("  Aresta " + u + " -> " + v + " (peso " + peso + "): ");

                    // Se encontramos um caminho melhor até v, atualizamos
                    if (novaDist < dist[v]) {
                        System.out.println("melhorou! dist[" + v + "] de " + dist[v] +
                                " para " + novaDist);
                        dist[v] = novaDist;
                        anterior[v] = u; // guardamos que o melhor caminho até v vem de u
                    } else {
                        System.out.println("não melhorou (dist atual = " + dist[v] +
                                ", nova = " + novaDist + ")");
                    }
                }
            }
            System.out.println();
        }

        // Exibimos o resultado final: distância mínima e caminho para cada vértice
        System.out.println("=== Resultados finais ===");
        for (int v = 0; v < n; v++) {
            if (dist[v] == INF) {
                System.out.println("Vértice " + v + ": inalcançável.");
            } else {
                System.out.println("Vértice " + v +
                        " | Distância mínima = " + dist[v] +
                        " | Caminho: " + reconstruirCaminho(v, anterior));
            }
        }
    }

    // Função auxiliar do Dijkstra que escolhe o vértice ainda não visitado
    // com a menor distância atual.
    private static int menorDistancia(int[] dist, boolean[] visitado) {
        int min = INF;
        int indiceMin = -1;

        for (int v = 0; v < dist.length; v++) {
            if (!visitado[v] && dist[v] < min) {
                min = dist[v];
                indiceMin = v;
            }
        }
        return indiceMin;
    }

    // Reconstrói o caminho mínimo até o vértice "destino" usando o vetor "anterior".
    // Exemplo de saída: "0 -> 1 -> 2 -> 4"
    private static String reconstruirCaminho(int destino, int[] anterior) {
        if (destino == -1) return "-";

        StringBuilder caminho = new StringBuilder();
        int atual = destino;

        // Voltamos dos anteriores até chegar na origem (que tem anterior = -1)
        while (atual != -1) {
            if (caminho.length() == 0) {
                caminho.insert(0, atual);
            } else {
                caminho.insert(0, atual + " -> ");
            }
            atual = anterior[atual];
        }
        return caminho.toString();
    }

    // =======================================================
    //  FUNÇÃO AUXILIAR PARA LER INTEIROS COM SEGURANÇA
    // =======================================================
    private static int lerInt(Scanner sc) {
        // Enquanto o próximo token não for um inteiro, pedimos de novo
        while (!sc.hasNextInt()) {
            System.out.print("Digite um número inteiro: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
