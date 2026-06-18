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
import org.dromara.product.domain.bo.SmsSeckillSkuNoticeBo;
import org.dromara.product.domain.vo.SmsSeckillSkuNoticeVo;
import org.dromara.product.domain.SmsSeckillSkuNotice;
import org.dromara.product.mapper.SmsSeckillSkuNoticeMapper;
import org.dromara.product.service.ISmsSeckillSkuNoticeService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 秒杀商品通知订阅Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsSeckillSkuNoticeServiceImpl implements ISmsSeckillSkuNoticeService {

    private final SmsSeckillSkuNoticeMapper baseMapper;

    /**
     * 查询秒杀商品通知订阅
     *
     * @param id 主键
     * @return 秒杀商品通知订阅
     */
    @Override
    public SmsSeckillSkuNoticeVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询秒杀商品通知订阅列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 秒杀商品通知订阅分页列表
     */
    @Override
    public TableDataInfo<SmsSeckillSkuNoticeVo> queryPageList(SmsSeckillSkuNoticeBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsSeckillSkuNotice> lqw = buildQueryWrapper(bo);
        Page<SmsSeckillSkuNoticeVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的秒杀商品通知订阅列表
     *
     * @param bo 查询条件
     * @return 秒杀商品通知订阅列表
     */
    @Override
    public List<SmsSeckillSkuNoticeVo> queryList(SmsSeckillSkuNoticeBo bo) {
        LambdaQueryWrapper<SmsSeckillSkuNotice> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsSeckillSkuNotice> buildQueryWrapper(SmsSeckillSkuNoticeBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsSeckillSkuNotice> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsSeckillSkuNotice::getId);
        lqw.eq(bo.getMemberId() != null, SmsSeckillSkuNotice::getMemberId, bo.getMemberId());
        lqw.eq(bo.getSkuId() != null, SmsSeckillSkuNotice::getSkuId, bo.getSkuId());
        lqw.eq(bo.getSessionId() != null, SmsSeckillSkuNotice::getSessionId, bo.getSessionId());
        lqw.eq(bo.getSubcribeTime() != null, SmsSeckillSkuNotice::getSubcribeTime, bo.getSubcribeTime());
        lqw.eq(bo.getSendTime() != null, SmsSeckillSkuNotice::getSendTime, bo.getSendTime());
        lqw.eq(bo.getNoticeType() != null, SmsSeckillSkuNotice::getNoticeType, bo.getNoticeType());
        return lqw;
    }

    /**
     * 新增秒杀商品通知订阅
     *
     * @param bo 秒杀商品通知订阅
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsSeckillSkuNoticeBo bo) {
        SmsSeckillSkuNotice add = MapstructUtils.convert(bo, SmsSeckillSkuNotice.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改秒杀商品通知订阅
     *
     * @param bo 秒杀商品通知订阅
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsSeckillSkuNoticeBo bo) {
        SmsSeckillSkuNotice update = MapstructUtils.convert(bo, SmsSeckillSkuNotice.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsSeckillSkuNotice entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除秒杀商品通知订阅信息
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
