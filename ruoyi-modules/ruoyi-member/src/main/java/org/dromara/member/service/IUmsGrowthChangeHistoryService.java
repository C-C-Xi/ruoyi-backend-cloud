package org.dromara.member.service;

import org.dromara.member.domain.UmsGrowthChangeHistory;
import org.dromara.member.domain.vo.UmsGrowthChangeHistoryVo;
import org.dromara.member.domain.bo.UmsGrowthChangeHistoryBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 成长值变化历史记录Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsGrowthChangeHistoryService {

    /**
     * 查询成长值变化历史记录
     *
     * @param id 主键
     * @return 成长值变化历史记录
     */
    UmsGrowthChangeHistoryVo queryById(Long id);

    /**
     * 分页查询成长值变化历史记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 成长值变化历史记录分页列表
     */
    TableDataInfo<UmsGrowthChangeHistoryVo> queryPageList(UmsGrowthChangeHistoryBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的成长值变化历史记录列表
     *
     * @param bo 查询条件
     * @return 成长值变化历史记录列表
     */
    List<UmsGrowthChangeHistoryVo> queryList(UmsGrowthChangeHistoryBo bo);

    /**
     * 新增成长值变化历史记录
     *
     * @param bo 成长值变化历史记录
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsGrowthChangeHistoryBo bo);

    /**
     * 修改成长值变化历史记录
     *
     * @param bo 成长值变化历史记录
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsGrowthChangeHistoryBo bo);

    /**
     * 校验并批量删除成长值变化历史记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
