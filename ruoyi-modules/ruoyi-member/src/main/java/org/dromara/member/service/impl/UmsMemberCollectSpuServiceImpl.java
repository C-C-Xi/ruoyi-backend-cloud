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
import org.dromara.member.domain.bo.UmsMemberCollectSpuBo;
import org.dromara.member.domain.vo.UmsMemberCollectSpuVo;
import org.dromara.member.domain.UmsMemberCollectSpu;
import org.dromara.member.mapper.UmsMemberCollectSpuMapper;
import org.dromara.member.service.IUmsMemberCollectSpuService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会员收藏的商品Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsMemberCollectSpuServiceImpl implements IUmsMemberCollectSpuService {

    private final UmsMemberCollectSpuMapper baseMapper;

    /**
     * 查询会员收藏的商品
     *
     * @param id 主键
     * @return 会员收藏的商品
     */
    @Override
    public UmsMemberCollectSpuVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会员收藏的商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员收藏的商品分页列表
     */
    @Override
    public TableDataInfo<UmsMemberCollectSpuVo> queryPageList(UmsMemberCollectSpuBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsMemberCollectSpu> lqw = buildQueryWrapper(bo);
        Page<UmsMemberCollectSpuVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会员收藏的商品列表
     *
     * @param bo 查询条件
     * @return 会员收藏的商品列表
     */
    @Override
    public List<UmsMemberCollectSpuVo> queryList(UmsMemberCollectSpuBo bo) {
        LambdaQueryWrapper<UmsMemberCollectSpu> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsMemberCollectSpu> buildQueryWrapper(UmsMemberCollectSpuBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsMemberCollectSpu> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsMemberCollectSpu::getId);
        lqw.eq(bo.getMemberId() != null, UmsMemberCollectSpu::getMemberId, bo.getMemberId());
        lqw.eq(bo.getSpuId() != null, UmsMemberCollectSpu::getSpuId, bo.getSpuId());
        lqw.like(StringUtils.isNotBlank(bo.getSpuName()), UmsMemberCollectSpu::getSpuName, bo.getSpuName());
        lqw.eq(StringUtils.isNotBlank(bo.getSpuImg()), UmsMemberCollectSpu::getSpuImg, bo.getSpuImg());
        return lqw;
    }

    /**
     * 新增会员收藏的商品
     *
     * @param bo 会员收藏的商品
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsMemberCollectSpuBo bo) {
        UmsMemberCollectSpu add = MapstructUtils.convert(bo, UmsMemberCollectSpu.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会员收藏的商品
     *
     * @param bo 会员收藏的商品
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsMemberCollectSpuBo bo) {
        UmsMemberCollectSpu update = MapstructUtils.convert(bo, UmsMemberCollectSpu.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsMemberCollectSpu entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会员收藏的商品信息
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
