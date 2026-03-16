public class Main {

    public static void main(String[] args) {

        // Troque aqui para testar
        ProdutoDAO dao = new ProdutoDAOLista();
        // ProdutoDAO dao = new ProdutoDAOJDBC();

        dao.inserir(new Produto(1, "Mouse", 50.0));
        dao.inserir(new Produto(2, "Teclado", 120.0));
        dao.inserir(new Produto(3, "Monitor", 900.0));

        System.out.println("Lista de produtos:");

        for (Produto p : dao.listar()) {
            System.out.println(p);
        }

        System.out.println("\nBuscando produto ID 2:");
        System.out.println(dao.buscarPorId(2));

        System.out.println("\nRemovendo produto ID 1");
        dao.remover(1);

        System.out.println("\nLista após remoção:");

        for (Produto p : dao.listar()) {
            System.out.println(p);
        }
    }
}