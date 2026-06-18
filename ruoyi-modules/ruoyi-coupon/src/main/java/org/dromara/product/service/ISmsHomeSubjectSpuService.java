package org.dromara.product.service;

import org.dromara.product.domain.SmsHomeSubjectSpu;
import org.dromara.product.domain.vo.SmsHomeSubjectSpuVo;
import org.dromara.product.domain.bo.SmsHomeSubjectSpuBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 专题商品Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsHomeSubjectSpuService {

    /**
     * 查询专题商品
     *
     * @param id 主键
     * @return 专题商品
     */
    SmsHomeSubjectSpuVo queryById(Long id);

    /**
     * 分页查询专题商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 专题商品分页列表
     */
    TableDataInfo<SmsHomeSubjectSpuVo> queryPageList(SmsHomeSubjectSpuBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的专题商品列表
     *
     * @param bo 查询条件
     * @return 专题商品列表
     */
    List<SmsHomeSubjectSpuVo> queryList(SmsHomeSubjectSpuBo bo);

    /**
     * 新增专题商品
     *
     * @param bo 专题商品
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsHomeSubjectSpuBo bo);

    /**
     * 修改专题商品
     *
     * @param bo 专题商品
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsHomeSubjectSpuBo bo);

    /**
     * 校验并批量删除专题商品信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
