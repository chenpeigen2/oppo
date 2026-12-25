package com.oplus.systemui.aod.aodclock.off.clock;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ClockLayout extends FrameLayout {
    public final Context mContext;
    public final DefaultClockView mDefaultClockView;
    public final DialClockView mDialClockView;
    public final int mGlobalClockType;
    public final boolean mIsDefaultTheme;

    public ClockLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod() && AodData.getInstance(context).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
            this.mGlobalClockType = getResources().getInteger(R.integer.aod_clock_theme_type);
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mGlobalClockType, LogUtil.TAG_AOD, "ClockLayout", new StringBuilder("checkTheme: mGlobalClockType is "));
            }
            this.mIsDefaultTheme = this.mGlobalClockType == 0 || AodFeatureOption.isSupportRamLessAod();
            LayoutInflater.from(getContext()).inflate(R.layout.aod_off_clock_style, (ViewGroup) this, true);
            DefaultClockView defaultClockView = (DefaultClockView) findViewById(R.id.aod_default_clock_view);
            this.mDefaultClockView = defaultClockView;
            DialClockView dialClockView = (DialClockView) findViewById(R.id.aod_analog_clock_view);
            this.mDialClockView = dialClockView;
            if (this.mIsDefaultTheme) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "ClockLayout", "ClockLayout init return, isDefaultTheme");
                    return;
                }
                return;
            }
            int i2 = this.mGlobalClockType;
            if (i2 == 1) {
                addGlobalClock(false);
                return;
            }
            if (i2 == 2) {
                addGlobalClock(true);
                return;
            }
            if (i2 != 3) {
                if (LogUtil.getNormalDebug()) {
                    ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mGlobalClockType, LogUtil.TAG_AOD, "ClockLayout", new StringBuilder("initGlobalTheme, invalid mGlobalClockType:"));
                    return;
                }
                return;
            }
            if (dialClockView == null || defaultClockView == null) {
                return;
            }
            defaultClockView.setVisibility(8);
            dialClockView.setVisibility(0);
            boolean z = this.mIsDefaultTheme;
            dialClockView.mClockPosition = 0;
            if (!z) {
                dialClockView.mDrawableHourHand = dialClockView.mContext.getResources().getDrawable(R.drawable.aod_clock_drawable_dial_hour);
                dialClockView.mDrawableMinuteHand = dialClockView.mContext.getResources().getDrawable(R.drawable.aod_clock_drawable_dial_minute);
                dialClockView.mDrawableCenter = dialClockView.mContext.getResources().getDrawable(R.drawable.aod_clock_drawable_dial_radius);
                dialClockView.setBackground(dialClockView.mContext.getResources().getDrawable(R.drawable.aod_clock_drawable_dial_bg));
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "DialClockView", "initClock return, isDefaultTheme");
            }
            dialClockView.invalidate();
        }
    }

    public final void addGlobalClock(boolean z) {
        DialClockView dialClockView = this.mDialClockView;
        if (dialClockView == null || this.mDefaultClockView == null) {
            return;
        }
        dialClockView.setVisibility(8);
        this.mDefaultClockView.setVisibility(0);
        if (z) {
            setBackground(getResources().getDrawable(R.drawable.aod_clock_drawable_horizontal_bg));
        } else {
            setBackground(getResources().getDrawable(R.drawable.aod_clock_drawable_vertical_bg));
        }
        this.mDefaultClockView.updateTime(z, this.mIsDefaultTheme);
    }

    public ClockLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ClockLayout(Context context) {
        this(context, null);
    }
}
