package org.dromara.product.service.impl;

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
import org.dromara.product.domain.bo.SmsSkuLadderBo;
import org.dromara.product.domain.vo.SmsSkuLadderVo;
import org.dromara.product.domain.SmsSkuLadder;
import org.dromara.product.mapper.SmsSkuLadderMapper;
import org.dromara.product.service.ISmsSkuLadderService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品阶梯价格Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsSkuLadderServiceImpl implements ISmsSkuLadderService {

    private final SmsSkuLadderMapper baseMapper;

    /**
     * 查询商品阶梯价格
     *
     * @param id 主键
     * @return 商品阶梯价格
     */
    @Override
    public SmsSkuLadderVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询商品阶梯价格列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品阶梯价格分页列表
     */
    @Override
    public TableDataInfo<SmsSkuLadderVo> queryPageList(SmsSkuLadderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsSkuLadder> lqw = buildQueryWrapper(bo);
        Page<SmsSkuLadderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品阶梯价格列表
     *
     * @param bo 查询条件
     * @return 商品阶梯价格列表
     */
    @Override
    public List<SmsSkuLadderVo> queryList(SmsSkuLadderBo bo) {
        LambdaQueryWrapper<SmsSkuLadder> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsSkuLadder> buildQueryWrapper(SmsSkuLadderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsSkuLadder> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsSkuLadder::getId);
        lqw.eq(bo.getSkuId() != null, SmsSkuLadder::getSkuId, bo.getSkuId());
        lqw.eq(bo.getFullCount() != null, SmsSkuLadder::getFullCount, bo.getFullCount());
        lqw.eq(bo.getDiscount() != null, SmsSkuLadder::getDiscount, bo.getDiscount());
        lqw.eq(bo.getPrice() != null, SmsSkuLadder::getPrice, bo.getPrice());
        lqw.eq(bo.getAddOther() != null, SmsSkuLadder::getAddOther, bo.getAddOther());
        return lqw;
    }

    /**
     * 新增商品阶梯价格
     *
     * @param bo 商品阶梯价格
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsSkuLadderBo bo) {
        SmsSkuLadder add = MapstructUtils.convert(bo, SmsSkuLadder.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改商品阶梯价格
     *
     * @param bo 商品阶梯价格
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsSkuLadderBo bo) {
        SmsSkuLadder update = MapstructUtils.convert(bo, SmsSkuLadder.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsSkuLadder entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品阶梯价格信息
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
