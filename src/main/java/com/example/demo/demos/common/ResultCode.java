package com.example.demo.demos.common;

import lombok.Getter;

/**
 * @author 王成伟
 * Created on 2021/7/15.
 */
@Getter
public enum ResultCode {

    /* 成功状态码 */
    SUCCESS(200, "success"),
    /* 系统错误： */
    SYSTEM_ERROR(10001, "系统繁忙，请稍后重试"),
    /* 参数错误： */
    PARAM_ERROR(10002, "参数有误"),
    /* 请求参数为空错误： */
    PARAM_NULL_ERROR(10003, "参数不能为空"),
    /* 数据不存在错误： */
    DATA_EMPTY_ERROR(10004, "数据不存在"),

    /* 参数错误： */
    PARAM_ERROR_DATA(100021, "数据不存在"),
    PARAM_COUNT_DATA(100022, "数据数量异常"),
    PARAM_STATUS_DATA(100023, "数据状态异常"),
    OPS_ATT_TYPE_ERROR(100024, "配件类型不能重复"),
    PARAM_UP_ERROR_DATA(100025, "上传数据有问题"),
    PUSH_PARAM_EMPTY_DATA(100026, "推送数据为空"),
    /* 非法登录：*/
    ILLEGAL_ERROR(10003, "用户非法登录"),
    /* 鉴权模块 */
    REFRESH_TOKEN_ERROR(11001, "刷新token出现错误"),
    ADVERT_ERROR(11002, "屏保/广告新增不符合要求，有已经生效的文件未删除！"),
    /* 请求参数为空错误： */
    YZH_ERROR(10005, "云账户返回异常"),
    /* 云账户金额不足： */
    YZH_MONEY_ERROR(10006, "云账户金额不足"),
    /* 用户模块：20001-29999*/
    USER_NOT_LOGGED_IN(20001, "用户未登录"),
    USER_LOGIN_ERROR(20002, "用户名或者密码错误，请检查重试"),
    USER_ACCOUNT_FORBIDDEN(20003, "账号已被禁用"),
    ERROR_ENTERING_OLD_PASSWORD(20004, "输入的旧密码有误"),
    USER_HAS_EXISTED(20005, "用户已存在"),
    USER_ACTIVE(1, "已激活"),
    USER_DISABLE(0, "未激活"),
    USER_EMAIL_ERROR(21002, "邮箱格式有误"),
    USER_EMAIL_REGISTERED(21003, "邮件已经注册"),
    USER_EMAIL_ACTIVE_URL_EXPIRED(21004, "激活邮件的连接已经过期"),
    USER_MINI_BIND(21005, "用户已经绑定，请勿重复操作"),
    USER_ADD_ERROR(21006, "系统用户新增失败！"),
    MINI_USER_ISNO(21007, "该电话的小程序用户不存在！"),
    MINI_AUDIT(21008, "用户未审核！"),
    MINI_NOT_BIND(21010, "用户未绑定！"),
    USER_COUNT(21009, "用户数量不正确！"),
    QRCODE_ERROR(21011, "二维码失效！"),

    ROlECX_ADD_ERROR(21012, "商户下已经有促销员角色！"),
    ROlEYW_ADD_ERROR(21013, "服务商下已经有运维角色！"),
    ROlEYW_OPS_ERROR(21019, "服务商下没有运维负责人！"),

    ROLE_NOT_ERROR(21014, "角色不存在！"),
    ROLE_ERROR(21018, "该功能不能用于该角色！"),
    ROLE_AUDIT_ERROR(21015, "自己不能审核自己！"),

    APPID_ERROR(21016, "APPID重复！"),

    ROLE_MENU_ERROR(21017, "该角色无此菜单权限！"),


    /**
     * 文件服务模块22000~23000
     */
    UPLOAD_FILE_ERROR(22000, "文件上传失败"),
    UPLOAD_FILE_NOT_EXIST(22001, "上传的文件不存在"),

    // 数据访问 30000 - 40000
    DATA_IS_USING(30001, "资源被占用无法处理"),

    // 柜子 相关错误 50000 - 60000
    NETTY_CHANNO_LOST(50001, "设备断开连接"),
    CABINET_NOT_BIND(50100, "机柜未绑定！"),
    CABINET_EXECIT(50102, "机柜SN重复！"),
    CABINET_ERROR(50104, "cabId查询到的机柜有多个或没有！"),
    CABINET_NOT(50105, "机柜不存在"),
    FACILITY_NOT(50106, "设备不存在！"),
    CABINET_HOME_NOT(501007, "舱位不存在！"),


    // 微信获取电话号 相关错误 60000 - 60500
    PAY_PHONE_NOT_GET(60001, "获取电话号失败"),
    // 支付宝获取电话号 相关错误 60000 - 60500
    PAY_ZFB_PHONE_NOT_GET(60002, "支付宝获取电话号失败"),

    //
    //支付相关错误码
    PAY_WX_CREATER_ORDER_ERROR(65001, "微信订单创建失败"),
    PAY_WX_JSAPI_CREATE_ORDER_ERROR(65002, "微信订单创建失败"),
    PAY_WX_ORDER_CLOSE_ERROR(65003, "微信订单取消"),
    PAY_WX_RETURN_ORDER_MONEY(65050, "微信退款失败"),


    PAY_ZFB_CREATER_ORDER_ERROR(66001, "支付宝订单预授权失败"),
    PAY_ZFB_QUERY_ORDER_ERROR(66002, "支付宝查询资金授权操作失败"),
    PAY_ZFB_JSAPI_CREATE_ORDER_ERROR(66003, "支付宝订单创建失败"),
    PAY_ZFB_ORDER_CLOSE_ERROR(65004, "支付宝订单订单取消"),
    PAY_ZFB_RETURN_ORDER_MONEY(66050, "支付宝退款失败"),
    PAY_ZFB_SING(66051, "支付宝验签失败"),
    PAY_ZFB_DECRYPT(66052, "支付宝解密异常"),

    //订单
    ORDER_STUTAS(67000, "只有已完结的订单（到账后48小时内）可进行退款。"),
    ORDER_REFUND_ERROR(67015, "48小时后不可退款！"),
    LOST_DEFALT_CHARGE(67001, "没有默认资费！"),
    REFUND_ZERO(67002, "退费金额为0 不需要退款"),
    REFUND_ERROR(67003, "退费金额大于了实际订单设备花费金额！"),
    ORDER_UNUSUAL_ERROR(67004, "订单状态异常，归还失败！"),
    BACK_ERROR(67006, "重复归还！"),
    SEND_ERROR(67006, "重复租借！"),
    ORDER_STATUS_ERROR(67007, "订单状态异常，重复租借！"),
    OPENDOOR_ERROR(67008, "开门失败！"),
    ORDER_STATUS_ERROR_HAND(67009, "订单状态不是租借中、使用中、部分租借，不能手动完结！"),
    ORDER_STATUS_ERROR_CANCEL(67011, "订单已经取消过预授权！"),
    ORDER_CREATE_ERROR(67012, "二维码失效！"),
    ORDER_SEND_ERROR(67013, "租借失败订单无法上送设备！"),
    ORDER_CREATR_ERROR(67014, "创建失败，机柜没有绑定商户！"),
    ORDER_STATUS_ERROR_1(67016, "不是【创建订单】状态"),

    ORDER_WAIT_PAY_ERROR(67017, "有待支付的订单"),
    ORDER_END(67018, "该订单已经支付"),

    //提现
    CASHOUT_STATUS_ERROR(71000, "提现申请单状态异常！"),
    CASHOUT_DAY_ERROR(71001, "7天内不能重复提现！"),
    CASHOUT_HAS_STATUS_ERROR(71001, "有未完成或成功提现的申请记录！"),

    //优惠券
    COUPON_issuesNum_ERROR(73000, "发行量不能小于领取数量！"),
    COUPON_PACKAGE_ERROR(73001, "当前商户不存在券包活动！"),

    //提成
    PUSHMONEY_DEL_ERROR(67005, "删除失败，有已经绑定的促销员角色！"),
    //优惠券
    COUPON_COUNT_ERROR(70001, "限领10张！"),

    COUPON_LEAVE_ERROR(70003, "来晚了,已领完~"),
    COUPON_NO_LEAVE_ERROR(70003, "库存不足！"),

    COUPON_USER_ORDER_ERROR(70006, "仅限新用户！"),
    COUPON_USER_ORDER_ERROR_1(70007, "仅限会员！"),

    COUPON_MODEL_STATUS_ERROR(70004, "来晚了,已过期~"),
    COUPON_MODEL_STATUS_1_ERROR(70006, "活动未开始！"),

    COUPON_PAY_ERROR(70005, "支付失败！"),

    COUPON_GET_ERROR(70002, "已到个人领取上限"),
    COUPON_GET_TURNTABLE_ERROR(70008, "优惠券已被领取！"),
    REDPACKET_GET_ERROR(70003, "出现小问题，请私信公众号管理员"),


    //幸运大转盘
    TURNTABLE_LOCK_ERROR(72001, "当前已重复抽取，请稍后再试"),
    TURNTABLE_NOT_ACTIVITY(72002, "当前商户未参与活动"),
    TURNTABLE_NOT_TIME_ACTIVITY(72003, "当前未在活动时间内"),
    TURNTABLE_TIME_CONFLICT(72004, "当前绑定时间存在与其他活动冲突"),


    //发票
    INVOICE_PARAM_NOT_NULL(730001, "参数不得为空"),
    INVOICE_NOT_APPLY_DETAIL(730002, "当前没有申请记录"),
    INVOICE_PARAM_NOT_NULL_TAX_NUMBER(730003, "纳税人识别号不得为空"),
    INVOICE_PARAM_NOT_REAPPLY(730004, "已达重新发送上限，无法再次操作"),
    INVOICE_ORDER_REAPPLY(730005, "存在已申请的订单，请耐心等待"),
    INVOICE_PARAM_NOT_NULL_COMPANY_ADDRESS(730006, "注册地址不得为空"),
    INVOICE_PARAM_NOT_NULL_COMPANY_TEL(730007, "注册电话不得为空"),
    INVOICE_PARAM_NOT_NULL_COMPANY_BANK_NAME(730008, "开户银行不得为空"),
    INVOICE_PARAM_NOT_NULL_COMPANY_BANK_NUMBER(730009, "银行账号不得为空"),
    INVOICE_PARAM_COMPANY_BANK_NUMBER_ERROR(730010, "银行账号格式有误"),
    INVOICE_PARAM_COMPANY_TEL_ERROR(730011, "注册电话格式有误"),



    //年卡

    CARD_MONEY_ERROR(740001, "订单价格异常"),
    CARD_NOT_PARAM(740002, "参数不能为空"),
    CARD_NOT_NULL(740003, "查找不到相应信息"),
    CARD_RECEIPT_ZERO(740005, "实付金额为0元，无需退款"),
    CARD_USED(740006, "已激活使用，无法退款"),
    CARD_TO_MAX(740007, "已到达发行最大数量，请联系商户人员"),
    CARD_NOT_STATUS(740008, "卡已被核销，无需重复操作"),
    CARD_VALIDATE_CODE_ERROR(74009, "核销码错误，请核对信息"),
    CARD_NOT_USED_STATUS(740010, "卡已被禁用，请联系商户人员"),
    CARD_NOT_USED(740011, "卡已下架，请联系商户人员"),
    CARD_VALIDATE_ORDER_ERROR(74012, "已重复，请查看订单"),
    CARD_LIMIT_PRICE_ZERO_ERROR(74013, "售价不能小于等于零"),


    CARD_ISSUES_NUM_ERROR(74001, "发行量不能小于领取数量"),


    //商户订单
    INSTALL_HEAD_PERSON(80002, "该商户对应服务商下的运维角色没有负责人！"),
    INSTALL_HEAD(80003, "该商户对应服务商下没有运维角色"),
    NOT_SEND_COUT_ERROR(80001, "待发货数量不足！"),


    /* AQ 商户订单推送 */
    NOT_CLOCK(90002, "请打卡！"),
    AQ_SEND_ERROR(90001, "云租系统商户数据缺失，无法创建商户订单"),

    AQ_AUDIT_NO_SEND_ERROR(90002, "审核未通过"),

    AQ_AUDIT_SEND_ERROR(90003, "审核成功，已成功创建交付订单"),

    AQ_REVOKE_ERROR(90004, "已有产品、商品、物料发货，不允许撤销商户订单"),

    /* 运营工单 */
    WORK_OVER_MAX_COUNT_ERROR(100001, "挂起已超最大次数"),
    WORK_APPLY_DELAY_ERROR(100002, "申请延迟失败"),

    /* 出差管理 */
    AQ_AUDIT_NO_CANCEL_ERROR(120001, "审核中，无法取消"),

    /**
     * 保养工单
     */
    MS_ORDER_ASSET_IS_NULL(110001, "当前资产信息为空"),
    /**
     * 邮件发送失败
     */
    SEND_EMAIL_ERROR(130001, "邮件发送失败，请检查邮箱格式或当月账单是否已全部发送成功"),
    SEND_EMAIL_FORMAT_ERROR(130002, "邮件发送失败，请检查邮箱格式"),
    SEND_EMAIL_TEMPLATE_NOT_BOUND(130003, "邮件发送失败，未绑定邮件模板"),

    LIFT_PARAM_ID_IS_NULL(200001, "参数主键为空"),
    LIFT_BORROW_STATUS_ERROR(200002, "当前工单状态不符合此操作，请查看详情"),
    LIFT_BORROW_SEND_REPEAT_ERROR(200003, "SN存在重复，请检查"),
    LIFT_BORROW_MAX_ERROR(200005, "借用数量超过最大限制，无法借用"),
    LIFT_BORROW_SEND_MAX_ERROR(200007, "发货数量超过借用数量"),
    LIFT_ID_ERROR(200004, "参数无效,请检查传参"),
    LIFT_BORROW_SN_ERROR(200006, "sn码未在资产台账中,请检查"),
    LIFT_ASSET_OUTBOUND_BUSINESS_NULL(200008, "商户名称未在金蝶查到"),
    LIFT_ASSET_BUSINESS_ERROR(200011, "商户名称在金蝶系统异常"),
    LIFT_ASSET_OUTBOUND_ERROR(200009, "推送金蝶资产批量变更异常"),
    LIFT_ASSET_BILL_NO_NULL(200010, "物料码不得为空"),
    
    
    
    //小程序用户
    
    DATA_IS_REPEAT(500001, "数据存在重复，请核实"),
    CLOCK_RANGE_ERROR(500002, "当前不在可打卡范围"),







    CRM_SYNC_EXIST(300001, "数据同步失败,客户编号已存在"),
    CRM_SYNC_AUDIT_EXIST(300002, "商户审核中,无需重复提交审核"),
    CRM_SYNC_NAME_EXIST(300003, "商户名称已存在,请检查"),
    CRM_CONCAT_NO_EXIST(300004, "协议号存在重复,请检查"),

    /**
     * AQ手动解约
     */
    MANUAL_CONTRACT_TERMINATION(210000, "非签约客户不能进行手动解约"),
    //分账
    SPLIT_IN_ERROR(220001, "分账方状态不正确，不能开启"),
    SPLIT_ORDER_IN_ERROR(220002, "不是可自动分账的订单！"),
    /**
     * 售卖
     */

    SALE_ORDER_NOT_EXIST(400001, "订单不存在"),
    SALE_ORDER_STATUS_ERROR(400002, "订单状态异常"),
    SALE_ORDER_RECEIPT_ZERO(400003, "实收金额为0元，无需退款"),
    SALE_ORDER_OVER_REFUND(400004, "超出实收金额额度，无法退款"),
    SALE_ORDER_REFUND_ERROR(400005, "发起退款失败"),
    SALE_ORDER_AFTER_SALES_CLOSE(400006, "商品购买时间已超过2天，售后服务已关闭"),

    /**
     * 预算收入
     */
    BUDGET_INCOME_RECORD_EXIST(500001, "当前日期的预算收入记录已经生成，请直接编辑！"),
    NO_CREATE(89555501, "平台管理员禁止创建"),

    /**
     * 水枪接入
     */
    WATER_PISTOL_INTERFACE_ERROR(6000001, "接口调用失败"),
    WATER_PISTOL_RETURN_ERROR(6000002, "接口返回异常"),
    WATER_PISTOL_DEVICE_NOT_IN_WAREHOUSE(6000003, "当前设备不在仓"),
    WATER_PISTOL_DEVICE_RENTED(6000004, "当前设备已被租借"),
    CABINET_OFFLINE(6000005, "当前机柜不在线"),
    CABINET_DUPLICATE_ADD_FAILED(6000006, "机柜号重复，无法添加"),

    PUSHMONEY_SET_BUSINESS_REPEAT(700001, "商户绑定重复"),

    WECHAT_PUSH_MONEY_ERROR(800001, "微信支付二维码生成失败"),
    ALIPAY_PUSH_MONEY_ERROR(800002, "支付宝支付二维码生成失败"),
    PUSH_MONEY_ERROR(800003, "暂无当前支付方式"),


    ASSET_PUSH_DISPOSAL_ERROR(68700001, "推送处置单报错"),
    ;


    private Integer code;
    private String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
