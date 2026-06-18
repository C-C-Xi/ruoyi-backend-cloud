package org.dromara.order.service.impl;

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
import org.dromara.order.domain.bo.OmsOrderSettingBo;
import org.dromara.order.domain.vo.OmsOrderSettingVo;
import org.dromara.order.domain.OmsOrderSetting;
import org.dromara.order.mapper.OmsOrderSettingMapper;
import org.dromara.order.service.IOmsOrderSettingService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 订单配置信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsOrderSettingServiceImpl implements IOmsOrderSettingService {

    private final OmsOrderSettingMapper baseMapper;

    /**
     * 查询订单配置信息
     *
     * @param id 主键
     * @return 订单配置信息
     */
    @Override
    public OmsOrderSettingVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询订单配置信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单配置信息分页列表
     */
    @Override
    public TableDataInfo<OmsOrderSettingVo> queryPageList(OmsOrderSettingBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsOrderSetting> lqw = buildQueryWrapper(bo);
        Page<OmsOrderSettingVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的订单配置信息列表
     *
     * @param bo 查询条件
     * @return 订单配置信息列表
     */
    @Override
    public List<OmsOrderSettingVo> queryList(OmsOrderSettingBo bo) {
        LambdaQueryWrapper<OmsOrderSetting> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsOrderSetting> buildQueryWrapper(OmsOrderSettingBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsOrderSetting> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsOrderSetting::getId);
        lqw.eq(bo.getFlashOrderOvertime() != null, OmsOrderSetting::getFlashOrderOvertime, bo.getFlashOrderOvertime());
        lqw.eq(bo.getNormalOrderOvertime() != null, OmsOrderSetting::getNormalOrderOvertime, bo.getNormalOrderOvertime());
        lqw.eq(bo.getConfirmOvertime() != null, OmsOrderSetting::getConfirmOvertime, bo.getConfirmOvertime());
        lqw.eq(bo.getFinishOvertime() != null, OmsOrderSetting::getFinishOvertime, bo.getFinishOvertime());
        lqw.eq(bo.getCommentOvertime() != null, OmsOrderSetting::getCommentOvertime, bo.getCommentOvertime());
        lqw.eq(bo.getMemberLevel() != null, OmsOrderSetting::getMemberLevel, bo.getMemberLevel());
        return lqw;
    }

    /**
     * 新增订单配置信息
     *
     * @param bo 订单配置信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsOrderSettingBo bo) {
        OmsOrderSetting add = MapstructUtils.convert(bo, OmsOrderSetting.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改订单配置信息
     *
     * @param bo 订单配置信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsOrderSettingBo bo) {
        OmsOrderSetting update = MapstructUtils.convert(bo, OmsOrderSetting.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsOrderSetting entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除订单配置信息信息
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
