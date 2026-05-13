package com.zcm.hp.vo;

import com.zcm.hp.bean.Stock;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
public class StockVo extends Stock {

    private Integer page = 1;
    private Integer limit = 10;
}
