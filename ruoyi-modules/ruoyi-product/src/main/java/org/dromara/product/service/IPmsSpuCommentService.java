package org.dromara.product.service;

import org.dromara.product.domain.PmsSpuComment;
import org.dromara.product.domain.vo.PmsSpuCommentVo;
import org.dromara.product.domain.bo.PmsSpuCommentBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品评价Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsSpuCommentService {

    /**
     * 查询商品评价
     *
     * @param id 主键
     * @return 商品评价
     */
    PmsSpuCommentVo queryById(Long id);

    /**
     * 分页查询商品评价列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品评价分页列表
     */
    TableDataInfo<PmsSpuCommentVo> queryPageList(PmsSpuCommentBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品评价列表
     *
     * @param bo 查询条件
     * @return 商品评价列表
     */
    List<PmsSpuCommentVo> queryList(PmsSpuCommentBo bo);

    /**
     * 新增商品评价
     *
     * @param bo 商品评价
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsSpuCommentBo bo);

    /**
     * 修改商品评价
     *
     * @param bo 商品评价
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsSpuCommentBo bo);

    /**
     * 校验并批量删除商品评价信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
