package sgab.model.dao;

public interface GenericDeleteDAO<E, K> extends GenericDAO<E, K> {
    void delete(K key);
}

/*
 * Comentários de code review:
 * - Consistência de nomenclatura: o método 'delete' poderia seguir
 * português/inglês unificado
 * no projeto (por exemplo: excluir). Misturar línguas pode gerar confusão.
 * - Se a deleção for lógica (soft delete) em vez de física, documentar esse
 * comportamento no contrato.
 */
