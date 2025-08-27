package fullstackCrud.com.fullStackCrud.Service;
import fullstackCrud.com.fullStackCrud.Model.NdcAttribute;



import java.util.List;
import java.util.Map;

public interface NdcAttributeService {
    public List<NdcAttribute> getAllNdcAttribute();
    public NdcAttribute createNdcAttribute(NdcAttribute ndcAttribute);
    public NdcAttribute getNdcAttributeByID(long id);
    public NdcAttribute updateNdcAttribute(Long id,NdcAttribute ndcAttribute);
    public Map<String,Boolean> deleteNdcAttribute(Long id);
}
