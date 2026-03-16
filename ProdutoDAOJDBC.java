import java.util.ArrayList;
import java.util.List;

public class ProdutoDAOJDBC implements ProdutoDAO {

    private List<Produto> produtos = new ArrayList<>();

    @Override
    public void inserir(Produto produto) {
        System.out.println("Inserindo produto no banco...");
        produtos.add(produto);
    }

    @Override
    public List<Produto> listar() {
        System.out.println("Buscando produtos no banco...");
        return produtos;
    }

    @Override
    public Produto buscarPorId(int id) {

        for (Produto p : produtos) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    @Override
    public void remover(int id) {

        Produto p = buscarPorId(id);

        if (p != null) {
            produtos.remove(p);
            System.out.println("Produto removido do banco.");
        }
    }
}