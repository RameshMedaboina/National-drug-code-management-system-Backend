package fullstackCrud.com.fullStackCrud.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "ndc_attributes")
public class NdcAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "ndc", nullable = false)
    private String ndc;

    @Column(name = "genericname", nullable = false)
    private String genericName;

    @Column(name = "brandname", nullable = false)
    private String brandName;

    @Column(name = "package", nullable = false)
    private String pkg;

    
    public NdcAttribute() {
    }

    
    public NdcAttribute(long id, String ndc, String genericName, String brandName, String pkg) {
        this.id = id;
        this.ndc = ndc;
        this.genericName = genericName;
        this.brandName = brandName;
        this.pkg = pkg;
    }

  
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNdc() {
        return ndc;
    }

    public void setNdc(String ndc) {
        this.ndc = ndc;
    }

    public String getGenericName() {
        return genericName;
    }

    public void setGenericName(String genericName) {
        this.genericName = genericName;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getPkg() {
        return pkg;
    }

    public void setPkg(String pkg) {
        this.pkg = pkg;
    }
}
