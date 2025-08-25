package boot_camp.dominio;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class bootCamp {
    private String nome;
    private String descricao;
    private LocalDate dataInicial;
    private LocalDate dataFinal;
    private Set<conteudo> conteudos = new LinkedHashSet<>();
    private int proguessao;
    private int i;

    public bootCamp(String Nome, String Descricao, LocalDate DataInicial, conteudo ... Conteudos){ 
        nome = Nome;
        descricao = Descricao;
        dataInicial = DataInicial;
        dataFinal = dataInicial.plusDays(60);
        conteudos = new LinkedHashSet<>(Arrays.asList(Conteudos));
    }

    public bootCamp(){}

    public String GetNome(){ 
        return nome;
    }

    public void setNome(String Nome) { 
        nome = Nome;
    }

    public String GetDescricao(){ 
        return descricao;
    }

    public void setDescricao(String Descricao) { 
        descricao = Descricao;
    }

    public LocalDate GetDataInicial(){ 
        return dataInicial;
    }

    public LocalDate GetDataFinal(){ 
        return dataFinal;
    }

    public void SetDataInicial(LocalDate DataInicial) { 
        dataInicial = DataInicial;
        dataFinal = dataInicial.plusDays(60);
    }

    public int GetProguessao(){ 
        return proguessao;
    }

    public double Proguessao() { 
        if(conteudos.size() > proguessao){  
            proguessao++;
            return this.GetConteudo(proguessao - 1).calcularExperiencia();
        } else { return 0;}
    }

    public conteudo GetConteudo(int index){ 
        i = 0; 
        for (Object c : conteudos.toArray() ){ 
            if (i == index){ 
                return (conteudo) c;
            }
            i++;
        }
        return null;
    }

}
