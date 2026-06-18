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
import org.dromara.member.domain.bo.UmsMemberReceiveAddressBo;
import org.dromara.member.domain.vo.UmsMemberReceiveAddressVo;
import org.dromara.member.domain.UmsMemberReceiveAddress;
import org.dromara.member.mapper.UmsMemberReceiveAddressMapper;
import org.dromara.member.service.IUmsMemberReceiveAddressService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会员收货地址Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsMemberReceiveAddressServiceImpl implements IUmsMemberReceiveAddressService {

    private final UmsMemberReceiveAddressMapper baseMapper;

    /**
     * 查询会员收货地址
     *
     * @param id 主键
     * @return 会员收货地址
     */
    @Override
    public UmsMemberReceiveAddressVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会员收货地址列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员收货地址分页列表
     */
    @Override
    public TableDataInfo<UmsMemberReceiveAddressVo> queryPageList(UmsMemberReceiveAddressBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsMemberReceiveAddress> lqw = buildQueryWrapper(bo);
        Page<UmsMemberReceiveAddressVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会员收货地址列表
     *
     * @param bo 查询条件
     * @return 会员收货地址列表
     */
    @Override
    public List<UmsMemberReceiveAddressVo> queryList(UmsMemberReceiveAddressBo bo) {
        LambdaQueryWrapper<UmsMemberReceiveAddress> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsMemberReceiveAddress> buildQueryWrapper(UmsMemberReceiveAddressBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsMemberReceiveAddress> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsMemberReceiveAddress::getId);
        lqw.eq(bo.getMemberId() != null, UmsMemberReceiveAddress::getMemberId, bo.getMemberId());
        lqw.like(StringUtils.isNotBlank(bo.getName()), UmsMemberReceiveAddress::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), UmsMemberReceiveAddress::getPhone, bo.getPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getPostCode()), UmsMemberReceiveAddress::getPostCode, bo.getPostCode());
        lqw.eq(StringUtils.isNotBlank(bo.getProvince()), UmsMemberReceiveAddress::getProvince, bo.getProvince());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), UmsMemberReceiveAddress::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getRegion()), UmsMemberReceiveAddress::getRegion, bo.getRegion());
        lqw.eq(StringUtils.isNotBlank(bo.getDetailAddress()), UmsMemberReceiveAddress::getDetailAddress, bo.getDetailAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getAreacode()), UmsMemberReceiveAddress::getAreacode, bo.getAreacode());
        lqw.eq(bo.getDefaultStatus() != null, UmsMemberReceiveAddress::getDefaultStatus, bo.getDefaultStatus());
        return lqw;
    }

    /**
     * 新增会员收货地址
     *
     * @param bo 会员收货地址
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsMemberReceiveAddressBo bo) {
        UmsMemberReceiveAddress add = MapstructUtils.convert(bo, UmsMemberReceiveAddress.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会员收货地址
     *
     * @param bo 会员收货地址
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsMemberReceiveAddressBo bo) {
        UmsMemberReceiveAddress update = MapstructUtils.convert(bo, UmsMemberReceiveAddress.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsMemberReceiveAddress entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会员收货地址信息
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
