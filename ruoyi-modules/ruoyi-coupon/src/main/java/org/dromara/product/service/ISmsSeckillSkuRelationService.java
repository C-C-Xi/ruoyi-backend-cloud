package org.dromara.product.service;

import org.dromara.product.domain.SmsSeckillSkuRelation;
import org.dromara.product.domain.vo.SmsSeckillSkuRelationVo;
import org.dromara.product.domain.bo.SmsSeckillSkuRelationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 秒杀活动商品关联Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsSeckillSkuRelationService {

    /**
     * 查询秒杀活动商品关联
     *
     * @param id 主键
     * @return 秒杀活动商品关联
     */
    SmsSeckillSkuRelationVo queryById(Long id);

    /**
     * 分页查询秒杀活动商品关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 秒杀活动商品关联分页列表
     */
    TableDataInfo<SmsSeckillSkuRelationVo> queryPageList(SmsSeckillSkuRelationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的秒杀活动商品关联列表
     *
     * @param bo 查询条件
     * @return 秒杀活动商品关联列表
     */
    List<SmsSeckillSkuRelationVo> queryList(SmsSeckillSkuRelationBo bo);

    /**
     * 新增秒杀活动商品关联
     *
     * @param bo 秒杀活动商品关联
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsSeckillSkuRelationBo bo);

    /**
     * 修改秒杀活动商品关联
     *
     * @param bo 秒杀活动商品关联
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsSeckillSkuRelationBo bo);

    /**
     * 校验并批量删除秒杀活动商品关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
