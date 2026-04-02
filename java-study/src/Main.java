public class Main {
    public static void main(String[] args) {
        int[] inicial = {1,2};
        // 0[1][2]
        int[] destino = new int[inicial.length + 3];
        // [][]0[][][]

        System.arraycopy(inicial, 0, destino, 0, inicial.length);

        Aluno aluno = new Aluno();
    }

    public int sum(int a, int b) {
        return a + b;
    }
}