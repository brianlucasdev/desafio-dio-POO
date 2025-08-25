package boot_camp.dominio;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        curso cursoJava1 = new curso(
            "java basico", 
            "o basico sobre java e progamacao orientada a objeto",
            3d);
        mentoria mentoriaJava = new mentoria(
            "tirando duvidas", 
            "explicacoes e tirando duvidas",
            LocalDateTime.now().plusDays(3));
        curso cursoJava2 = new curso(
            "java imtermediario", 
            "o intermediario sobre java e progamacao orientada a objeto", 
            5);
        bootCamp bootCampJava = new bootCamp(
            "curso sobre java", 
            "aprenda java do zero ao intermediario",
            LocalDate.now(), 
            cursoJava1, 
            mentoriaJava, 
            cursoJava2);
        bootCamp bootCampJava2 = new bootCamp(
            "curso sobre java2", 
            "aprenda java do zero ao intermediario",
            LocalDate.now(), 
            cursoJava1, 
            mentoriaJava, 
            cursoJava2);
        dev joao = new dev("joao");
        joao.InscreverBootCamp(bootCampJava);
        joao.InscreverBootCamp(bootCampJava2);
        dev maria = new dev("maria");
        maria.InscreverBootCamp(bootCampJava);
        joao.Proguedir(joao.GetBootCamp(0));
        System.out.println(joao.CalcularTotalXp());
        maria.Proguedir(maria.GetBootCamp(0));
        System.out.println(maria.CalcularTotalXp());
        joao.Proguedir(joao.GetBootCamp(1));
        System.out.println(joao.CalcularTotalXp());    
    }
}