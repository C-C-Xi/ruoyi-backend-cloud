package org.dromara.product.service;

import org.dromara.product.domain.SmsSeckillSkuNotice;
import org.dromara.product.domain.vo.SmsSeckillSkuNoticeVo;
import org.dromara.product.domain.bo.SmsSeckillSkuNoticeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 秒杀商品通知订阅Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsSeckillSkuNoticeService {

    /**
     * 查询秒杀商品通知订阅
     *
     * @param id 主键
     * @return 秒杀商品通知订阅
     */
    SmsSeckillSkuNoticeVo queryById(Long id);

    /**
     * 分页查询秒杀商品通知订阅列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 秒杀商品通知订阅分页列表
     */
    TableDataInfo<SmsSeckillSkuNoticeVo> queryPageList(SmsSeckillSkuNoticeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的秒杀商品通知订阅列表
     *
     * @param bo 查询条件
     * @return 秒杀商品通知订阅列表
     */
    List<SmsSeckillSkuNoticeVo> queryList(SmsSeckillSkuNoticeBo bo);

    /**
     * 新增秒杀商品通知订阅
     *
     * @param bo 秒杀商品通知订阅
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsSeckillSkuNoticeBo bo);

    /**
     * 修改秒杀商品通知订阅
     *
     * @param bo 秒杀商品通知订阅
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsSeckillSkuNoticeBo bo);

    /**
     * 校验并批量删除秒杀商品通知订阅信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
