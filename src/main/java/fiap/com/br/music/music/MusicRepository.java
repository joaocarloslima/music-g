package fiap.com.br.music.music;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MusicRepository extends JpaRepository<Music, Long> {

    List<MusicSummary> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT m.id, m.title FROM Music m WHERE m.title LIKE :title") //JPQL
    List<Music> findByAlgoMuitoEspecifico(String title);
}
