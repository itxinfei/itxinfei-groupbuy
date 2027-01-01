package com.itxinfei.groupbuy.product.service;

import com.itxinfei.groupbuy.model.product.Attr;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

/**
 * <p>
 * 商品属性 服务类
 * </p>
 *
 * @author itxinfei（心飞为你飞）
 * @since 2023-04-04
 */
public interface AttrService extends IService<Attr> {

    //根据平台属性分组id查询
    List<Attr> getAttrListByGroupId(Long groupId);
}
