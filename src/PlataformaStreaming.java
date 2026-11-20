import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlataformaStreaming{
    //Uso un Map donde la clave es el ID del canal y el valor es su lista de seguidores
    private Map<String, List<ObservadorVideo>> seguidoresPorCanal;
    public PlataformaStreaming(){
        this.seguidoresPorCanal = new HashMap<>();
    }
    public void suscribir(String idCanal, ObservadorVideo usuario){
        if(usuario == null){
            return;
        }
        //Si el canal todavía no tiene lista de seguidores, la creo
        if(!seguidoresPorCanal.containsKey(idCanal)){
            seguidoresPorCanal.put(idCanal, new ArrayList<>());
        }
        List<ObservadorVideo> seguidores = seguidoresPorCanal.get(idCanal);
        //Evito que el mismo usuario se suscriba dos veces al mismo canal
        if(!seguidores.contains(usuario)){
            seguidores.add(usuario);
        }
    }
    public void desuscribir(String idCanal, ObservadorVideo usuario){
        if(seguidoresPorCanal.containsKey(idCanal)){
            seguidoresPorCanal.get(idCanal).remove(usuario);
        }
    }
    public void publicarVideo(Video video){
        String idCanal = video.getIdCanal();
        System.out.println("\n[Plataforma] El canal '" +idCanal+ "' subió: " +video.getTitulo());
        //Busco solo la lista de seguidores de ese canal puntual
        List<ObservadorVideo> seguidores = seguidoresPorCanal.get(idCanal);
        if(seguidores != null){
            for(ObservadorVideo usuario : seguidores){
                usuario.actualizar(video);
            }
        }
    }
}