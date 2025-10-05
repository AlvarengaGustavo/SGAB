package sgab.model.service;

import java.util.List;
import sgab.model.dao.PessoasDAO;
import sgab.model.dto.Pessoa;
import sgab.model.dto.util.UsuarioTipo;
import sgab.model.exception.NegocioException;

public class GestaoUsuarioService {

    private PessoasDAO pessoaDAO;

    public GestaoUsuarioService() {
        pessoaDAO = PessoasDAO.getInstance();
    }

    public void cadastrar(Long pessoaId, UsuarioTipo usrTipo) {
        Pessoa pessoa = pessoaDAO.pesquisar(pessoaId);
        // Observação: falta verificação de nulos e validação de estado
        if (pessoa == null)
            throw new IllegalArgumentException("Pessoa id=" + pessoaId + " não encontrada.");

        // Sugestão: mover lógica de alteração de tipo para a entidade Pessoa ou para um
        // método
        // específico do DAO/Service (ex.: pessoa.addTipo/ removeTipo) para centralizar
        // regras de negócio.
        pessoa.setTipo(usrTipo);
        pessoaDAO.alterar(pessoa);
    }

    public void excluirUsuario(Long pessoaId, UsuarioTipo usrTipo) {

        Pessoa usr = pessoaDAO.pesquisar(pessoaId);

        if (usr == null)
            throw new NegocioException("Pessoa 'id=" + pessoaId + "'não encontrada!");

        usr.removerTipo(usrTipo);
    }

    public List<Pessoa> pesquisarPorTipo(UsuarioTipo usrTipo) {
        List<Pessoa> listPessoa = pessoaDAO.listarAtivosPorTipo(usrTipo);
        return listPessoa;
    }
}

/*
 * Comentários de code review:
 * - O serviço delega diretamente ao DAO, mas falta camada de
 * validação/contratos claros.
 * - Para melhorar testabilidade, injetar o DAO via construtor (já faz) e
 * considerar usar interfaces
 * para facilitar mocks nas unidades de teste.
 * - Considerar tratar transações nesta camada (begin/commit/rollback) ou
 * delegar a um gerenciador
 * de transação quando houver persistência real (JPA/DB).
 */
