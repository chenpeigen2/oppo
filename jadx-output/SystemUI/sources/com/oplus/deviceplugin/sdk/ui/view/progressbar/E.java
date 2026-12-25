package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.entity.BatteryInfo;
import com.oplus.deviceplugin.sdk.ui.view.battery.LeftHeadsetView;
import com.oplus.deviceplugin.sdk.ui.view.battery.RightHeadsetView;
import com.oplus.deviceplugin.sdk.utils.AnimatorHelper;
import com.oplus.deviceplugin.sdk.utils.DisplayUtils;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class E extends FrameLayout {
    public final Context a;
    public final LeftHeadsetView b;
    public final RightHeadsetView c;
    public final AppCompatTextView d;
    public final ImageView e;
    public final ProgressBar f;
    public View g;
    public AnimatorSet h;
    public ValueAnimator i;
    public com.oplus.deviceplugin.sdk.ui.view.battery.a j;
    public BatteryInfo k;

    public E(Context context) {
        super(context, null, 0);
        this.a = context;
        this.j = com.oplus.deviceplugin.sdk.ui.view.battery.a.e;
        View.inflate(context, R.layout.single_horizontal_layout, this);
        this.b = (LeftHeadsetView) findViewById(R.id.left_headset_icon);
        this.c = (RightHeadsetView) findViewById(R.id.right_headset_icon);
        ImageView imageView = (ImageView) findViewById(R.id.iv_charge);
        this.e = imageView;
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.battery_text);
        this.d = appCompatTextView;
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.low_battery_progress);
        this.f = progressBar;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            throw null;
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = DisplayUtils.lockDpi(6.0f, context);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = DisplayUtils.lockDpi(12.0f, context);
        layoutParams2.setMarginStart(DisplayUtils.lockDpi(2.0f, context));
        imageView.setLayoutParams(layoutParams2);
        appCompatTextView.setTextSize(0, DisplayUtils.lockDpi(10.0f, context));
        ViewGroup.LayoutParams layoutParams3 = progressBar.getLayoutParams();
        if (layoutParams3 == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            throw null;
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).width = DisplayUtils.lockDpi(6.0f, context);
        ((ViewGroup.MarginLayoutParams) layoutParams4).height = DisplayUtils.lockDpi(12.0f, context);
        layoutParams4.setMarginStart(DisplayUtils.lockDpi(2.0f, context));
        progressBar.setLayoutParams(layoutParams4);
        PluginLog.INSTANCE.i("SingleBatteryHorizontalProgressLayout", "init");
    }

    private final void setBatteryText(int i) {
        String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        this.d.setText(str);
        this.d.setVisibility(0);
        PluginLog.INSTANCE.d("SingleBatteryHorizontalProgressLayout", "setBatteryText: batteryStr=".concat(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.oplus.deviceplugin.sdk.entity.BatteryInfo r10) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.view.progressbar.E.a(com.oplus.deviceplugin.sdk.entity.BatteryInfo):void");
    }

    public final void a$2() {
        ColorStateList colorStateListValueOf;
        Integer systemUIColor;
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        boolean zIsDarkMode = PlatformUtils.isDarkMode(getContext());
        if (!zIsGlobalThemeApplied || zIsDarkMode || (systemUIColor = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING, 1.0f)) == null) {
            colorStateListValueOf = null;
            this.e.setColorFilter((ColorFilter) null);
        } else {
            colorStateListValueOf = ColorStateList.valueOf(systemUIColor.intValue());
            this.e.setColorFilter(systemUIColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
        this.f.setProgressTintList(colorStateListValueOf);
        this.f.setForegroundTintList(colorStateListValueOf);
    }

    public final void b() {
        ValueAnimator valueAnimator;
        AnimatorSet animatorSet;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("SingleBatteryHorizontalProgressLayout", "setLayoutInvisible");
        if (getVisibility() == 0) {
            pluginLog.i("SingleBatteryHorizontalProgressLayout", "playLayoutHideAnimation");
            AnimatorSet animatorSet2 = this.h;
            if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.h) != null) {
                animatorSet.cancel();
            }
            ValueAnimator valueAnimator2 = this.i;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.i) != null) {
                valueAnimator.cancel();
            }
            ValueAnimator hideHorizontalProgressAnimator = AnimatorHelper.INSTANCE.getHideHorizontalProgressAnimator(new x(this), new y(this));
            hideHorizontalProgressAnimator.start();
            this.i = hideHorizontalProgressAnimator;
        }
    }

    public final void a(boolean z) {
        int iLockDpi = z ? DisplayUtils.lockDpi(2.0f, this.a) : 0;
        AppCompatTextView appCompatTextView = this.d;
        ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
        if (layoutParams == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(iLockDpi);
        appCompatTextView.setLayoutParams(layoutParams2);
    }
}
