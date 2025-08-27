package fullstackCrud.com.fullStackCrud.Controller;

import fullstackCrud.com.fullStackCrud.Model.NdcAttribute;
import fullstackCrud.com.fullStackCrud.Service.NdcAttributeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/")
@CrossOrigin("*")
public class NdcAttributeController {

    @Autowired
    private NdcAttributeService ndcAttributeService;

    // Get all ndcAttributes
    @GetMapping("/ndcAttributes")
    public List<NdcAttribute> getAllNdcAttribute() {
        return ndcAttributeService.getAllNdcAttribute();
    }

    // Create ndcAttribute
    @PostMapping("/ndcAttributes")
    public NdcAttribute createNdcAttribute(@RequestBody NdcAttribute ndcAttribute) {
        return ndcAttributeService.createNdcAttribute(ndcAttribute);
    }

    // Get NdcAttribute by id
    @GetMapping("/ndcAttributes/{id}")
    public ResponseEntity<NdcAttribute> getNdcAttributeByID(@PathVariable("id") long id) {
        return new ResponseEntity<>(ndcAttributeService.getNdcAttributeByID(id), HttpStatus.OK);
    }

    // Update NdcAttribute
    @PutMapping("/ndcAttributes/{id}")
    public ResponseEntity<NdcAttribute> updateNdcAttribute(
            @PathVariable("id") long id,
            @RequestBody NdcAttribute ndcAttribute) {
        return new ResponseEntity<>(ndcAttributeService.updateNdcAttribute(id, ndcAttribute), HttpStatus.OK);
    }

    // Delete NdcAttribute
    @DeleteMapping("/ndcAttributes/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteNdcAttribute(@PathVariable("id") long id) {
        return new ResponseEntity<>(ndcAttributeService.deleteNdcAttribute(id), HttpStatus.OK);
    }
}
