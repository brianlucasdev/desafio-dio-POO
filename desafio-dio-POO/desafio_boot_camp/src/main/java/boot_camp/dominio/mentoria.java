package boot_camp.dominio;
import java.time.LocalDateTime;

public class mentoria extends conteudo {

    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    
    public mentoria(String titulo, String descricao, LocalDateTime DataInicio){ 
        this.SetTitulo(titulo);
        this.SetDescricao(descricao);
        dataInicio = DataInicio;
        dataFim = dataInicio.plusMinutes(45);
    }

    public LocalDateTime GetDataInicio(){ 
        return dataInicio;
    }
    public LocalDateTime GetDataFim(){ 
        return dataFim;
    }

    public void SetDataInicio(LocalDateTime DataInicio) { 
        dataInicio = DataInicio;
    }

    @Override
    public double calcularExperiencia() {
        return experienciaBase * 5;
    }

}
