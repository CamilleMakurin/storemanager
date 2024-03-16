package com.storemanager.storemanager.product.model.maxima;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Additional {
       private boolean sugar_free;
       private boolean e_free;
       private boolean lactose_free;
       private boolean gluten_free;
       private boolean eco;
       private boolean frozen;
       private boolean is_for_vegetarians;
       private boolean mince;
       private boolean thin_slice;
       private boolean disembowel;
}
