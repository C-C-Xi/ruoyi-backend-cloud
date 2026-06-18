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
import org.dromara.member.domain.bo.UmsMemberLevelBo;
import org.dromara.member.domain.vo.UmsMemberLevelVo;
import org.dromara.member.domain.UmsMemberLevel;
import org.dromara.member.mapper.UmsMemberLevelMapper;
import org.dromara.member.service.IUmsMemberLevelService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 会员等级Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsMemberLevelServiceImpl implements IUmsMemberLevelService {

    private final UmsMemberLevelMapper baseMapper;

    /**
     * 查询会员等级
     *
     * @param id 主键
     * @return 会员等级
     */
    @Override
    public UmsMemberLevelVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询会员等级列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员等级分页列表
     */
    @Override
    public TableDataInfo<UmsMemberLevelVo> queryPageList(UmsMemberLevelBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsMemberLevel> lqw = buildQueryWrapper(bo);
        Page<UmsMemberLevelVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的会员等级列表
     *
     * @param bo 查询条件
     * @return 会员等级列表
     */
    @Override
    public List<UmsMemberLevelVo> queryList(UmsMemberLevelBo bo) {
        LambdaQueryWrapper<UmsMemberLevel> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsMemberLevel> buildQueryWrapper(UmsMemberLevelBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsMemberLevel> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsMemberLevel::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), UmsMemberLevel::getName, bo.getName());
        lqw.eq(bo.getGrowthPoint() != null, UmsMemberLevel::getGrowthPoint, bo.getGrowthPoint());
        lqw.eq(bo.getDefaultStatus() != null, UmsMemberLevel::getDefaultStatus, bo.getDefaultStatus());
        lqw.eq(bo.getFreeFreightPoint() != null, UmsMemberLevel::getFreeFreightPoint, bo.getFreeFreightPoint());
        lqw.eq(bo.getCommentGrowthPoint() != null, UmsMemberLevel::getCommentGrowthPoint, bo.getCommentGrowthPoint());
        lqw.eq(bo.getPriviledgeFreeFreight() != null, UmsMemberLevel::getPriviledgeFreeFreight, bo.getPriviledgeFreeFreight());
        lqw.eq(bo.getPriviledgeMemberPrice() != null, UmsMemberLevel::getPriviledgeMemberPrice, bo.getPriviledgeMemberPrice());
        lqw.eq(bo.getPriviledgeBirthday() != null, UmsMemberLevel::getPriviledgeBirthday, bo.getPriviledgeBirthday());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), UmsMemberLevel::getNote, bo.getNote());
        return lqw;
    }

    /**
     * 新增会员等级
     *
     * @param bo 会员等级
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsMemberLevelBo bo) {
        UmsMemberLevel add = MapstructUtils.convert(bo, UmsMemberLevel.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改会员等级
     *
     * @param bo 会员等级
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsMemberLevelBo bo) {
        UmsMemberLevel update = MapstructUtils.convert(bo, UmsMemberLevel.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsMemberLevel entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除会员等级信息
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
