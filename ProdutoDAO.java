import java.util.List;


//todo método interface é um metodo abstrato, colocar public abstract seria redundante. Ent aq, não precisou mesmo.
public interface ProdutoDAO {

    void inserir(Produto produto);

    List<Produto> listar();

    Produto buscarPorId(int id);

    void remover(int id);
}   