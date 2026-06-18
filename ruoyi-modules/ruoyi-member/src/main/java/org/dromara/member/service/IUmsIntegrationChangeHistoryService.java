package org.dromara.member.service;

import org.dromara.member.domain.UmsIntegrationChangeHistory;
import org.dromara.member.domain.vo.UmsIntegrationChangeHistoryVo;
import org.dromara.member.domain.bo.UmsIntegrationChangeHistoryBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 积分变化历史记录Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsIntegrationChangeHistoryService {

    /**
     * 查询积分变化历史记录
     *
     * @param id 主键
     * @return 积分变化历史记录
     */
    UmsIntegrationChangeHistoryVo queryById(Long id);

    /**
     * 分页查询积分变化历史记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 积分变化历史记录分页列表
     */
    TableDataInfo<UmsIntegrationChangeHistoryVo> queryPageList(UmsIntegrationChangeHistoryBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的积分变化历史记录列表
     *
     * @param bo 查询条件
     * @return 积分变化历史记录列表
     */
    List<UmsIntegrationChangeHistoryVo> queryList(UmsIntegrationChangeHistoryBo bo);

    /**
     * 新增积分变化历史记录
     *
     * @param bo 积分变化历史记录
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsIntegrationChangeHistoryBo bo);

    /**
     * 修改积分变化历史记录
     *
     * @param bo 积分变化历史记录
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsIntegrationChangeHistoryBo bo);

    /**
     * 校验并批量删除积分变化历史记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
