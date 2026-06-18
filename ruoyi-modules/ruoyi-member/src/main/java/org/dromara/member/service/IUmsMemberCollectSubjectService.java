package org.dromara.member.service;

import org.dromara.member.domain.UmsMemberCollectSubject;
import org.dromara.member.domain.vo.UmsMemberCollectSubjectVo;
import org.dromara.member.domain.bo.UmsMemberCollectSubjectBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会员收藏的专题活动Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsMemberCollectSubjectService {

    /**
     * 查询会员收藏的专题活动
     *
     * @param id 主键
     * @return 会员收藏的专题活动
     */
    UmsMemberCollectSubjectVo queryById(Long id);

    /**
     * 分页查询会员收藏的专题活动列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员收藏的专题活动分页列表
     */
    TableDataInfo<UmsMemberCollectSubjectVo> queryPageList(UmsMemberCollectSubjectBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会员收藏的专题活动列表
     *
     * @param bo 查询条件
     * @return 会员收藏的专题活动列表
     */
    List<UmsMemberCollectSubjectVo> queryList(UmsMemberCollectSubjectBo bo);

    /**
     * 新增会员收藏的专题活动
     *
     * @param bo 会员收藏的专题活动
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsMemberCollectSubjectBo bo);

    /**
     * 修改会员收藏的专题活动
     *
     * @param bo 会员收藏的专题活动
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsMemberCollectSubjectBo bo);

    /**
     * 校验并批量删除会员收藏的专题活动信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
