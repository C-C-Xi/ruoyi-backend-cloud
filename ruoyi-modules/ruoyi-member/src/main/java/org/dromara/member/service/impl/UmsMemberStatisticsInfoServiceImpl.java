package org.dromara.member.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.member.domain.bo.UmsMemberStatisticsInfoBo;
import org.dromara.member.domain.vo.UmsMemberStatisticsInfoVo;
import org.dromara.member.domain.UmsMemberStatisticsInfo;
import org.dromara.member.mapper.UmsMemberStatisticsInfoMapper;
import org.dromara.member.service.IUmsMemberStatisticsInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会员统计信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsMemberStatisticsInfoServiceImpl implements IUmsMemberStatisticsInfoService {

    private final UmsMemberStatisticsInfoMapper baseMapper;

    /**
     * 查询会员统计信息
     *
     * @param id 主键
     * @return 会员统计信息
     */
    @Override
    public UmsMemberStatisticsInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会员统计信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员统计信息分页列表
     */
    @Override
    public TableDataInfo<UmsMemberStatisticsInfoVo> queryPageList(UmsMemberStatisticsInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsMemberStatisticsInfo> lqw = buildQueryWrapper(bo);
        Page<UmsMemberStatisticsInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会员统计信息列表
     *
     * @param bo 查询条件
     * @return 会员统计信息列表
     */
    @Override
    public List<UmsMemberStatisticsInfoVo> queryList(UmsMemberStatisticsInfoBo bo) {
        LambdaQueryWrapper<UmsMemberStatisticsInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsMemberStatisticsInfo> buildQueryWrapper(UmsMemberStatisticsInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsMemberStatisticsInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsMemberStatisticsInfo::getId);
        lqw.eq(bo.getMemberId() != null, UmsMemberStatisticsInfo::getMemberId, bo.getMemberId());
        lqw.eq(bo.getConsumeAmount() != null, UmsMemberStatisticsInfo::getConsumeAmount, bo.getConsumeAmount());
        lqw.eq(bo.getCouponAmount() != null, UmsMemberStatisticsInfo::getCouponAmount, bo.getCouponAmount());
        lqw.eq(bo.getOrderCount() != null, UmsMemberStatisticsInfo::getOrderCount, bo.getOrderCount());
        lqw.eq(bo.getCouponCount() != null, UmsMemberStatisticsInfo::getCouponCount, bo.getCouponCount());
        lqw.eq(bo.getCommentCount() != null, UmsMemberStatisticsInfo::getCommentCount, bo.getCommentCount());
        lqw.eq(bo.getReturnOrderCount() != null, UmsMemberStatisticsInfo::getReturnOrderCount, bo.getReturnOrderCount());
        lqw.eq(bo.getLoginCount() != null, UmsMemberStatisticsInfo::getLoginCount, bo.getLoginCount());
        lqw.eq(bo.getAttendCount() != null, UmsMemberStatisticsInfo::getAttendCount, bo.getAttendCount());
        lqw.eq(bo.getFansCount() != null, UmsMemberStatisticsInfo::getFansCount, bo.getFansCount());
        lqw.eq(bo.getCollectProductCount() != null, UmsMemberStatisticsInfo::getCollectProductCount, bo.getCollectProductCount());
        lqw.eq(bo.getCollectSubjectCount() != null, UmsMemberStatisticsInfo::getCollectSubjectCount, bo.getCollectSubjectCount());
        lqw.eq(bo.getCollectCommentCount() != null, UmsMemberStatisticsInfo::getCollectCommentCount, bo.getCollectCommentCount());
        lqw.eq(bo.getInviteFriendCount() != null, UmsMemberStatisticsInfo::getInviteFriendCount, bo.getInviteFriendCount());
        return lqw;
    }

    /**
     * 新增会员统计信息
     *
     * @param bo 会员统计信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsMemberStatisticsInfoBo bo) {
        UmsMemberStatisticsInfo add = MapstructUtils.convert(bo, UmsMemberStatisticsInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会员统计信息
     *
     * @param bo 会员统计信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsMemberStatisticsInfoBo bo) {
        UmsMemberStatisticsInfo update = MapstructUtils.convert(bo, UmsMemberStatisticsInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsMemberStatisticsInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会员统计信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
