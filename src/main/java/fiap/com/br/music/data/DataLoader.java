package fiap.com.br.music.data;

import fiap.com.br.music.genre.Genre;
import fiap.com.br.music.genre.GenreRepository;
import fiap.com.br.music.music.Music;
import fiap.com.br.music.music.MusicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final GenreRepository genreRepository;
    private final MusicRepository musicRepository;

    @Override
    public void run(String... args) throws Exception {

        var pop = new Genre("Pop");
        var rock = new Genre("Rock");
        var samba = new Genre("Samba");
        var funk = new Genre("Funk");
        var sertanejo = new Genre("Sertanejo");
        var mpb = new Genre("MPB");
        var hipHop = new Genre("Hip Hop");
        var eletronica = new Genre("Eletronica");
        var jazz = new Genre("Jazz");
        var reggae = new Genre("Reggae");

        genreRepository.saveAll(List.of(pop, rock, samba, funk, sertanejo, mpb, hipHop, eletronica, jazz, reggae));

        var musics = List.of(
                Music.builder().title("Caneta Azul").durationSeconds(120).genres(List.of(pop)).build(),
                Music.builder().title("Noite de Verao").durationSeconds(188).genres(List.of(pop, eletronica)).build(),
                Music.builder().title("Cidade Neon").durationSeconds(204).genres(List.of(pop)).build(),
                Music.builder().title("Estrada de Pedra").durationSeconds(230).genres(List.of(rock)).build(),
                Music.builder().title("Guitarra em Chamas").durationSeconds(246).genres(List.of(rock)).build(),
                Music.builder().title("Vento do Sul").durationSeconds(212).genres(List.of(rock, reggae)).build(),
                Music.builder().title("Batucada da Praca").durationSeconds(195).genres(List.of(samba)).build(),
                Music.builder().title("Roda Ate Amanhecer").durationSeconds(225).genres(List.of(samba, mpb)).build(),
                Music.builder().title("Passo de Carnaval").durationSeconds(178).genres(List.of(samba)).build(),
                Music.builder().title("Pancada no Grave").durationSeconds(167).genres(List.of(funk)).build(),
                Music.builder().title("Baile da Meia Noite").durationSeconds(181).genres(List.of(funk, hipHop)).build(),
                Music.builder().title("Ritmo de Favela").durationSeconds(173).genres(List.of(funk)).build(),
                Music.builder().title("Chapeu e Violao").durationSeconds(210).genres(List.of(sertanejo)).build(),
                Music.builder().title("Saudade da Roca").durationSeconds(238).genres(List.of(sertanejo)).build(),
                Music.builder().title("Lua no Interior").durationSeconds(219).genres(List.of(sertanejo, mpb)).build(),
                Music.builder().title("Janela da Alma").durationSeconds(227).genres(List.of(mpb)).build(),
                Music.builder().title("Tarde em Ipanema").durationSeconds(241).genres(List.of(mpb, jazz)).build(),
                Music.builder().title("Carta sem Fim").durationSeconds(214).genres(List.of(mpb)).build(),
                Music.builder().title("Rima na Avenida").durationSeconds(190).genres(List.of(hipHop)).build(),
                Music.builder().title("Linha de Frente").durationSeconds(201).genres(List.of(hipHop)).build(),
                Music.builder().title("Flow Tropical").durationSeconds(186).genres(List.of(hipHop, reggae)).build(),
                Music.builder().title("Pulso Digital").durationSeconds(209).genres(List.of(eletronica)).build(),
                Music.builder().title("Frequencia Alta").durationSeconds(216).genres(List.of(eletronica, pop)).build(),
                Music.builder().title("Luzes da Madrugada").durationSeconds(223).genres(List.of(eletronica)).build(),
                Music.builder().title("Blue da Esquina").durationSeconds(252).genres(List.of(jazz)).build(),
                Music.builder().title("Solo em Veludo").durationSeconds(268).genres(List.of(jazz)).build(),
                Music.builder().title("Cafe e Sax").durationSeconds(244).genres(List.of(jazz, mpb)).build(),
                Music.builder().title("Mare Positiva").durationSeconds(207).genres(List.of(reggae)).build(),
                Music.builder().title("Ilha do Som").durationSeconds(199).genres(List.of(reggae)).build(),
                Music.builder().title("Brisa e Contratempo").durationSeconds(215).genres(List.of(reggae, rock)).build()
        );

        musicRepository.saveAll(musics);
    }
}
