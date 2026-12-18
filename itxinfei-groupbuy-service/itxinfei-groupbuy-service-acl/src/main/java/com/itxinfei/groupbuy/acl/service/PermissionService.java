package com.itxinfei.groupbuy.acl.service;

import com.itxinfei.groupbuy.model.acl.Permission;
import com.baomidou.mybatisplus.spring.service.IService;

import java.util.List;

public interface PermissionService extends IService<Permission> {

    //查询所有菜单
    List<Permission> queryAllPermission();

    //递归删除菜单
    void removeChildById(Long id);
}
