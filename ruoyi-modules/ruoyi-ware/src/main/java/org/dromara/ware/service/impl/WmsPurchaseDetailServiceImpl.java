package org.dromara.ware.service.impl;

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
import org.dromara.ware.domain.bo.WmsPurchaseDetailBo;
import org.dromara.ware.domain.vo.WmsPurchaseDetailVo;
import org.dromara.ware.domain.WmsPurchaseDetail;
import org.dromara.ware.mapper.WmsPurchaseDetailMapper;
import org.dromara.ware.service.IWmsPurchaseDetailService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class WmsPurchaseDetailServiceImpl implements IWmsPurchaseDetailService {

    private final WmsPurchaseDetailMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 主键
     * @return 【请填写功能名称】
     */
    @Override
    public WmsPurchaseDetailVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    @Override
    public TableDataInfo<WmsPurchaseDetailVo> queryPageList(WmsPurchaseDetailBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WmsPurchaseDetail> lqw = buildQueryWrapper(bo);
        Page<WmsPurchaseDetailVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    @Override
    public List<WmsPurchaseDetailVo> queryList(WmsPurchaseDetailBo bo) {
        LambdaQueryWrapper<WmsPurchaseDetail> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<WmsPurchaseDetail> buildQueryWrapper(WmsPurchaseDetailBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WmsPurchaseDetail> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(WmsPurchaseDetail::getId);
        lqw.eq(bo.getPurchaseId() != null, WmsPurchaseDetail::getPurchaseId, bo.getPurchaseId());
        lqw.eq(bo.getSkuId() != null, WmsPurchaseDetail::getSkuId, bo.getSkuId());
        lqw.eq(bo.getSkuNum() != null, WmsPurchaseDetail::getSkuNum, bo.getSkuNum());
        lqw.eq(bo.getSkuPrice() != null, WmsPurchaseDetail::getSkuPrice, bo.getSkuPrice());
        lqw.eq(bo.getWareId() != null, WmsPurchaseDetail::getWareId, bo.getWareId());
        lqw.eq(bo.getStatus() != null, WmsPurchaseDetail::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(WmsPurchaseDetailBo bo) {
        WmsPurchaseDetail add = MapstructUtils.convert(bo, WmsPurchaseDetail.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(WmsPurchaseDetailBo bo) {
        WmsPurchaseDetail update = MapstructUtils.convert(bo, WmsPurchaseDetail.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(WmsPurchaseDetail entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除【请填写功能名称】信息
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
