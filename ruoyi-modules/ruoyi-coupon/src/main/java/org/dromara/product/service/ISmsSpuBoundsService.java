package org.dromara.product.service;

import org.dromara.product.domain.SmsSpuBounds;
import org.dromara.product.domain.vo.SmsSpuBoundsVo;
import org.dromara.product.domain.bo.SmsSpuBoundsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品spu积分设置Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsSpuBoundsService {

    /**
     * 查询商品spu积分设置
     *
     * @param id 主键
     * @return 商品spu积分设置
     */
    SmsSpuBoundsVo queryById(Long id);

    /**
     * 分页查询商品spu积分设置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品spu积分设置分页列表
     */
    TableDataInfo<SmsSpuBoundsVo> queryPageList(SmsSpuBoundsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品spu积分设置列表
     *
     * @param bo 查询条件
     * @return 商品spu积分设置列表
     */
    List<SmsSpuBoundsVo> queryList(SmsSpuBoundsBo bo);

    /**
     * 新增商品spu积分设置
     *
     * @param bo 商品spu积分设置
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsSpuBoundsBo bo);

    /**
     * 修改商品spu积分设置
     *
     * @param bo 商品spu积分设置
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsSpuBoundsBo bo);

    /**
     * 校验并批量删除商品spu积分设置信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
