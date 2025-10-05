package sgab.model.service;

import java.util.List;
import sgab.model.dao.PessoasDAO;
import sgab.model.dto.Pessoa;
import sgab.model.dto.util.PessoaHelper;
import sgab.model.exception.NegocioException;

public class GestaoPessoasService {
    private PessoasDAO pessoasDAO;

    public GestaoPessoasService() {
        pessoasDAO = PessoasDAO.getInstance();
    }

    public Long cadastrar(Pessoa pessoa) {
        List<String> exMsgs = PessoaHelper.validarPessoa(pessoa, pessoasDAO);

        if (!exMsgs.isEmpty()) {
            throw new NegocioException(exMsgs);
        }

        pessoasDAO.inserir(pessoa);
        return pessoa.getId();
    }

    public void excluir(Pessoa pessoa) {
        pessoasDAO.delete(pessoa.getId());
    }

    public List<Pessoa> pesquisarAtivos() {
        return pessoasDAO.listarAtivos();
    }

    public Pessoa pesquisarPorId(Long id) {
        return pessoasDAO.pesquisar(id);
    }

    public Pessoa pesquisarConta(String login, String senha) {

        Pessoa result = pessoasDAO.pesquisarLoginSenha(login, senha);
        return result;
    }

    public Pessoa pesquisarPorLogin(String login) {
        Pessoa result = pessoasDAO.pesquisarLogin(login);
        return result;
    }

    public void alterar(Pessoa pessoa) {
        List<String> exMsgs = PessoaHelper.validarAlteracao(pessoa, pessoasDAO);

        if (!exMsgs.isEmpty())
            throw new NegocioException(exMsgs);

        pessoasDAO.alterar(pessoa);
    }
}

/*
 * Comentários de code review:
 * - Boas práticas: o serviço realiza validação através de um helper, o que é
 * bom. Verifique se
 * o helper valida também regras dependentes de estado da persistência (ex.:
 * login único)
 * e se lança exceções com mensagens claras (já faz retornando lista de
 * mensagens).
 * - Sugestão de melhoria arquitetural: separar validação (PessoaHelper) da
 * aplicação de regras de
 * negócio (GestaoPessoasService). Isso permite reutilizar validações (ex.: em
 * API/CLI) sem
 * acoplar à camada de serviço.
 * - Em métodos que lidam com credenciais (pesquisarConta), considerar uma
 * política de timing-attack
 * e retornar resultados genéricos (não dizer se login ou senha está incorreto)
 * para evitar
 * vazamento de informação através de mensagens.
 * - Considere adicionar logs estruturados (não imprimir senhas) e métricas para
 * operações críticas.
 */
