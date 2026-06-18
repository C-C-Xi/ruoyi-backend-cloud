package org.dromara.product.service;

import org.dromara.product.domain.PmsSpuInfoDesc;
import org.dromara.product.domain.vo.PmsSpuInfoDescVo;
import org.dromara.product.domain.bo.PmsSpuInfoDescBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * spu信息介绍Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsSpuInfoDescService {

    /**
     * 查询spu信息介绍
     *
     * @param spuId 主键
     * @return spu信息介绍
     */
    PmsSpuInfoDescVo queryById(Long spuId);

    /**
     * 分页查询spu信息介绍列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return spu信息介绍分页列表
     */
    TableDataInfo<PmsSpuInfoDescVo> queryPageList(PmsSpuInfoDescBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的spu信息介绍列表
     *
     * @param bo 查询条件
     * @return spu信息介绍列表
     */
    List<PmsSpuInfoDescVo> queryList(PmsSpuInfoDescBo bo);

    /**
     * 新增spu信息介绍
     *
     * @param bo spu信息介绍
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsSpuInfoDescBo bo);

    /**
     * 修改spu信息介绍
     *
     * @param bo spu信息介绍
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsSpuInfoDescBo bo);

    /**
     * 校验并批量删除spu信息介绍信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
