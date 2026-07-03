package API.obra.repository;
import API.obra.model.ObraMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ObraMaterialRepository extends JpaRepository<ObraMaterial, Long> {

    List<ObraMaterial> findByObraId(Long obraId);

    List<ObraMaterial> findByMaterialId(Long materialId);
}

