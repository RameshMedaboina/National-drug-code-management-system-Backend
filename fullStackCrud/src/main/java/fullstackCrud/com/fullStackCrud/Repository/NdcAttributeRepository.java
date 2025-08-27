package fullstackCrud.com.fullStackCrud.Repository;

import fullstackCrud.com.fullStackCrud.Model.NdcAttribute;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NdcAttributeRepository extends JpaRepository<NdcAttribute,Long> {
    //crud
}
