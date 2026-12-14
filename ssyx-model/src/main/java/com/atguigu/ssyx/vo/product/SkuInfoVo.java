package com.atguigu.ssyx.vo.product;

import com.atguigu.ssyx.model.product.*;
import com.atguigu.ssyx.model.product.SkuAttrValue;
import com.atguigu.ssyx.model.product.SkuImage;
import com.atguigu.ssyx.model.product.SkuInfo;
import com.atguigu.ssyx.model.product.SkuPoster;
import lombok.Data;

import java.util.List;

@Data
public class SkuInfoVo extends SkuInfo {

	private List<SkuPoster> skuPosterList;

	private List<SkuAttrValue> skuAttrValueList;

	private List<SkuImage> skuImagesList;

}

