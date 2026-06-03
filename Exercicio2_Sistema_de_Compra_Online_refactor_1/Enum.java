package Exercicio2_Sistema_de_Compra_Online_refactor_1;

enum FormaPagamento {
    PIX,
    CREDITO,
    DEBITO
}

enum StatusPagamento {
    APROVADO,
    PENDENTE,
    RECUSADO
}

enum TipoFrete {
    GRATIS,
    NORMAL,
    EXPRESSO
}

enum StatusPedido {
    PROCESSANDO,
    CONFIRMADO,
    CANCELADO
}

class CompraOnline {

    private String nome;
    private String cpf;
    private String endereco;
    private FormaPagamento formaPagamento;

    private double valorCompra;
    private double frete;
    private double total;

    private TipoFrete tipoFrete;
    private StatusPagamento statusPagamento;
    private StatusPedido statusPedido;

    public CompraOnline(String nome,
                        String cpf,
                        String endereco,
                        FormaPagamento formaPagamento,
                        double valorCompra) {

        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.formaPagamento = formaPagamento;
        this.valorCompra = valorCompra;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public double getFrete() {
        return frete;
    }

    public void setFrete(double frete) {
        this.frete = frete;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public TipoFrete getTipoFrete() {
        return tipoFrete;
    }

    public void setTipoFrete(TipoFrete tipoFrete) {
        this.tipoFrete = tipoFrete;
    }

    public StatusPagamento getStatusPagamento() {
        return statusPagamento;
    }

    public void setStatusPagamento(StatusPagamento statusPagamento) {
        this.statusPagamento = statusPagamento;
    }

    public StatusPedido getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(StatusPedido statusPedido) {
        this.statusPedido = statusPedido;
    }

    public void calcularFrete() {

        if (valorCompra > 500) {

            tipoFrete = TipoFrete.GRATIS;
            frete = 0;

            System.out.println("Frete grátis!");

        } else {

            tipoFrete = TipoFrete.NORMAL;
            frete = 25;

            System.out.println("Frete de R$ 25,00 adicionado.");
        }

        total = valorCompra + frete;
    }

    public void finalizarCompra() {

        System.out.println("Forma de pagamento: " + formaPagamento);

        switch (statusPagamento) {

            case RECUSADO:

                statusPedido = StatusPedido.CANCELADO;

                System.out.println("Pagamento não autorizado.");
                System.out.println("Pedido encerrado.");
                break;

            case PENDENTE:

                statusPedido = StatusPedido.PROCESSANDO;

                System.out.println("Pagamento pendente.");
                System.out.println("Aguardando confirmação.");
                break;

            case APROVADO:

                statusPedido = StatusPedido.CONFIRMADO;

                int numeroPedido = (int) (Math.random() * 10000);

                System.out.println("Número do pedido: " + numeroPedido);
                System.out.println("Compra registrada.");
                System.out.println("Confirmação enviada.");
                System.out.println("Status do pedido: " + statusPedido);
                System.out.println("Compra realizada com sucesso.");
                break;
        }
    }
}

