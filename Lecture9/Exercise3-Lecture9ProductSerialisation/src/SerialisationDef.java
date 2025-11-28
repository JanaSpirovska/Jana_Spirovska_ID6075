import java.io.Serializable;

public class SerialisationDef implements Serializable {
    private String productName;
    private String productFeature;
    transient private int featureCount;

    //We do not need a constructor, we can use the default constructor

    @Override
    public String toString() {
        return "SerialisationDef{" +
                "productName='" + productName + '\'' +
                ", productFeature='" + productFeature + '\'' +
                ", featureCount=" + featureCount +
                '}';
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductFeature() {
        return productFeature;
    }

    public void setProductFeature(String productFeature) {
        this.productFeature = productFeature;
    }

    public int getFeatureCount() {
        return featureCount;
    }

    public void setFeatureCount(int featureCount) {
        this.featureCount = featureCount;
    }
}
