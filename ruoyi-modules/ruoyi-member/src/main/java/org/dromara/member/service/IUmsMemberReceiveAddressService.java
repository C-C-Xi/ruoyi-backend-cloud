package org.dromara.member.service;

import org.dromara.member.domain.UmsMemberReceiveAddress;
import org.dromara.member.domain.vo.UmsMemberReceiveAddressVo;
import org.dromara.member.domain.bo.UmsMemberReceiveAddressBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 会员收货地址Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IUmsMemberReceiveAddressService {

    /**
     * 查询会员收货地址
     *
     * @param id 主键
     * @return 会员收货地址
     */
    UmsMemberReceiveAddressVo queryById(Long id);

    /**
     * 分页查询会员收货地址列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 会员收货地址分页列表
     */
    TableDataInfo<UmsMemberReceiveAddressVo> queryPageList(UmsMemberReceiveAddressBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的会员收货地址列表
     *
     * @param bo 查询条件
     * @return 会员收货地址列表
     */
    List<UmsMemberReceiveAddressVo> queryList(UmsMemberReceiveAddressBo bo);

    /**
     * 新增会员收货地址
     *
     * @param bo 会员收货地址
     * @return 是否新增成功
     */
    Boolean insertByBo(UmsMemberReceiveAddressBo bo);

    /**
     * 修改会员收货地址
     *
     * @param bo 会员收货地址
     * @return 是否修改成功
     */
    Boolean updateByBo(UmsMemberReceiveAddressBo bo);

    /**
     * 校验并批量删除会员收货地址信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
