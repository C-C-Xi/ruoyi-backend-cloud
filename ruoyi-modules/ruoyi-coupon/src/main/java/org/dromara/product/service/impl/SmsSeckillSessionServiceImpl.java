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
import org.dromara.product.domain.bo.SmsSeckillSessionBo;
import org.dromara.product.domain.vo.SmsSeckillSessionVo;
import org.dromara.product.domain.SmsSeckillSession;
import org.dromara.product.mapper.SmsSeckillSessionMapper;
import org.dromara.product.service.ISmsSeckillSessionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 秒杀活动场次Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsSeckillSessionServiceImpl implements ISmsSeckillSessionService {

    private final SmsSeckillSessionMapper baseMapper;

    /**
     * 查询秒杀活动场次
     *
     * @param id 主键
     * @return 秒杀活动场次
     */
    @Override
    public SmsSeckillSessionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询秒杀活动场次列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 秒杀活动场次分页列表
     */
    @Override
    public TableDataInfo<SmsSeckillSessionVo> queryPageList(SmsSeckillSessionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsSeckillSession> lqw = buildQueryWrapper(bo);
        Page<SmsSeckillSessionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的秒杀活动场次列表
     *
     * @param bo 查询条件
     * @return 秒杀活动场次列表
     */
    @Override
    public List<SmsSeckillSessionVo> queryList(SmsSeckillSessionBo bo) {
        LambdaQueryWrapper<SmsSeckillSession> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsSeckillSession> buildQueryWrapper(SmsSeckillSessionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsSeckillSession> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsSeckillSession::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), SmsSeckillSession::getName, bo.getName());
        lqw.eq(bo.getStartTime() != null, SmsSeckillSession::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, SmsSeckillSession::getEndTime, bo.getEndTime());
        lqw.eq(bo.getStatus() != null, SmsSeckillSession::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增秒杀活动场次
     *
     * @param bo 秒杀活动场次
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsSeckillSessionBo bo) {
        SmsSeckillSession add = MapstructUtils.convert(bo, SmsSeckillSession.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改秒杀活动场次
     *
     * @param bo 秒杀活动场次
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsSeckillSessionBo bo) {
        SmsSeckillSession update = MapstructUtils.convert(bo, SmsSeckillSession.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsSeckillSession entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除秒杀活动场次信息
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
