package org.dromara.member.service;

import org.dromara.member.domain.UmsMemberCollectSpu;
import org.dromara.member.domain.vo.UmsMemberCollectSpuVo;
import org.dromara.member.domain.bo.UmsMemberCollectSpuBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会员收藏的商品Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsMemberCollectSpuService {

    /**
     * 查询会员收藏的商品
     *
     * @param id 主键
     * @return 会员收藏的商品
     */
    UmsMemberCollectSpuVo queryById(Long id);

    /**
     * 分页查询会员收藏的商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员收藏的商品分页列表
     */
    TableDataInfo<UmsMemberCollectSpuVo> queryPageList(UmsMemberCollectSpuBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会员收藏的商品列表
     *
     * @param bo 查询条件
     * @return 会员收藏的商品列表
     */
    List<UmsMemberCollectSpuVo> queryList(UmsMemberCollectSpuBo bo);

    /**
     * 新增会员收藏的商品
     *
     * @param bo 会员收藏的商品
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsMemberCollectSpuBo bo);

    /**
     * 修改会员收藏的商品
     *
     * @param bo 会员收藏的商品
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsMemberCollectSpuBo bo);

    /**
     * 校验并批量删除会员收藏的商品信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
