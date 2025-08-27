package fullstackCrud.com.fullStackCrud.Service.Impl;

import fullstackCrud.com.fullStackCrud.Exception.ResourceNotFoundException;
import fullstackCrud.com.fullStackCrud.Model.NdcAttribute;
import fullstackCrud.com.fullStackCrud.Repository.NdcAttributeRepository;
import fullstackCrud.com.fullStackCrud.Service.NdcAttributeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NdcAttributeServiceImpl implements NdcAttributeService {

    @Autowired
    public NdcAttributeRepository ndcAttributeRepository;

    //Get all ndcAttribute
    @Override
    public List<NdcAttribute> getAllNdcAttribute() {
        return ndcAttributeRepository.findAll();
    }

    //Create ndcAttribute
    @Override
    public NdcAttribute createNdcAttribute(NdcAttribute ndcAttribute) {
        return ndcAttributeRepository.save(ndcAttribute);
    }

    //Get NdcAttribute by id
    @Override
    public NdcAttribute getNdcAttributeByID(long id) {
    	NdcAttribute exsitingNdcAttribute = ndcAttributeRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("ndcAttribute Not Existing with id: "+id)
        );
        return exsitingNdcAttribute;
    }

    //Update NdcAttribute
    @Override
    public NdcAttribute updateNdcAttribute(Long id, NdcAttribute ndcAttribute) {
        //get NdcAttribute from db by id
    	NdcAttribute exsitingNdcAttribute = ndcAttributeRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("NdcAttribute Not Existing with id: "+id)
        );
    	exsitingNdcAttribute.setGenericName(ndcAttribute.getGenericName());
        exsitingNdcAttribute.setBrandName(ndcAttribute.getBrandName());
        exsitingNdcAttribute.setPkg(ndcAttribute.getPkg());
        //save updated NdcAttribute object
        NdcAttribute updatedNdcAttribute = ndcAttributeRepository.save(exsitingNdcAttribute);
        return updatedNdcAttribute;
    }

    //delete ndcAttribute
    @Override
    public Map<String, Boolean> deleteNdcAttribute(Long id) {
        //get student from db by id
    	NdcAttribute exsitingndcAttribute = ndcAttributeRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("NdcAttribute Not Existing with id: "+id)
        );
        ndcAttributeRepository.delete(exsitingndcAttribute);
        Map<String,Boolean> response = new HashMap<>();
        response.put("Deleted",Boolean.TRUE);
        return response;
    }
}
