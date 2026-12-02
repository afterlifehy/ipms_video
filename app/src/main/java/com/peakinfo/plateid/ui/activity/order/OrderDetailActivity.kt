package com.peakinfo.plateid.ui.activity.order

import android.annotation.SuppressLint
import android.content.Intent
import android.view.View
import android.view.View.OnClickListener
import androidx.core.content.ContextCompat
import androidx.viewbinding.ViewBinding
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.peakinfo.base.BaseApplication
import com.peakinfo.base.arouter.ARouterMap
import com.peakinfo.base.bean.OrderBean
import com.peakinfo.base.ext.i18N
import com.peakinfo.base.ext.i18n
import com.peakinfo.base.ext.show
import com.peakinfo.base.util.Constant
import com.peakinfo.base.viewbase.VbBaseActivity
import com.peakinfo.common.util.AppUtil
import com.peakinfo.common.util.BigDecimalManager
import com.peakinfo.common.util.GlideUtils
import com.peakinfo.plateid.R
import com.peakinfo.plateid.databinding.ActivityOrderDetailBinding
import com.peakinfo.plateid.mvvm.viewmodel.OrderDetailViewModel
import com.zrq.spanbuilder.TextStyle

@Route(path = ARouterMap.ORDER_DETAIL)
class OrderDetailActivity : VbBaseActivity<OrderDetailViewModel, ActivityOrderDetailBinding>(), OnClickListener {
    val colors = intArrayOf(
        com.peakinfo.base.R.color.color_ff0371f4,
        com.peakinfo.base.R.color.color_ff0371f4,
        com.peakinfo.base.R.color.color_ff0371f4
    )
    val colors1 = intArrayOf(
        com.peakinfo.base.R.color.color_ffe92404,
        com.peakinfo.base.R.color.color_ffe92404,
        com.peakinfo.base.R.color.color_ffe92404
    )
    val colors2 = intArrayOf(com.peakinfo.base.R.color.color_ff666666, com.peakinfo.base.R.color.color_ff1a1a1a)
    val sizes = intArrayOf(16, 24, 16)
    val sizes2 = intArrayOf(19, 19)
    var order: OrderBean? = null
    val styles = arrayOf(TextStyle.NORMAL, TextStyle.BOLD, TextStyle.NORMAL)

    @SuppressLint("NewApi")
    override fun initView() {
        GlideUtils.instance?.loadImage(binding.layoutToolbar.ivBack, com.peakinfo.common.R.mipmap.ic_back_white)
        binding.layoutToolbar.tvTitle.text = i18N(com.peakinfo.base.R.string.订单详细信息)
        binding.layoutToolbar.tvTitle.setTextColor(ContextCompat.getColor(BaseApplication.instance(), com.peakinfo.base.R.color.white))
        GlideUtils.instance?.loadImage(binding.layoutToolbar.ivRight, com.peakinfo.common.R.mipmap.ic_video)
        binding.layoutToolbar.ivRight.show()

        order = intent.getParcelableExtra(ARouterMap.ORDER) as? OrderBean
        binding.tvPlate.text = order?.carLicense
        if (order?.paidAmount?.toDouble()!! > 0.0) {
            val strings = arrayOf(i18n(com.peakinfo.base.R.string.已付), order?.paidAmount.toString(), i18n(com.peakinfo.base.R.string.元))
            binding.tvPayment.text = AppUtil.getSpan(strings, sizes, colors, styles)
            binding.rtvTransactionRecord.delegate.setBackgroundColor(
                ContextCompat.getColor(
                    BaseApplication.instance(), com.peakinfo.base.R.color.color_ff0371f4
                )
            )
            binding.rtvTransactionRecord.setOnClickListener(this)
        } else if (order!!.paidAmount.toDouble() == 0.0 && order!!.amount.toDouble() == 0.0) {
            val strings = arrayOf(
                i18n(com.peakinfo.base.R.string.已付),
                AppUtil.keepNDecimals(order?.paidAmount.toString(), 2),
                i18n(com.peakinfo.base.R.string.元)
            )
            binding.tvPayment.text = AppUtil.getSpan(strings, sizes, colors, styles)
            binding.rtvTransactionRecord.delegate.setBackgroundColor(
                ContextCompat.getColor(
                    BaseApplication.instance(), com.peakinfo.base.R.color.color_ffbac8d8
                )
            )
            binding.rtvTransactionRecord.setOnClickListener(null)
        } else {
            val strings = arrayOf(
                i18n(com.peakinfo.base.R.string.欠),
                AppUtil.keepNDecimals(
                    BigDecimalManager.subtractionDoubleToString(
                        order?.amount!!.toDouble(),
                        order?.paidAmount!!.toDouble()
                    ), 2
                ),
                i18n(com.peakinfo.base.R.string.元)
            )
            binding.tvPayment.text = AppUtil.getSpan(strings, sizes, colors1, styles)
            binding.rtvTransactionRecord.delegate.setBackgroundColor(
                ContextCompat.getColor(
                    BaseApplication.instance(), com.peakinfo.base.R.color.color_ffbac8d8
                )
            )
            binding.rtvTransactionRecord.setOnClickListener(null)
        }
        binding.rtvTransactionRecord.delegate.init()

        val strings1 = arrayOf(i18N(com.peakinfo.base.R.string.订单) + "：", order?.orderNo.toString())
        binding.tvOrderNo.text = AppUtil.getSpan(strings1, sizes2, colors2)
        val strings2 = arrayOf(i18N(com.peakinfo.base.R.string.泊位) + "：", order?.parkingNo.toString())
        binding.tvBerth.text = AppUtil.getSpan(strings2, sizes2, colors2)
        val strings3 = arrayOf(i18N(com.peakinfo.base.R.string.路段) + "：", order?.streetName.toString())
        binding.tvStreet.text = AppUtil.getSpan(strings3, sizes2, colors2)
        val strings4 = arrayOf(i18N(com.peakinfo.base.R.string.入场) + "：", order?.startTime.toString())
        binding.tvStartTime.text = AppUtil.getSpan(strings4, sizes2, colors2)
        val strings5 = arrayOf(i18N(com.peakinfo.base.R.string.出场) + "：", order?.endTime.toString())
        binding.tvEndTime.text = AppUtil.getSpan(strings5, sizes2, colors2)
        val type= when (order?.orderType) {
            "0" -> "短时免费停车"
            "2" -> "补费"
            "9" -> "订单审核中"
            else -> "补费"
        }
        val strings8 = arrayOf("类型：", type)
        binding.tvOrderType.text = AppUtil.getSpan(strings8, sizes2, colors2)
        val strings6 = arrayOf(i18N(com.peakinfo.base.R.string.时长) + "：", AppUtil.millisToDate(order?.duration2!!.toLong() * 1000L))
        binding.tvTotalTime.text = AppUtil.getSpan(strings6, sizes2, colors2)
        val strings7 = arrayOf(i18N(com.peakinfo.base.R.string.总额) + "：", order?.amount.toString() + "元")
        binding.tvAmount.text = AppUtil.getSpan(strings7, sizes2, colors2)
    }

    override fun initListener() {
        binding.layoutToolbar.flBack.setOnClickListener(this)
        binding.layoutToolbar.ivRight.setOnClickListener(this)
        binding.rtvDebtCollection.setOnClickListener(this)
    }

    override fun initData() {
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.fl_back -> {
                onBackPressedSupport()
            }

            R.id.iv_right -> {
                ARouter.getInstance().build(ARouterMap.VIDEO_PIC).withString(ARouterMap.VIDEO_PIC_ORDER_NO, order?.orderNo)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK).navigation()
            }

            R.id.rtv_debtCollection -> {
                if (Constant.IS_CA) {
                    ARouter.getInstance().build(ARouterMap.CA_DEBT_COLLECTION).withString(ARouterMap.DEBT_CAR_LICENSE, order?.carLicense)
                        .withString(ARouterMap.DEBT_CAR_CARCOLOR, order?.carColor)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK).navigation()
                } else {
                    ARouter.getInstance().build(ARouterMap.DEBT_COLLECTION).withString(ARouterMap.DEBT_CAR_LICENSE, order?.carLicense)
                        .withString(ARouterMap.DEBT_CAR_CARCOLOR, order?.carColor)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK).navigation()
                }
            }

            R.id.rtv_transactionRecord -> {
                if (Constant.IS_CA) {
                    ARouter.getInstance().build(ARouterMap.CA_TRANSACTION_RECORD)
                        .withString(ARouterMap.TRANSACTION_RECORD_ORDER_NO, order?.orderNo).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        .navigation()
                } else {
                    ARouter.getInstance().build(ARouterMap.TRANSACTION_RECORD)
                        .withString(ARouterMap.TRANSACTION_RECORD_ORDER_NO, order?.orderNo)
                        .withString(ARouterMap.TRANSACTION_RECORD_CARLICENSE, order?.carLicense).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        .withString(ARouterMap.TRANSACTION_RECORD_CARCOLOR, order?.carColor).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        .navigation()
                }
            }
        }
    }

    override fun getVbBindingView(): ViewBinding {
        return ActivityOrderDetailBinding.inflate(layoutInflater)
    }

    override fun onReloadData() {
    }

    override val isFullScreen: Boolean
        get() = true

    override fun marginStatusBarView(): View? {
        return binding.layoutToolbar.ablToolbar
    }

    override fun providerVMClass(): Class<OrderDetailViewModel>? {
        return OrderDetailViewModel::class.java
    }
}