package com.itxinfei.groupbuy.common.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@MapperScan("com.itxinfei.groupbuy.*.mapper")
@EnableTransactionManagement
public class MybatisPlusConfig {

    /**
     * 分页插件
     *
     * <p>mybatis-plus 3.5.18 起已移除 useDeprecatedExecutor（旧执行器随之删除），
     * 不再需要 ConfigurationCustomizer 关闭它。</p>
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}