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
import org.dromara.product.domain.bo.PmsSpuCommentBo;
import org.dromara.product.domain.vo.PmsSpuCommentVo;
import org.dromara.product.domain.PmsSpuComment;
import org.dromara.product.mapper.PmsSpuCommentMapper;
import org.dromara.product.service.IPmsSpuCommentService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品评价Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsSpuCommentServiceImpl implements IPmsSpuCommentService {

    private final PmsSpuCommentMapper baseMapper;

    /**
     * 查询商品评价
     *
     * @param id 主键
     * @return 商品评价
     */
    @Override
    public PmsSpuCommentVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询商品评价列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品评价分页列表
     */
    @Override
    public TableDataInfo<PmsSpuCommentVo> queryPageList(PmsSpuCommentBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsSpuComment> lqw = buildQueryWrapper(bo);
        Page<PmsSpuCommentVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品评价列表
     *
     * @param bo 查询条件
     * @return 商品评价列表
     */
    @Override
    public List<PmsSpuCommentVo> queryList(PmsSpuCommentBo bo) {
        LambdaQueryWrapper<PmsSpuComment> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsSpuComment> buildQueryWrapper(PmsSpuCommentBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsSpuComment> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsSpuComment::getId);
        lqw.eq(bo.getSkuId() != null, PmsSpuComment::getSkuId, bo.getSkuId());
        lqw.eq(bo.getSpuId() != null, PmsSpuComment::getSpuId, bo.getSpuId());
        lqw.like(StringUtils.isNotBlank(bo.getSpuName()), PmsSpuComment::getSpuName, bo.getSpuName());
        lqw.like(StringUtils.isNotBlank(bo.getMemberNickName()), PmsSpuComment::getMemberNickName, bo.getMemberNickName());
        lqw.eq(bo.getStar() != null, PmsSpuComment::getStar, bo.getStar());
        lqw.eq(StringUtils.isNotBlank(bo.getMemberIp()), PmsSpuComment::getMemberIp, bo.getMemberIp());
        lqw.eq(bo.getShowStatus() != null, PmsSpuComment::getShowStatus, bo.getShowStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getSpuAttributes()), PmsSpuComment::getSpuAttributes, bo.getSpuAttributes());
        lqw.eq(bo.getLikesCount() != null, PmsSpuComment::getLikesCount, bo.getLikesCount());
        lqw.eq(bo.getReplyCount() != null, PmsSpuComment::getReplyCount, bo.getReplyCount());
        lqw.eq(StringUtils.isNotBlank(bo.getResources()), PmsSpuComment::getResources, bo.getResources());
        lqw.eq(StringUtils.isNotBlank(bo.getContent()), PmsSpuComment::getContent, bo.getContent());
        lqw.eq(StringUtils.isNotBlank(bo.getMemberIcon()), PmsSpuComment::getMemberIcon, bo.getMemberIcon());
        lqw.eq(bo.getCommentType() != null, PmsSpuComment::getCommentType, bo.getCommentType());
        return lqw;
    }

    /**
     * 新增商品评价
     *
     * @param bo 商品评价
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsSpuCommentBo bo) {
        PmsSpuComment add = MapstructUtils.convert(bo, PmsSpuComment.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改商品评价
     *
     * @param bo 商品评价
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsSpuCommentBo bo) {
        PmsSpuComment update = MapstructUtils.convert(bo, PmsSpuComment.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsSpuComment entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品评价信息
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
