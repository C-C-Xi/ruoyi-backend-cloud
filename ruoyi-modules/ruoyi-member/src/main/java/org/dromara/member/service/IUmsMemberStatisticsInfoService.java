package org.dromara.member.service;

import org.dromara.member.domain.UmsMemberStatisticsInfo;
import org.dromara.member.domain.vo.UmsMemberStatisticsInfoVo;
import org.dromara.member.domain.bo.UmsMemberStatisticsInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会员统计信息Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsMemberStatisticsInfoService {

    /**
     * 查询会员统计信息
     *
     * @param id 主键
     * @return 会员统计信息
     */
    UmsMemberStatisticsInfoVo queryById(Long id);

    /**
     * 分页查询会员统计信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员统计信息分页列表
     */
    TableDataInfo<UmsMemberStatisticsInfoVo> queryPageList(UmsMemberStatisticsInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会员统计信息列表
     *
     * @param bo 查询条件
     * @return 会员统计信息列表
     */
    List<UmsMemberStatisticsInfoVo> queryList(UmsMemberStatisticsInfoBo bo);

    /**
     * 新增会员统计信息
     *
     * @param bo 会员统计信息
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsMemberStatisticsInfoBo bo);

    /**
     * 修改会员统计信息
     *
     * @param bo 会员统计信息
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsMemberStatisticsInfoBo bo);

    /**
     * 校验并批量删除会员统计信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
