package com.itxinfei.groupbuy.acl.service.impl;

import com.itxinfei.groupbuy.acl.mapper.AdminRoleMapper;
import com.itxinfei.groupbuy.acl.service.AdminRoleService;
import com.itxinfei.groupbuy.model.acl.AdminRole;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class AdminRoleServiceImpl extends ServiceImpl<AdminRoleMapper, AdminRole> implements AdminRoleService {
}
