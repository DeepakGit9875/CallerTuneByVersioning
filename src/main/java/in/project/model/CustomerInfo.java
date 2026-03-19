package in.project.model;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
public class CustomerInfo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cId;

    private String cName;
    private Long mobileNum;
    private String ringTone;

    @Version
    private Long versionId;

    public void setcId(Long cId) {
        this.cId = cId;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }

    public void setMobileNum(Long mobileNum) {
        this.mobileNum = mobileNum;
    }

    public void setRingTone(String ringTone) {
        this.ringTone = ringTone;
    }

    public void setVersionId(Long versionId) {
        this.versionId = versionId;
    }

    public Long getVersionId() {
        return versionId;
    }

    public String getRingTone() {
        return ringTone;
    }

    public Long getMobileNum() {
        return mobileNum;
    }

    public String getcName() {
        return cName;
    }

    public Long getcId() {
        return cId;
    }

    @Override
    public String toString() {
        return "CustomerInfo{" +
                "cId=" + cId +
                ", cName='" + cName + '\'' +
                ", mobileNum=" + mobileNum +
                ", ringTone='" + ringTone + '\'' +
                ", versionId=" + versionId +
                '}';
    }
}
