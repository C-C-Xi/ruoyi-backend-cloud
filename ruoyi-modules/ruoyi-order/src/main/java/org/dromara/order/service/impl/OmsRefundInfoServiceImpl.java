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
import org.dromara.order.domain.bo.OmsRefundInfoBo;
import org.dromara.order.domain.vo.OmsRefundInfoVo;
import org.dromara.order.domain.OmsRefundInfo;
import org.dromara.order.mapper.OmsRefundInfoMapper;
import org.dromara.order.service.IOmsRefundInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 退款信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsRefundInfoServiceImpl implements IOmsRefundInfoService {

    private final OmsRefundInfoMapper baseMapper;

    /**
     * 查询退款信息
     *
     * @param id 主键
     * @return 退款信息
     */
    @Override
    public OmsRefundInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询退款信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 退款信息分页列表
     */
    @Override
    public TableDataInfo<OmsRefundInfoVo> queryPageList(OmsRefundInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsRefundInfo> lqw = buildQueryWrapper(bo);
        Page<OmsRefundInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的退款信息列表
     *
     * @param bo 查询条件
     * @return 退款信息列表
     */
    @Override
    public List<OmsRefundInfoVo> queryList(OmsRefundInfoBo bo) {
        LambdaQueryWrapper<OmsRefundInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsRefundInfo> buildQueryWrapper(OmsRefundInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsRefundInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsRefundInfo::getId);
        lqw.eq(bo.getOrderReturnId() != null, OmsRefundInfo::getOrderReturnId, bo.getOrderReturnId());
        lqw.eq(bo.getRefund() != null, OmsRefundInfo::getRefund, bo.getRefund());
        lqw.eq(StringUtils.isNotBlank(bo.getRefundSn()), OmsRefundInfo::getRefundSn, bo.getRefundSn());
        lqw.eq(bo.getRefundStatus() != null, OmsRefundInfo::getRefundStatus, bo.getRefundStatus());
        lqw.eq(bo.getRefundChannel() != null, OmsRefundInfo::getRefundChannel, bo.getRefundChannel());
        lqw.eq(StringUtils.isNotBlank(bo.getRefundContent()), OmsRefundInfo::getRefundContent, bo.getRefundContent());
        return lqw;
    }

    /**
     * 新增退款信息
     *
     * @param bo 退款信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsRefundInfoBo bo) {
        OmsRefundInfo add = MapstructUtils.convert(bo, OmsRefundInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改退款信息
     *
     * @param bo 退款信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsRefundInfoBo bo) {
        OmsRefundInfo update = MapstructUtils.convert(bo, OmsRefundInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsRefundInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除退款信息信息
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
