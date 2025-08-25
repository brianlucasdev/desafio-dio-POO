package boot_camp.dominio;
import java.util.LinkedHashSet;
import java.util.Set;

public class dev {
    private int i;
    private String nome;
    private double experiencia;
    private final Set<bootCamp> bootCamps = new LinkedHashSet<>();

    public dev(String Nome){ 
        nome = Nome;
    }

    public String GetNome(){ 
        return nome;
    }

    public void SetNome(String Nome) { 
        nome = Nome;
    }

    public bootCamp GetBootCamp(int index){
        i = 0; 
        for (Object bc : bootCamps.toArray() ){ 
            if (i == index){ 
                return (bootCamp) bc;
            }
            i++;
        }
        return new bootCamp();
    }

    public void InscreverBootCamp(bootCamp BootCamp) { 
        bootCamps.add(BootCamp);
    }

    public void Proguedir(bootCamp BootCamp) { 
        experiencia += BootCamp.Proguessao();
    }

    public double CalcularTotalXp(){ 
        return experiencia;
    }
    
}
