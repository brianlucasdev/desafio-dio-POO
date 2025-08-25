package boot_camp.dominio;

public class curso extends conteudo {
    private double cargaHoraria;
    
    public curso(String titulo, String descricao, double CargaHoraria){ 
        this.SetTitulo(titulo);
        this.SetDescricao(descricao);
        cargaHoraria = CargaHoraria;
    }

    public double GetcargaHoraria(){ 
        return cargaHoraria;
    }

    public void SetCargaHoraria(double CargaHoraria) { 
        cargaHoraria = CargaHoraria;
    }

    @Override
    public double calcularExperiencia() {
        return experienciaBase * cargaHoraria;
    }

}
