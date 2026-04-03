import java.util.ArrayList;

public class Carrinho {
    private ArrayList<Produto> lista = new ArrayList<>();

    public void adicionar(Produto p) {
        lista.add(p);
    }

    public void listar() {
        if (lista.size() == 0) {
            System.out.println("Carrinho vazio");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println(i + " - " + lista.get(i).getNome());
            }
        }
    }

    public void remover(int i) {
        if (i >= 0 && i < lista.size()) {
            lista.remove(i);
        } else {
            System.out.println("Índice inválido");
        }
    }

    public void editar(int i, Produto novo) {
        if (i >= 0 && i < lista.size()) {
            lista.set(i, novo);
        } else {
            System.out.println("Índice inválido");
        }
    }
}