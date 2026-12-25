package com.oplus.systemui.aod.aodclock.off.battery;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.tintimageview.COUITintUtil;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class BatteryLayout extends LinearLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final BatteryLayout$$ExternalSyntheticLambda0 mBatteryChangedReceiver;
    public ImageView mBatteryChargeView;
    public final TextView mBatteryLevelView;
    public BatteryStatus mBatteryStatus;
    public final BatteryView mBatteryView;
    public final int mClockTextColor;
    public final Context mContext;
    public boolean mHasRegisterReceiver;
    public boolean mShouldShowChargingIcon;

    public BatteryLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        BatteryLayout$$ExternalSyntheticLambda0 batteryLayout$$ExternalSyntheticLambda0 = new BatteryLayout$$ExternalSyntheticLambda0();
        batteryLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryChangedReceiver = batteryLayout$$ExternalSyntheticLambda0;
        this.mContext = context;
        setOrientation(0);
        if (!AodData.getInstance(context).mAodOptionsMgr.isCurrentAodSwitchEnable() || AodData.getInstance(context).getAodEnableClockOnly() != 0 || AodData.getInstance(context).shouldUseNewRenderMethod()) {
            setVisibility(8);
            return;
        }
        Locale.getDefault();
        AodClockHelper.getInstance().getClass();
        this.mClockTextColor = AodClockHelper.getTextColorForLockScreen(context);
        this.mBatteryStatus = new BatteryStatus(context);
        this.mBatteryView = new BatteryView(getContext());
        this.mBatteryLevelView = new TextView(getContext());
        this.mBatteryStatus.updateInfo();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        this.mBatteryView.setLayoutParams(layoutParams);
        addView(this.mBatteryView);
        if (this.mShouldShowChargingIcon) {
            addBatteryChargeView();
        }
        addBatteryLevelView();
        setVisibility(0);
        updateBatteryLevel(this.mBatteryStatus);
    }

    private Drawable getChargeIcon() throws Resources.NotFoundException {
        BatteryStatus batteryStatus = this.mBatteryStatus;
        if (batteryStatus.mIsPluggedWireless) {
            Drawable drawable = getResources().getDrawable(R.drawable.aod_plugged_wireless_icon);
            COUITintUtil.tintDrawable(this.mClockTextColor, drawable);
            return drawable;
        }
        if (batteryStatus.mIsCharging) {
            Drawable drawable2 = getResources().getDrawable(R.drawable.aod_clock_charging_icon);
            COUITintUtil.tintDrawable(this.mClockTextColor, drawable2);
            return drawable2;
        }
        if (batteryStatus.mIsReverseChargeType) {
            Drawable drawable3 = getResources().getDrawable(R.drawable.aod_reverse_charge_icon);
            COUITintUtil.tintDrawable(this.mClockTextColor, drawable3);
            return drawable3;
        }
        Drawable drawable4 = getResources().getDrawable(R.drawable.aod_clock_charging_icon);
        COUITintUtil.tintDrawable(this.mClockTextColor, drawable4);
        return drawable4;
    }

    public final void addBatteryChargeView() {
        if (this.mBatteryChargeView == null) {
            this.mBatteryChargeView = new ImageView(getContext());
        }
        if (this.mBatteryChargeView.getParent() != null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(getContext().getResources().getDimensionPixelSize(R.dimen.aod_battery_icon_left_margin));
        layoutParams.gravity = 16;
        this.mBatteryChargeView.setLayoutParams(layoutParams);
        this.mBatteryChargeView.setImageDrawable(getChargeIcon());
        addView(this.mBatteryChargeView, getChildCount() == 0 ? 0 : 1);
    }

    public final void addBatteryLevelView() {
        Typeface typefaceCreate;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (this.mShouldShowChargingIcon) {
            layoutParams.setMarginStart(getContext().getResources().getDimensionPixelSize(R.dimen.aod_battery_view_left_margin));
        } else {
            layoutParams.setMarginStart(getContext().getResources().getDimensionPixelSize(R.dimen.aod_battery_icon_left_margin));
        }
        layoutParams.gravity = 16;
        this.mBatteryLevelView.setLayoutParams(layoutParams);
        this.mBatteryLevelView.setGravity(16);
        this.mBatteryLevelView.setIncludeFontPadding(false);
        TextView textView = this.mBatteryLevelView;
        try {
            typefaceCreate = Typeface.create("sans-serif-medium", 0);
        } catch (Exception unused) {
            typefaceCreate = Typeface.DEFAULT;
        }
        textView.setTypeface(typefaceCreate);
        addView(this.mBatteryLevelView);
    }

    public final void updateBatteryLevel(BatteryStatus batteryStatus) {
        BatteryView batteryView;
        Typeface typefaceCreate;
        if (batteryStatus == null || (batteryView = this.mBatteryView) == null || this.mBatteryLevelView == null) {
            return;
        }
        batteryView.setBatteryLevel(batteryStatus.getLevel());
        boolean z = !batteryStatus.mIsFull && (batteryStatus.mIsCharging || batteryStatus.mIsPluggedWireless || batteryStatus.mIsReverseChargeType);
        this.mShouldShowChargingIcon = z;
        if (!z && this.mBatteryChargeView != null) {
            removeView(this.mBatteryLevelView);
            addBatteryLevelView();
        }
        boolean z2 = !batteryStatus.mIsFull && (batteryStatus.mIsCharging || batteryStatus.mIsPluggedWireless || batteryStatus.mIsReverseChargeType);
        this.mShouldShowChargingIcon = z2;
        if (z2) {
            addBatteryChargeView();
        } else {
            removeView(this.mBatteryChargeView);
        }
        if (AodData.getInstance(this.mContext).mShowSamllFontLanaguage) {
            this.mBatteryLevelView.setHeight(getContext().getResources().getDimensionPixelSize(R.dimen.aod_battery_text_for_rm_mm));
        }
        this.mBatteryLevelView.setTextSize(1, 12.0f);
        TextView textView = this.mBatteryLevelView;
        try {
            typefaceCreate = Typeface.create("sans-serif-medium", 0);
        } catch (Exception unused) {
            typefaceCreate = Typeface.DEFAULT;
        }
        textView.setTypeface(typefaceCreate);
        this.mBatteryLevelView.setTextColor(this.mClockTextColor);
        this.mBatteryLevelView.setText(NumberFormat.getPercentInstance().format(batteryStatus.getLevel() / 100.0f));
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "BatteryLayout", batteryStatus.toString());
        }
    }

    public BatteryLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BatteryLayout(Context context) {
        this(context, null);
    }
}
