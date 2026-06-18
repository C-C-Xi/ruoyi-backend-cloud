package org.dromara.product.service;

import org.dromara.product.domain.SmsHomeSubject;
import org.dromara.product.domain.vo.SmsHomeSubjectVo;
import org.dromara.product.domain.bo.SmsHomeSubjectBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsHomeSubjectService {

    /**
     * 查询首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     *
     * @param id 主键
     * @return 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     */
    SmsHomeSubjectVo queryById(Long id);

    /**
     * 分页查询首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】分页列表
     */
    TableDataInfo<SmsHomeSubjectVo> queryPageList(SmsHomeSubjectBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     *
     * @param bo 查询条件
     * @return 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     */
    List<SmsHomeSubjectVo> queryList(SmsHomeSubjectBo bo);

    /**
     * 新增首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     *
     * @param bo 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsHomeSubjectBo bo);

    /**
     * 修改首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     *
     * @param bo 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsHomeSubjectBo bo);

    /**
     * 校验并批量删除首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
