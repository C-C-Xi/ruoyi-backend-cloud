package org.dromara.product.service;

import org.dromara.product.domain.PmsCommentReplay;
import org.dromara.product.domain.vo.PmsCommentReplayVo;
import org.dromara.product.domain.bo.PmsCommentReplayBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品评价回复关系Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsCommentReplayService {

    /**
     * 查询商品评价回复关系
     *
     * @param id 主键
     * @return 商品评价回复关系
     */
    PmsCommentReplayVo queryById(Long id);

    /**
     * 分页查询商品评价回复关系列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品评价回复关系分页列表
     */
    TableDataInfo<PmsCommentReplayVo> queryPageList(PmsCommentReplayBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品评价回复关系列表
     *
     * @param bo 查询条件
     * @return 商品评价回复关系列表
     */
    List<PmsCommentReplayVo> queryList(PmsCommentReplayBo bo);

    /**
     * 新增商品评价回复关系
     *
     * @param bo 商品评价回复关系
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsCommentReplayBo bo);

    /**
     * 修改商品评价回复关系
     *
     * @param bo 商品评价回复关系
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsCommentReplayBo bo);

    /**
     * 校验并批量删除商品评价回复关系信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
