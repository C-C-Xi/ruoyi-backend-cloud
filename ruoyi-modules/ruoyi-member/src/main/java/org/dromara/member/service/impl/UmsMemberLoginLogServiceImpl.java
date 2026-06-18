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
import org.dromara.member.domain.bo.UmsMemberLoginLogBo;
import org.dromara.member.domain.vo.UmsMemberLoginLogVo;
import org.dromara.member.domain.UmsMemberLoginLog;
import org.dromara.member.mapper.UmsMemberLoginLogMapper;
import org.dromara.member.service.IUmsMemberLoginLogService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会员登录记录Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsMemberLoginLogServiceImpl implements IUmsMemberLoginLogService {

    private final UmsMemberLoginLogMapper baseMapper;

    /**
     * 查询会员登录记录
     *
     * @param id 主键
     * @return 会员登录记录
     */
    @Override
    public UmsMemberLoginLogVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会员登录记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员登录记录分页列表
     */
    @Override
    public TableDataInfo<UmsMemberLoginLogVo> queryPageList(UmsMemberLoginLogBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsMemberLoginLog> lqw = buildQueryWrapper(bo);
        Page<UmsMemberLoginLogVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会员登录记录列表
     *
     * @param bo 查询条件
     * @return 会员登录记录列表
     */
    @Override
    public List<UmsMemberLoginLogVo> queryList(UmsMemberLoginLogBo bo) {
        LambdaQueryWrapper<UmsMemberLoginLog> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsMemberLoginLog> buildQueryWrapper(UmsMemberLoginLogBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsMemberLoginLog> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsMemberLoginLog::getId);
        lqw.eq(bo.getMemberId() != null, UmsMemberLoginLog::getMemberId, bo.getMemberId());
        lqw.eq(StringUtils.isNotBlank(bo.getIp()), UmsMemberLoginLog::getIp, bo.getIp());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), UmsMemberLoginLog::getCity, bo.getCity());
        lqw.eq(bo.getLoginType() != null, UmsMemberLoginLog::getLoginType, bo.getLoginType());
        return lqw;
    }

    /**
     * 新增会员登录记录
     *
     * @param bo 会员登录记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsMemberLoginLogBo bo) {
        UmsMemberLoginLog add = MapstructUtils.convert(bo, UmsMemberLoginLog.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会员登录记录
     *
     * @param bo 会员登录记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsMemberLoginLogBo bo) {
        UmsMemberLoginLog update = MapstructUtils.convert(bo, UmsMemberLoginLog.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsMemberLoginLog entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会员登录记录信息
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
