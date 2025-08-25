package boot_camp.dominio;

public abstract class conteudo {
    private String titulo;
    private String descricao;
    protected static final double experienciaBase = 10;

    public String GetTitulo() { 
        return titulo;
    }
    public void SetTitulo(String Titulo) { 
        titulo = Titulo;
    }

    public String Getdescricao() { 
        return descricao;
    }
    public void SetDescricao(String Descricao) { 
        descricao = Descricao;
    }

    public abstract double calcularExperiencia();

}
