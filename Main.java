public class Main {

    public static void main(String[] args) {

        
        ProdutoDAO dao = new ProdutoDAOLista();
        //testar dps, isso aq nao ta funcioanndo, testar com:
        // ProdutoDAO dao = new ProdutoDAOJDBC();

        dao.inserir(new Produto(1, "Mouse", 50.0));
        dao.inserir(new Produto(2, "Teclado", 120.0));
        dao.inserir(new Produto(3, "Placa de vídeo", 900.0));

        System.out.println("Lista de produtos:");

        for (Produto p : dao.listar()) {
            System.out.println(p);
        }

        System.out.println("\nBuscando produto ID 1:");
        System.out.println(dao.buscarPorId(1));

        System.out.println("\nRemovendo produto ID 2");
        dao.remover(2);

        System.out.println("\nLista após remoção:");

        for (Produto p : dao.listar()) {
            System.out.println(p);
        }
    }
}