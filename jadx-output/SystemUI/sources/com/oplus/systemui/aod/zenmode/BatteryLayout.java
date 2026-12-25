package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.receiver.BatteryChangeReceiver;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BatteryLayout extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BatteryLayout";
    private static final String WIRELESS_REVERSE_CHG_TYPE = "wireless_reverse_chg_type";
    private final IReceiverListener mBatteryChangedReceiver;
    private TextView mBatteryLevelView;
    private BatteryStatus mBatteryStatus;
    private BatteryView mBatteryView;
    private Context mContext;
    public boolean mHasRegisterReceiver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BatteryLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        BatteryLayout$mBatteryChangedReceiver$1 batteryLayout$mBatteryChangedReceiver$1 = new BatteryLayout$mBatteryChangedReceiver$1();
        batteryLayout$mBatteryChangedReceiver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryChangedReceiver = batteryLayout$mBatteryChangedReceiver$1;
        this.mContext = context;
    }

    public static final void access$updateBatteryStatus(BatteryLayout batteryLayout, int i, int i2, int i3, boolean z, boolean z2) {
        BatteryStatus batteryStatus = new BatteryStatus(batteryLayout.mContext);
        batteryStatus.setIsCharging(i != 0);
        batteryStatus.setIsFull(i2 == 5);
        batteryStatus.setLevel(i3);
        batteryStatus.setPluggedWireless(z);
        batteryStatus.setReverseChargeType(z2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "BatteryLayout-->".concat("updateBatteryStatus: batteryStatus is " + batteryStatus));
        }
        if (!batteryStatus.equals(batteryLayout.mBatteryStatus)) {
            batteryLayout.mBatteryStatus = batteryStatus;
            batteryLayout.updateBatteryLevel(batteryStatus);
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "BatteryLayout-->battery status not change , so return");
        }
    }

    public final void onBatteryLayoutDestroy() {
        if (this.mHasRegisterReceiver) {
            Context context = this.mContext;
            if (context != null) {
                BatteryChangeReceiver.getInstance().unregister(context);
            }
            BatteryChangeReceiver.getInstance().removeListener(this.mBatteryChangedReceiver);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mBatteryStatus = new BatteryStatus(this.mContext);
        this.mBatteryView = (BatteryView) findViewById(R.id.zen_aod_battery_view);
        this.mBatteryLevelView = (TextView) findViewById(R.id.tv_zen_aod_battery_level_view);
        BatteryStatus batteryStatus = this.mBatteryStatus;
        if (batteryStatus != null) {
            batteryStatus.updateInfo();
        }
        this.mHasRegisterReceiver = true;
        Context context = this.mContext;
        if (context != null) {
            BatteryChangeReceiver.getInstance().register(context);
        }
        BatteryChangeReceiver.getInstance().addListener(this.mBatteryChangedReceiver);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "BatteryLayout-->registerAodBroadcast: with oplus safe permissions");
        }
        setVisibility(0);
        updateBatteryLevel(this.mBatteryStatus);
    }

    public final void updateBatteryLevel(BatteryStatus batteryStatus) {
        TextView textView;
        Resources resources;
        BatteryView batteryView = this.mBatteryView;
        if (batteryView != null) {
            batteryView.setBatteryLevel(batteryStatus != null ? Integer.valueOf(batteryStatus.getLevel()) : null);
        }
        if (AodData.getInstance(this.mContext).mShowSamllFontLanaguage && (textView = this.mBatteryLevelView) != null) {
            Context context = getContext();
            textView.setHeight((context == null || (resources = context.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R.dimen.aod_battery_text_for_rm_mm));
        }
        if (batteryStatus != null) {
            try {
                TextView textView2 = this.mBatteryLevelView;
                if (textView2 != null) {
                    textView2.setText(NumberFormat.getPercentInstance().format(batteryStatus.getLevel() / 100.0f));
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "BatteryLayout-->".concat(batteryStatus.toString()));
                }
            } catch (ArithmeticException unused) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "BatteryLayout-->update battery level error");
                }
            }
        }
    }

    public BatteryLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ BatteryLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public BatteryLayout(Context context) {
        this(context, null, 0, 6, null);
    }
}
