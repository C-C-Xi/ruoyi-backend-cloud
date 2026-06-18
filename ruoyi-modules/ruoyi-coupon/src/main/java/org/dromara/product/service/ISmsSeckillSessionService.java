package org.dromara.product.service;

import org.dromara.product.domain.SmsSeckillSession;
import org.dromara.product.domain.vo.SmsSeckillSessionVo;
import org.dromara.product.domain.bo.SmsSeckillSessionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 秒杀活动场次Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsSeckillSessionService {

    /**
     * 查询秒杀活动场次
     *
     * @param id 主键
     * @return 秒杀活动场次
     */
    SmsSeckillSessionVo queryById(Long id);

    /**
     * 分页查询秒杀活动场次列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 秒杀活动场次分页列表
     */
    TableDataInfo<SmsSeckillSessionVo> queryPageList(SmsSeckillSessionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的秒杀活动场次列表
     *
     * @param bo 查询条件
     * @return 秒杀活动场次列表
     */
    List<SmsSeckillSessionVo> queryList(SmsSeckillSessionBo bo);

    /**
     * 新增秒杀活动场次
     *
     * @param bo 秒杀活动场次
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsSeckillSessionBo bo);

    /**
     * 修改秒杀活动场次
     *
     * @param bo 秒杀活动场次
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsSeckillSessionBo bo);

    /**
     * 校验并批量删除秒杀活动场次信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
