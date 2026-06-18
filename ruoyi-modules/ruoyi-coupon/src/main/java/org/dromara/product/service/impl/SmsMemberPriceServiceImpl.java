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
import org.dromara.product.domain.bo.SmsMemberPriceBo;
import org.dromara.product.domain.vo.SmsMemberPriceVo;
import org.dromara.product.domain.SmsMemberPrice;
import org.dromara.product.mapper.SmsMemberPriceMapper;
import org.dromara.product.service.ISmsMemberPriceService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品会员价格Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsMemberPriceServiceImpl implements ISmsMemberPriceService {

    private final SmsMemberPriceMapper baseMapper;

    /**
     * 查询商品会员价格
     *
     * @param id 主键
     * @return 商品会员价格
     */
    @Override
    public SmsMemberPriceVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询商品会员价格列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品会员价格分页列表
     */
    @Override
    public TableDataInfo<SmsMemberPriceVo> queryPageList(SmsMemberPriceBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsMemberPrice> lqw = buildQueryWrapper(bo);
        Page<SmsMemberPriceVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品会员价格列表
     *
     * @param bo 查询条件
     * @return 商品会员价格列表
     */
    @Override
    public List<SmsMemberPriceVo> queryList(SmsMemberPriceBo bo) {
        LambdaQueryWrapper<SmsMemberPrice> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsMemberPrice> buildQueryWrapper(SmsMemberPriceBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsMemberPrice> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsMemberPrice::getId);
        lqw.eq(bo.getSkuId() != null, SmsMemberPrice::getSkuId, bo.getSkuId());
        lqw.eq(bo.getMemberLevelId() != null, SmsMemberPrice::getMemberLevelId, bo.getMemberLevelId());
        lqw.like(StringUtils.isNotBlank(bo.getMemberLevelName()), SmsMemberPrice::getMemberLevelName, bo.getMemberLevelName());
        lqw.eq(bo.getMemberPrice() != null, SmsMemberPrice::getMemberPrice, bo.getMemberPrice());
        lqw.eq(bo.getAddOther() != null, SmsMemberPrice::getAddOther, bo.getAddOther());
        return lqw;
    }

    /**
     * 新增商品会员价格
     *
     * @param bo 商品会员价格
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsMemberPriceBo bo) {
        SmsMemberPrice add = MapstructUtils.convert(bo, SmsMemberPrice.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改商品会员价格
     *
     * @param bo 商品会员价格
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsMemberPriceBo bo) {
        SmsMemberPrice update = MapstructUtils.convert(bo, SmsMemberPrice.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsMemberPrice entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品会员价格信息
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
