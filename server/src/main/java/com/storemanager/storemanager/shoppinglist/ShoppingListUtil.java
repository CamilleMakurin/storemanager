package com.storemanager.storemanager.shoppinglist;

import com.storemanager.storemanager.exception.StoreManagerException;
import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ShoppingListUtil {

    public List<String> convertToList(String productTagsString) {
        if (StringUtils.isEmpty(productTagsString)){
            throw new StoreManagerException("Failed to parser product tags string: string is empty");
        }
        return Arrays.stream(productTagsString.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }

}
