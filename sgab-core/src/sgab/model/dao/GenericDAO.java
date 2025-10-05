package sgab.model.dao;

public interface GenericDAO<E, K> {
    void inserir(E entidade);

    void alterar(E entidade);

    E pesquisar(K key);
}

/*
 * Comentários de code review:
 * - Interface minimalista, o que é bom, mas faltam métodos comuns como
 * listarTodos(),
 * listarAtivos(), ou consulta por filtros. Considere extrair uma interface
 * ReadOnlyDAO
 * (pesquisar, listar) e uma WriteDAO (inserir, alterar, deletar) para compor
 * flexivelmente.
 * - Poderia-se adicionar documentação JavaDoc para explicar contratos (por
 * exemplo: quando
 * inserir deve setar o id? Quem gera a chave?). Isso reduz ambiguidade entre
 * implementações.
 */
