package org.kaspi.labmodule2project2.utils;

import org.apache.commons.codec.digest.DigestUtils;
import org.kaspi.labmodule2project2.domain.dto.DeliveryDto;
import org.springframework.stereotype.Component;


@Component
public class DeliveryDedupKeyGenerator {

    public String generate(DeliveryDto dto) {
        return "delivery:dedup:" + DigestUtils.sha256Hex(
                dto.productId() + "|" +
                        dto.address() + "|" +
                        dto.status()
        );
    }
}

