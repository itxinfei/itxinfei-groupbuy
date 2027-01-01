package com.itxinfei.groupbuy.sys.service;

import com.itxinfei.groupbuy.model.sys.Region;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
 * <p>
 * 地区表 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2023-04-03
 */
public interface RegionService extends IService<Region> {

    //根据区域关键字查询区域列表信息
    List<Region> getRegionByKeyword(String keyword);
}
