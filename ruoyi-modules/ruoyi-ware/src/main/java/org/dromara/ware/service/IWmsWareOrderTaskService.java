package org.dromara.ware.service;

import org.dromara.ware.domain.WmsWareOrderTask;
import org.dromara.ware.domain.vo.WmsWareOrderTaskVo;
import org.dromara.ware.domain.bo.WmsWareOrderTaskBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 库存工作单Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IWmsWareOrderTaskService {

    /**
     * 查询库存工作单
     *
     * @param id 主键
     * @return 库存工作单
     */
    WmsWareOrderTaskVo queryById(Long id);

    /**
     * 分页查询库存工作单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 库存工作单分页列表
     */
    TableDataInfo<WmsWareOrderTaskVo> queryPageList(WmsWareOrderTaskBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的库存工作单列表
     *
     * @param bo 查询条件
     * @return 库存工作单列表
     */
    List<WmsWareOrderTaskVo> queryList(WmsWareOrderTaskBo bo);

    /**
     * 新增库存工作单
     *
     * @param bo 库存工作单
     * @return 是否新增成功
     */
    Boolean insertByBo(WmsWareOrderTaskBo bo);

    /**
     * 修改库存工作单
     *
     * @param bo 库存工作单
     * @return 是否修改成功
     */
    Boolean updateByBo(WmsWareOrderTaskBo bo);

    /**
     * 校验并批量删除库存工作单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
