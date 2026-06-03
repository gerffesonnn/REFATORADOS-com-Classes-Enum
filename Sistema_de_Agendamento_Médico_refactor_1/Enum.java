package Sistema_de_Agendamento_Médico_refactor_1;

enum StatusCadastro {
    CADASTRADO,
    NAO_CADASTRADO,
    BLOQUEADO
}

enum StatusHorario {
    DISPONIVEL,
    OCUPADO,
    EM_ANALISE
}

enum StatusConsulta {
    AGENDADA,
    PENDENTE,
    CANCELADA
}

class AgendamentoMedico {

    private String cpf;
    private String nome;
    private String especialidade;

    private StatusCadastro statusCadastro;
    private StatusHorario statusHorario;
    private StatusConsulta statusConsulta;

    public AgendamentoMedico(String cpf, String nome, String especialidade) {
        this.cpf = cpf;
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public StatusCadastro getStatusCadastro() {
        return statusCadastro;
    }

    public void setStatusCadastro(StatusCadastro statusCadastro) {
        this.statusCadastro = statusCadastro;
    }

    public StatusHorario getStatusHorario() {
        return statusHorario;
    }

    public void setStatusHorario(StatusHorario statusHorario) {
        this.statusHorario = statusHorario;
    }

    public StatusConsulta getStatusConsulta() {
        return statusConsulta;
    }

    public void setStatusConsulta(StatusConsulta statusConsulta) {
        this.statusConsulta = statusConsulta;
    }

    public void agendarConsulta() {

        if (statusCadastro == StatusCadastro.NAO_CADASTRADO) {
            System.out.println("Paciente não cadastrado.");
            return;
        }

        if (statusCadastro == StatusCadastro.BLOQUEADO) {
            System.out.println("Cadastro bloqueado.");
            return;
        }

        if (statusHorario == StatusHorario.EM_ANALISE) {
            System.out.println("Horário em análise.");
            return;
        }

        if (statusHorario == StatusHorario.OCUPADO) {
            System.out.println("Horário indisponível.");
            return;
        }

        statusConsulta = StatusConsulta.AGENDADA;

        System.out.println("Registrando consulta...");
        System.out.println("Enviando confirmação...");
        System.out.println("Consulta agendada com sucesso.");
    }
}