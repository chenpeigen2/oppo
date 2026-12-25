package com.oplus.deviceplugin.sdk.ui.view.progressbar;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.oplus.deviceplugin.sdk.entity.BatteryInfo;
import com.oplus.deviceplugin.sdk.ui.view.battery.CustomLightningView;
import com.oplus.deviceplugin.sdk.utils.AnimatorHelper;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BatteryCircularProgressLayout extends ConstraintLayout {
    public boolean a;
    public final Context b;
    public final BatteryCircularProgressBar c;
    public final ImageView d;
    public final CustomLightningView e;
    public final ImageView f;
    public int g;
    public ValueAnimator h;
    public ValueAnimator i;
    public ValueAnimator j;
    public AnimatorSet k;
    public AnimatorSet l;
    public AnimatorSet m;
    public boolean n;
    public Integer o;
    public Integer p;
    public Integer q;
    public Integer r;
    public int s;
    public BatteryInfo t;

    public BatteryCircularProgressLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = context;
        this.n = PlatformUtils.isGlobalThemeApplied(context.getResources());
        this.o = 0;
        this.p = 0;
        this.q = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING, 1.0f);
        this.r = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING_UNDER, 1.0f);
        View.inflate(context, R.layout.layout_battery_circular, this);
        setClipChildren(false);
        setClipToPadding(false);
        this.c = (BatteryCircularProgressBar) findViewById(R.id.battery_progress);
        ImageView imageView = (ImageView) findViewById(R.id.battery_background);
        this.d = imageView;
        imageView.setVisibility(8);
        this.e = (CustomLightningView) findViewById(R.id.charging_image);
        this.f = (ImageView) findViewById(R.id.device_image);
        this.o = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
        this.p = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UN, 1.0f);
    }

    private final void setIsCharging(boolean z) throws Resources.NotFoundException {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3 = this.l;
        if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = this.l) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet4 = this.m;
        if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = this.m) != null) {
            animatorSet.cancel();
        }
        if (this.a == z) {
            PluginLog.INSTANCE.d("BatteryCircularProgressLayout", "setIsCharging: isCharging is same as charging, " + z + ", return");
            return;
        }
        PluginLog.INSTANCE.d("BatteryCircularProgressLayout", "setIsCharging: charging=" + z);
        this.a = z;
        this.c.setIsCharge(z);
        setProgressBarColor(this.c.getProgress());
        if (z) {
            AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
            ValueAnimator showChargingScaleAnimation = animatorHelper.getShowChargingScaleAnimation(new q(this), new r(this));
            ValueAnimator showChargingAlphaAnimation = animatorHelper.getShowChargingAlphaAnimation(new m(this), new n(this));
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.playTogether(showChargingScaleAnimation, showChargingAlphaAnimation);
            animatorSet5.start();
            this.l = animatorSet5;
            return;
        }
        AnimatorHelper animatorHelper2 = AnimatorHelper.INSTANCE;
        ValueAnimator hideChargingScaleAnimator = animatorHelper2.getHideChargingScaleAnimator(new s(this), new t(this));
        ValueAnimator hideChargingAlphaAnimator = animatorHelper2.getHideChargingAlphaAnimator(new o(this), new p(this));
        AnimatorSet animatorSet6 = new AnimatorSet();
        animatorSet6.playTogether(hideChargingScaleAnimator, hideChargingAlphaAnimator);
        animatorSet6.start();
        this.m = animatorSet6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProgressBarColor(int i) throws Resources.NotFoundException {
        int color;
        Integer num;
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        this.n = zIsGlobalThemeApplied;
        PluginLog.INSTANCE.i("BatteryCircularProgressLayout", "setProgressBarColor isGlobalTheme = " + zIsGlobalThemeApplied);
        this.s = i;
        this.c.setProgressBarColor((!this.n || (num = this.q) == null) ? PluginUtils.getProgressColor(getContext(), i, this.a) : num.intValue());
        BatteryCircularProgressBar batteryCircularProgressBar = this.c;
        if (this.n) {
            Integer num2 = this.r;
            color = num2 != null ? num2.intValue() : PluginUtils.getProgressColor(getContext(), i, this.a);
        } else {
            color = getResources().getColor(R.color.circle_progress_bar_track_color, null);
        }
        batteryCircularProgressBar.setProgressBarTrackColor(color);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0086 A[PHI: r11
  0x0086: PHI (r11v5 java.lang.Integer) = (r11v4 java.lang.Integer), (r11v16 java.lang.Integer) binds: [B:12:0x0084, B:9:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r10, int r11) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            android.widget.ImageView r0 = r9.f
            r1 = 0
            r0.setColorFilter(r1)
            android.content.Context r0 = r9.b
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r10)
            if (r0 == 0) goto Lbe
            com.oplus.deviceplugin.sdk.utils.PluginLog r2 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            boolean r3 = r9.c()
            java.lang.Integer r4 = r9.o
            java.lang.Integer r5 = r9.p
            java.lang.String r6 = " deviceState = "
            java.lang.String r7 = "  systemUIColor "
            java.lang.String r8 = "setDeviceIconTheme: isDarkMode="
            java.lang.StringBuilder r3 = com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r8, r11, r6, r7, r3)
            r3.append(r4)
            java.lang.String r4 = "    unUsableUIColor "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "BatteryCircularProgressLayout"
            r2.d(r4, r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r5 = " "
            r6 = 2
            if (r11 == r6) goto L64
            r6 = 3
            if (r11 == r6) goto L64
            java.lang.String r11 = "status_bar_qs_tile_icon_color_active"
            java.lang.Integer r11 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.getSystemUIColor(r11, r3)
            r9.o = r11
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "setDeviceIconTheme systemUIColor "
            r3.<init>(r6)
            r3.append(r11)
            r3.append(r5)
            java.lang.String r11 = r3.toString()
            r2.d(r4, r11)
            java.lang.Integer r11 = r9.o
            if (r11 == 0) goto L91
            goto L86
        L64:
            java.lang.String r11 = "status_bar_qs_tile_icon_color_inactive"
            java.lang.Integer r11 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.getSystemUIColor(r11, r3)
            r9.p = r11
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "setDeviceIconTheme unUsableUIColor "
            r3.<init>(r6)
            r3.append(r11)
            r3.append(r5)
            java.lang.String r11 = r3.toString()
            r2.d(r4, r11)
            java.lang.Integer r11 = r9.p
            if (r11 == 0) goto L91
        L86:
            int r11 = r11.intValue()
            android.widget.ImageView r3 = r9.f
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.setColorFilter(r11, r5)
        L91:
            boolean r11 = r9.c()
            if (r11 == 0) goto La2
            java.lang.String r11 = "setDeviceIconTheme isDarkMode "
            r2.d(r4, r11)
            android.widget.ImageView r11 = r9.f
            r11.setColorFilter(r1)
        La2:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r1 = "setDeviceIconTheme  colorFilter it "
            r11.<init>(r1)
            r11.append(r0)
            java.lang.String r1 = "  "
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            r2.d(r4, r11)
            android.widget.ImageView r11 = r9.f
            r11.setImageDrawable(r0)
        Lbe:
            r9.g = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout.a(int, int):void");
    }

    public final void a$2() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3;
        ValueAnimator valueAnimator4 = this.i;
        if (valueAnimator4 != null && valueAnimator4.isRunning() && (valueAnimator3 = this.i) != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator5 = this.h;
        if (valueAnimator5 != null && valueAnimator5.isRunning() && (valueAnimator2 = this.h) != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator6 = this.j;
        if (valueAnimator6 == null || !valueAnimator6.isRunning() || (valueAnimator = this.j) == null) {
            return;
        }
        valueAnimator.cancel();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ad, code lost:
    
        if (r6.n != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b2, code lost:
    
        if (r6.n != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        a(r7, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b8, code lost:
    
        setDeviceIcon(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006d A[PHI: r8
  0x006d: PHI (r8v3 java.lang.Integer) = (r8v2 java.lang.Integer), (r8v12 java.lang.Integer) binds: [B:15:0x006b, B:12:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r7, int r8) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            boolean r0 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.isGlobalThemeApplied(r0)
            r6.n = r0
            com.oplus.deviceplugin.sdk.utils.PluginLog r1 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "setDeviceIconWithAnimationTheme isGlobalTheme "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = "  "
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "BatteryCircularProgressLayout"
            r1.d(r3, r2)
            int r2 = r6.g
            if (r2 == r7) goto Lb0
            if (r2 == 0) goto Lab
            android.content.Context r2 = r6.getContext()
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r7)
            if (r2 == 0) goto La8
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "setDeviceIconWithAnimationTheme deviceState "
            r4.<init>(r5)
            r4.append(r8)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r1.d(r3, r4)
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 2
            if (r8 == r5) goto L62
            r5 = 3
            if (r8 == r5) goto L62
            java.lang.String r8 = "status_bar_qs_tile_icon_color_active"
            java.lang.Integer r8 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.getSystemUIColor(r8, r4)
            r6.o = r8
            if (r8 == 0) goto L78
            goto L6d
        L62:
            java.lang.String r8 = "status_bar_qs_tile_icon_color_inactive"
            java.lang.Integer r8 = com.oplus.deviceplugin.sdk.utils.PlatformUtils.getSystemUIColor(r8, r4)
            r6.p = r8
            if (r8 == 0) goto L78
        L6d:
            int r8 = r8.intValue()
            android.widget.ImageView r4 = r6.f
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.SRC_IN
            r4.setColorFilter(r8, r5)
        L78:
            boolean r8 = r6.c()
            if (r8 == 0) goto L8a
            java.lang.String r8 = "setDeviceIconWithAnimationTheme isDarkMode "
            r1.d(r3, r8)
            android.widget.ImageView r8 = r6.f
            r4 = 0
            r8.setColorFilter(r4)
        L8a:
            android.widget.ImageView r8 = r6.f
            android.graphics.ColorFilter r8 = r8.getColorFilter()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "setDeviceIconWithAnimationTheme colorFilter "
            r4.<init>(r5)
            r4.append(r8)
            r4.append(r0)
            java.lang.String r8 = r4.toString()
            r1.d(r3, r8)
            r6.a(r2)
        La8:
            r6.g = r7
            return
        Lab:
            boolean r0 = r6.n
            if (r0 == 0) goto Lb8
            goto Lb4
        Lb0:
            boolean r0 = r6.n
            if (r0 == 0) goto Lb8
        Lb4:
            r6.a(r7, r8)
            return
        Lb8:
            r6.setDeviceIcon(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.view.progressbar.BatteryCircularProgressLayout.b(int, int):void");
    }

    public final void b$1() throws Resources.NotFoundException {
        this.c.setProgress(0);
        if (this.c.getVisibility() == 0) {
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                a$2();
                ValueAnimator hideProgressAnimator = AnimatorHelper.INSTANCE.getHideProgressAnimator(new f(this), new g(this));
                hideProgressAnimator.start();
                this.i = hideProgressAnimator;
                setIsCharging(false);
            }
        }
    }

    public final boolean c() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final void d() throws Resources.NotFoundException {
        this.q = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING, 1.0f);
        this.n = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        this.r = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING_UNDER, 1.0f);
        this.e.a();
        BatteryInfo batteryInfo = this.t;
        if (batteryInfo != null) {
            setIsCharging(batteryInfo.getCharge());
            BatteryInfo batteryInfo2 = this.t;
            if (batteryInfo2 != null) {
                int value = batteryInfo2.getValue();
                BatteryInfo batteryInfo3 = this.t;
                if (batteryInfo3 != null) {
                    a(value, batteryInfo3.getCharge());
                }
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Integer num;
        super.onConfigurationChanged(configuration);
        boolean zIsGlobalThemeApplied = PlatformUtils.isGlobalThemeApplied(getContext().getResources());
        this.n = zIsGlobalThemeApplied;
        if (zIsGlobalThemeApplied) {
            this.p = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_UN, 1.0f);
            this.o = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID, 1.0f);
            this.q = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING, 1.0f);
            this.r = PlatformUtils.getSystemUIColor(PlatformUtils.COLORS_ID_CHARGING_UNDER, 1.0f);
        }
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("BatteryCircularProgressLayout", "onConfigurationChanged isGlobalTheme " + this.n);
        if (configuration != null) {
            if ((configuration.uiMode & 48) == 32) {
                this.c.setProgressBarColor(PluginUtils.getProgressColor(getContext(), this.s, this.a));
                return;
            }
            boolean z = this.n;
            if (z) {
                pluginLog.i("BatteryCircularProgressLayout", "setProgressThemeBarColor isGlobalTheme = " + z);
                this.c.setProgressBarColor((!this.n || (num = this.q) == null) ? getResources().getColor(R.color.status_qs_device_charging_image_color, null) : num.intValue());
            }
        }
    }

    public final void setDeviceIcon(int i) {
        Drawable drawable = this.b.getDrawable(i);
        if (drawable != null) {
            this.f.setColorFilter((ColorFilter) null);
            this.f.setAlpha(1.0f);
            this.f.setImageDrawable(drawable);
        }
        this.g = i;
    }

    public final void setDeviceIconWithAnimation(int i) {
        int i2 = this.g;
        if (i2 == i || i2 == 0) {
            setDeviceIcon(i);
            return;
        }
        Drawable drawable = getContext().getDrawable(i);
        if (drawable != null) {
            a(drawable);
        }
        this.g = i;
    }

    public BatteryCircularProgressLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public BatteryCircularProgressLayout(Context context) {
        this(context, null, 0, 6, null);
    }

    public /* synthetic */ BatteryCircularProgressLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void a(BatteryInfo batteryInfo) throws Resources.NotFoundException {
        this.t = batteryInfo;
        setIsCharging(batteryInfo.getCharge());
        a(batteryInfo.getValue(), batteryInfo.getCharge());
    }

    public final void a(Drawable drawable) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.k;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.k) != null) {
            animatorSet.cancel();
        }
        AnimatorHelper animatorHelper = AnimatorHelper.INSTANCE;
        ValueAnimator switchHideDrawableScaleAnimator = animatorHelper.getSwitchHideDrawableScaleAnimator(new C1948e(this));
        ValueAnimator switchHideDrawableAlphaAnimator = animatorHelper.getSwitchHideDrawableAlphaAnimator(new C1947d(this));
        ValueAnimator switchShowDrawableScaleAnimator = animatorHelper.getSwitchShowDrawableScaleAnimator(new C1946c(this));
        ValueAnimator switchShowDrawableAlphaAnimator = animatorHelper.getSwitchShowDrawableAlphaAnimator(new C1944a(this, drawable), new C1945b(this));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(switchHideDrawableScaleAnimator, switchHideDrawableAlphaAnimator, switchShowDrawableScaleAnimator, switchShowDrawableAlphaAnimator);
        animatorSet3.start();
        this.k = animatorSet3;
    }

    public final void a(int i, boolean z) throws Resources.NotFoundException {
        a$2();
        if (i == this.c.getProgress() && this.c.getVisibility() == 0) {
            PluginLog.INSTANCE.d("BatteryCircularProgressLayout", "setProgress: progress is same as getProgress, return");
            this.a = z;
            setProgressBarColor(i);
            this.c.setProgress(i);
            return;
        }
        PluginLog.INSTANCE.d("BatteryCircularProgressLayout", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, this.c.getProgress(), "setProgress: finalShowProgress=", ", getProgress="));
        setProgressBarColor(i);
        if (this.c.getProgress() <= 0) {
            a$2();
            ValueAnimator showProgressAnimation = AnimatorHelper.INSTANCE.getShowProgressAnimation(i, new h(this), new i(this), new j(this, i));
            showProgressAnimation.start();
            this.h = showProgressAnimation;
            return;
        }
        a$2();
        ValueAnimator switchProgressAnimation = AnimatorHelper.INSTANCE.getSwitchProgressAnimation(this.c.getProgress(), i, new k(this), new l(this, i));
        switchProgressAnimation.start();
        this.j = switchProgressAnimation;
    }
}
