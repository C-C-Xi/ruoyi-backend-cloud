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
import org.dromara.product.domain.bo.SmsHomeSubjectBo;
import org.dromara.product.domain.vo.SmsHomeSubjectVo;
import org.dromara.product.domain.SmsHomeSubject;
import org.dromara.product.mapper.SmsHomeSubjectMapper;
import org.dromara.product.service.ISmsHomeSubjectService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsHomeSubjectServiceImpl implements ISmsHomeSubjectService {

    private final SmsHomeSubjectMapper baseMapper;

    /**
     * 查询首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     *
     * @param id 主键
     * @return 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     */
    @Override
    public SmsHomeSubjectVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】分页列表
     */
    @Override
    public TableDataInfo<SmsHomeSubjectVo> queryPageList(SmsHomeSubjectBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsHomeSubject> lqw = buildQueryWrapper(bo);
        Page<SmsHomeSubjectVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     *
     * @param bo 查询条件
     * @return 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     */
    @Override
    public List<SmsHomeSubjectVo> queryList(SmsHomeSubjectBo bo) {
        LambdaQueryWrapper<SmsHomeSubject> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsHomeSubject> buildQueryWrapper(SmsHomeSubjectBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsHomeSubject> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsHomeSubject::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), SmsHomeSubject::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), SmsHomeSubject::getTitle, bo.getTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getSubTitle()), SmsHomeSubject::getSubTitle, bo.getSubTitle());
        lqw.eq(bo.getStatus() != null, SmsHomeSubject::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getUrl()), SmsHomeSubject::getUrl, bo.getUrl());
        lqw.eq(bo.getSort() != null, SmsHomeSubject::getSort, bo.getSort());
        lqw.eq(StringUtils.isNotBlank(bo.getImg()), SmsHomeSubject::getImg, bo.getImg());
        return lqw;
    }

    /**
     * 新增首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     *
     * @param bo 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsHomeSubjectBo bo) {
        SmsHomeSubject add = MapstructUtils.convert(bo, SmsHomeSubject.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     *
     * @param bo 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsHomeSubjectBo bo) {
        SmsHomeSubject update = MapstructUtils.convert(bo, SmsHomeSubject.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsHomeSubject entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】信息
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
