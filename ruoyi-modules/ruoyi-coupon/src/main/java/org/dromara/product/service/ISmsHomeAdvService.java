package org.dromara.product.service;

import org.dromara.product.domain.SmsHomeAdv;
import org.dromara.product.domain.vo.SmsHomeAdvVo;
import org.dromara.product.domain.bo.SmsHomeAdvBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 首页轮播广告Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsHomeAdvService {

    /**
     * 查询首页轮播广告
     *
     * @param id 主键
     * @return 首页轮播广告
     */
    SmsHomeAdvVo queryById(Long id);

    /**
     * 分页查询首页轮播广告列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 首页轮播广告分页列表
     */
    TableDataInfo<SmsHomeAdvVo> queryPageList(SmsHomeAdvBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的首页轮播广告列表
     *
     * @param bo 查询条件
     * @return 首页轮播广告列表
     */
    List<SmsHomeAdvVo> queryList(SmsHomeAdvBo bo);

    /**
     * 新增首页轮播广告
     *
     * @param bo 首页轮播广告
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsHomeAdvBo bo);

    /**
     * 修改首页轮播广告
     *
     * @param bo 首页轮播广告
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsHomeAdvBo bo);

    /**
     * 校验并批量删除首页轮播广告信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
