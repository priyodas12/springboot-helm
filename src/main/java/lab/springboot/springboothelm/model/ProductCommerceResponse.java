package lab.springboot.springboothelm.model;

import lab.springboot.springboothelm.orm.model.CommerceProduct;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class ProductCommerceResponse {
    private String traceId;
    private List<CommerceProduct> commerceProducts;
    private long responseTime;

}
