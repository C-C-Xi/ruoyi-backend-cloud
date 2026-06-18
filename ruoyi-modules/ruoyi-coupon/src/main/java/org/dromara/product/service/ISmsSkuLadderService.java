package org.dromara.product.service;

import org.dromara.product.domain.SmsSkuLadder;
import org.dromara.product.domain.vo.SmsSkuLadderVo;
import org.dromara.product.domain.bo.SmsSkuLadderBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品阶梯价格Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsSkuLadderService {

    /**
     * 查询商品阶梯价格
     *
     * @param id 主键
     * @return 商品阶梯价格
     */
    SmsSkuLadderVo queryById(Long id);

    /**
     * 分页查询商品阶梯价格列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品阶梯价格分页列表
     */
    TableDataInfo<SmsSkuLadderVo> queryPageList(SmsSkuLadderBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品阶梯价格列表
     *
     * @param bo 查询条件
     * @return 商品阶梯价格列表
     */
    List<SmsSkuLadderVo> queryList(SmsSkuLadderBo bo);

    /**
     * 新增商品阶梯价格
     *
     * @param bo 商品阶梯价格
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsSkuLadderBo bo);

    /**
     * 修改商品阶梯价格
     *
     * @param bo 商品阶梯价格
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsSkuLadderBo bo);

    /**
     * 校验并批量删除商品阶梯价格信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
