package org.dromara.member.service;

import org.dromara.member.domain.UmsMember;
import org.dromara.member.domain.vo.UmsMemberVo;
import org.dromara.member.domain.bo.UmsMemberBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会员Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsMemberService {

    /**
     * 查询会员
     *
     * @param id 主键
     * @return 会员
     */
    UmsMemberVo queryById(Long id);

    /**
     * 分页查询会员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员分页列表
     */
    TableDataInfo<UmsMemberVo> queryPageList(UmsMemberBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会员列表
     *
     * @param bo 查询条件
     * @return 会员列表
     */
    List<UmsMemberVo> queryList(UmsMemberBo bo);

    /**
     * 新增会员
     *
     * @param bo 会员
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsMemberBo bo);

    /**
     * 修改会员
     *
     * @param bo 会员
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsMemberBo bo);

    /**
     * 校验并批量删除会员信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
