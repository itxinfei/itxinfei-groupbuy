package com.itxinfei.groupbuy.vo.product;

import com.itxinfei.groupbuy.model.product.*;
import com.itxinfei.groupbuy.model.product.SkuAttrValue;
import com.itxinfei.groupbuy.model.product.SkuImage;
import com.itxinfei.groupbuy.model.product.SkuInfo;
import com.itxinfei.groupbuy.model.product.SkuPoster;
import lombok.Data;

import java.util.List;

@Data
public class SkuInfoVo extends SkuInfo {

	private List<SkuPoster> skuPosterList;

	private List<SkuAttrValue> skuAttrValueList;

	private List<SkuImage> skuImagesList;

}

