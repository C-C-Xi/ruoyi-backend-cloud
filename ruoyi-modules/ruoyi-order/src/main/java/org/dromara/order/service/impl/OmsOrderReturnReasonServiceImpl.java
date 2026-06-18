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
import org.dromara.order.domain.bo.OmsOrderReturnReasonBo;
import org.dromara.order.domain.vo.OmsOrderReturnReasonVo;
import org.dromara.order.domain.OmsOrderReturnReason;
import org.dromara.order.mapper.OmsOrderReturnReasonMapper;
import org.dromara.order.service.IOmsOrderReturnReasonService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 退货原因Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsOrderReturnReasonServiceImpl implements IOmsOrderReturnReasonService {

    private final OmsOrderReturnReasonMapper baseMapper;

    /**
     * 查询退货原因
     *
     * @param id 主键
     * @return 退货原因
     */
    @Override
    public OmsOrderReturnReasonVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询退货原因列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 退货原因分页列表
     */
    @Override
    public TableDataInfo<OmsOrderReturnReasonVo> queryPageList(OmsOrderReturnReasonBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsOrderReturnReason> lqw = buildQueryWrapper(bo);
        Page<OmsOrderReturnReasonVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的退货原因列表
     *
     * @param bo 查询条件
     * @return 退货原因列表
     */
    @Override
    public List<OmsOrderReturnReasonVo> queryList(OmsOrderReturnReasonBo bo) {
        LambdaQueryWrapper<OmsOrderReturnReason> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsOrderReturnReason> buildQueryWrapper(OmsOrderReturnReasonBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsOrderReturnReason> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsOrderReturnReason::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), OmsOrderReturnReason::getName, bo.getName());
        lqw.eq(bo.getSort() != null, OmsOrderReturnReason::getSort, bo.getSort());
        lqw.eq(bo.getStatus() != null, OmsOrderReturnReason::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增退货原因
     *
     * @param bo 退货原因
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsOrderReturnReasonBo bo) {
        OmsOrderReturnReason add = MapstructUtils.convert(bo, OmsOrderReturnReason.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改退货原因
     *
     * @param bo 退货原因
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsOrderReturnReasonBo bo) {
        OmsOrderReturnReason update = MapstructUtils.convert(bo, OmsOrderReturnReason.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsOrderReturnReason entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除退货原因信息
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
