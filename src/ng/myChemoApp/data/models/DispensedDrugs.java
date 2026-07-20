package ng.myChemo.data.models;

import java.time.LocalDateTime;
import java.util.List;

public class DispensedDrugs {

    private Long id;
    private List<DispensedDrug> dispensedDrugs;
    private LocalDateTime saleDateTime;
    private User dispenedBy;

    public LocalDateTime getSaleDateTime() {
        return saleDateTime;
    }

    public void setSaleDateTime(LocalDateTime saleDateTime) {
        this.saleDateTime = saleDateTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<DispensedDrug> getDispensedDrugs() {
        return dispensedDrugs;
    }

    public void setDispensedDrugs(List<DispensedDrug> dispensedDrugs) {
        this.dispensedDrugs = dispensedDrugs;
    }

    public User getDispenedBy() {
        return dispenedBy;
    }

    public void setDispenedBy(User dispenedBy) {
        this.dispenedBy = dispenedBy;
    }







}
