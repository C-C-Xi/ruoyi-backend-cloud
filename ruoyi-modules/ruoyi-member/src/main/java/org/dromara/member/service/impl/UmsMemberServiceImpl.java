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
import org.dromara.member.domain.bo.UmsMemberBo;
import org.dromara.member.domain.vo.UmsMemberVo;
import org.dromara.member.domain.UmsMember;
import org.dromara.member.mapper.UmsMemberMapper;
import org.dromara.member.service.IUmsMemberService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会员Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsMemberServiceImpl implements IUmsMemberService {

    private final UmsMemberMapper baseMapper;

    /**
     * 查询会员
     *
     * @param id 主键
     * @return 会员
     */
    @Override
    public UmsMemberVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会员列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员分页列表
     */
    @Override
    public TableDataInfo<UmsMemberVo> queryPageList(UmsMemberBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsMember> lqw = buildQueryWrapper(bo);
        Page<UmsMemberVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会员列表
     *
     * @param bo 查询条件
     * @return 会员列表
     */
    @Override
    public List<UmsMemberVo> queryList(UmsMemberBo bo) {
        LambdaQueryWrapper<UmsMember> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsMember> buildQueryWrapper(UmsMemberBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsMember> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsMember::getId);
        lqw.eq(bo.getLevelId() != null, UmsMember::getLevelId, bo.getLevelId());
        lqw.like(StringUtils.isNotBlank(bo.getUsername()), UmsMember::getUsername, bo.getUsername());
        lqw.eq(StringUtils.isNotBlank(bo.getPassword()), UmsMember::getPassword, bo.getPassword());
        lqw.like(StringUtils.isNotBlank(bo.getNickname()), UmsMember::getNickname, bo.getNickname());
        lqw.eq(StringUtils.isNotBlank(bo.getMobile()), UmsMember::getMobile, bo.getMobile());
        lqw.eq(StringUtils.isNotBlank(bo.getEmail()), UmsMember::getEmail, bo.getEmail());
        lqw.eq(StringUtils.isNotBlank(bo.getHeader()), UmsMember::getHeader, bo.getHeader());
        lqw.eq(bo.getGender() != null, UmsMember::getGender, bo.getGender());
        lqw.eq(bo.getBirth() != null, UmsMember::getBirth, bo.getBirth());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), UmsMember::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getJob()), UmsMember::getJob, bo.getJob());
        lqw.eq(StringUtils.isNotBlank(bo.getSign()), UmsMember::getSign, bo.getSign());
        lqw.eq(bo.getSourceType() != null, UmsMember::getSourceType, bo.getSourceType());
        lqw.eq(bo.getIntegration() != null, UmsMember::getIntegration, bo.getIntegration());
        lqw.eq(bo.getGrowth() != null, UmsMember::getGrowth, bo.getGrowth());
        lqw.eq(bo.getStatus() != null, UmsMember::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增会员
     *
     * @param bo 会员
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsMemberBo bo) {
        UmsMember add = MapstructUtils.convert(bo, UmsMember.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会员
     *
     * @param bo 会员
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsMemberBo bo) {
        UmsMember update = MapstructUtils.convert(bo, UmsMember.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsMember entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会员信息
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
