package org.dromara.product.service;

import org.dromara.product.domain.PmsCategory;
import org.dromara.product.domain.vo.PmsCategoryVo;
import org.dromara.product.domain.bo.PmsCategoryBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品三级分类Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsCategoryService {

    /**
     * 查询商品三级分类
     *
     * @param catId 主键
     * @return 商品三级分类
     */
    PmsCategoryVo queryById(Long catId);

    /**
     * 分页查询商品三级分类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品三级分类分页列表
     */
    TableDataInfo<PmsCategoryVo> queryPageList(PmsCategoryBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品三级分类列表
     *
     * @param bo 查询条件
     * @return 商品三级分类列表
     */
    List<PmsCategoryVo> queryList(PmsCategoryBo bo);

    /**
     * 新增商品三级分类
     *
     * @param bo 商品三级分类
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsCategoryBo bo);

    /**
     * 修改商品三级分类
     *
     * @param bo 商品三级分类
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsCategoryBo bo);

    /**
     * 校验并批量删除商品三级分类信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
