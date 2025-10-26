import java.util.LinkedList;

public class Cadastro<T> {
        LinkedList<T> listaGenerica =  new LinkedList<>();

        public void cadastrarObjeto(T objeto) {
            listaGenerica.add(objeto);
        }

        public void removerObjeto(T objeto) {
            listaGenerica.remove(objeto);
        }

        public void listarObjeto() {
            if (listaGenerica.isEmpty()) {
                System.out.println("Lista Vazia");
            }
            for (T objeto : listaGenerica) {
                System.out.println(objeto);
            }
        }

        public void removerPorIndice(int indice) {
            listaGenerica.remove(indice);
        }

        public void acessarPorIndice(int indice) {
            System.out.println(listaGenerica.get(indice));;
        }

        public void adicionarNoInicio(T objeto) {
            listaGenerica.addFirst(objeto);
        }
}
