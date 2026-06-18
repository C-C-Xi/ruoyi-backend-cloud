package org.dromara.member.service;

import org.dromara.member.domain.UmsMemberLoginLog;
import org.dromara.member.domain.vo.UmsMemberLoginLogVo;
import org.dromara.member.domain.bo.UmsMemberLoginLogBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会员登录记录Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsMemberLoginLogService {

    /**
     * 查询会员登录记录
     *
     * @param id 主键
     * @return 会员登录记录
     */
    UmsMemberLoginLogVo queryById(Long id);

    /**
     * 分页查询会员登录记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员登录记录分页列表
     */
    TableDataInfo<UmsMemberLoginLogVo> queryPageList(UmsMemberLoginLogBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会员登录记录列表
     *
     * @param bo 查询条件
     * @return 会员登录记录列表
     */
    List<UmsMemberLoginLogVo> queryList(UmsMemberLoginLogBo bo);

    /**
     * 新增会员登录记录
     *
     * @param bo 会员登录记录
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsMemberLoginLogBo bo);

    /**
     * 修改会员登录记录
     *
     * @param bo 会员登录记录
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsMemberLoginLogBo bo);

    /**
     * 校验并批量删除会员登录记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
