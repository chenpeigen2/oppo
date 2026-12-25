package com.oplus.systemui.qs.base.seek;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.databinding.ObservableField;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.NonNullObservableField;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.util.DeviceUtil;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ClipBrightnessView extends View {
    public static final Companion Companion = new Companion();
    private final NonNullObservableField<Boolean> aboveThreshold;
    private final NonNullObservableField<Boolean> autoMode;
    private Drawable brightnessIcon;
    private final Lazy brightnessIconMode$delegate;
    public float degree;
    private final NonNullObservableField<Boolean> disableTheme;
    private final NonNullObservableField<Unit> iconColorUpdate;
    public final int innerWidth;
    private final NonNullObservableField<Boolean> isGlobalTheme;
    private final NonNullObservableField<Boolean> isHighBrightnessState;
    private final NonNullObservableField<Boolean> nightMode;
    public final int padding;
    private Path path;
    public final String tag;
    private ValueAnimator valueAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static Drawable $r8$lambda$TkrfWazqknhsXOp6wa6KNwhNL30(ClipBrightnessView clipBrightnessView) {
        Drawable drawable = clipBrightnessView.getContext().getDrawable(R.drawable.status_bar_brightness_auto_mode_icon_alphabet);
        if (drawable == null) {
            return null;
        }
        int i = clipBrightnessView.padding;
        drawable.setBounds(i, i, drawable.getIntrinsicWidth() + clipBrightnessView.padding, drawable.getIntrinsicHeight() + clipBrightnessView.padding);
        return drawable;
    }

    public ClipBrightnessView(Context context) {
        super(context);
        this.innerWidth = DeviceUtil.dp2px(((View) this).mContext, 11.0f);
        this.path = new Path();
        this.padding = getResources().getDimensionPixelSize(R.dimen.qs_toggle_view_padding);
        ClipBrightnessView$$ExternalSyntheticLambda0 clipBrightnessView$$ExternalSyntheticLambda0 = new ClipBrightnessView$$ExternalSyntheticLambda0();
        clipBrightnessView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.brightnessIconMode$delegate = LazyKt__LazyJVMKt.lazy(clipBrightnessView$$ExternalSyntheticLambda0);
        this.tag = getClass().getSimpleName();
        NonNullObservableField<Boolean> nonNullObservableField = new NonNullObservableField<>(Boolean.valueOf(QsColorUtil.isGlobalThemeApplied(getContext())), null, false, null, 14, null);
        this.isGlobalTheme = nonNullObservableField;
        NonNullObservableField<Boolean> nonNullObservableField2 = new NonNullObservableField<>(Boolean.valueOf(getResources().getConfiguration().isNightModeActive()), null, false, null, 14, null);
        this.nightMode = nonNullObservableField2;
        Boolean bool = Boolean.FALSE;
        NonNullObservableField<Boolean> nonNullObservableField3 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.disableTheme = nonNullObservableField3;
        NonNullObservableField<Boolean> nonNullObservableField4 = new NonNullObservableField<>(Boolean.valueOf(getInitAutoMode()), null, false, null, 14, null);
        this.autoMode = nonNullObservableField4;
        NonNullObservableField<Boolean> nonNullObservableField5 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.aboveThreshold = nonNullObservableField5;
        NonNullObservableField<Boolean> nonNullObservableField6 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.isHighBrightnessState = nonNullObservableField6;
        ClipBrightnessView$$ExternalSyntheticLambda1 clipBrightnessView$$ExternalSyntheticLambda1 = new ClipBrightnessView$$ExternalSyntheticLambda1();
        clipBrightnessView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.iconColorUpdate = new NonNullObservableField<>(new ObservableField[]{nonNullObservableField, nonNullObservableField2, nonNullObservableField3, nonNullObservableField4, nonNullObservableField5, nonNullObservableField6}, false, clipBrightnessView$$ExternalSyntheticLambda1, 2, null);
        init();
    }

    private final Drawable getBrightnessIconMode() {
        return (Drawable) this.brightnessIconMode$delegate.getValue();
    }

    private final boolean getInitAutoMode() {
        int intForUser = Settings.System.getIntForUser(((View) this).mContext.getContentResolver(), QsSettingsValueProxy.KEY_BRIGHTNESS_MODE, 0, -2);
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, ListPopupWindow$$ExternalSyntheticOutline0.m(intForUser, "getInitAutoMode: autoMode="), null, 8);
        return intForUser != 0;
    }

    public static /* synthetic */ void setIconColorFilter$default(ClipBrightnessView clipBrightnessView, int i) {
        clipBrightnessView.setIconColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public final void disableTheme(boolean z) {
        if (z != this.disableTheme.get().booleanValue()) {
            this.disableTheme.set(Boolean.valueOf(z));
            invalidate();
        }
    }

    public final boolean getAutoMode() {
        return this.autoMode.get().booleanValue();
    }

    public final Drawable getBrightnessIcon() {
        return this.brightnessIcon;
    }

    public final float getDegree() {
        return this.degree;
    }

    public void handleDraw(Canvas canvas) {
        Drawable brightnessIconMode;
        canvas.save();
        boolean zBooleanValue = this.isGlobalTheme.get().booleanValue();
        if (!zBooleanValue && this.autoMode.get().booleanValue()) {
            canvas.clipPath(this.path);
        }
        if (!zBooleanValue) {
            canvas.rotate(this.degree, getMeasuredWidth() / 2, getMeasuredHeight() / 2);
        }
        Drawable drawable = this.brightnessIcon;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        canvas.restore();
        if (zBooleanValue || !this.autoMode.get().booleanValue() || (brightnessIconMode = getBrightnessIconMode()) == null) {
            return;
        }
        brightnessIconMode.draw(canvas);
    }

    public final void init() {
        LogUtil.i$default(LogUtil.TAG_QS, this.tag, "init", null, 8);
        updateIconConfig();
        if (this.brightnessIcon != null) {
            float intrinsicWidth = r0.getIntrinsicWidth() + this.padding;
            float intrinsicHeight = r0.getIntrinsicHeight() + this.padding;
            int i = this.innerWidth;
            float f = i;
            float f2 = i / 2;
            float f3 = (intrinsicWidth - f) - f2;
            float f4 = (intrinsicHeight - f) - f2;
            Path path = new Path();
            path.lineTo(this.padding, intrinsicHeight);
            path.lineTo(intrinsicWidth - this.innerWidth, intrinsicHeight);
            path.lineTo(intrinsicWidth - this.innerWidth, intrinsicHeight - (r2 / 2));
            float f5 = this.innerWidth;
            path.arcTo(f3, f4, f3 + f5, f4 + f5, 90.0f, -90.0f, false);
            path.lineTo(intrinsicWidth, intrinsicHeight - this.innerWidth);
            path.lineTo(intrinsicWidth, this.padding);
            float f6 = this.padding;
            path.lineTo(f6, f6);
            this.path = path;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.iconColorUpdate.attach();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.iconColorUpdate.detach();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        handleDraw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Drawable drawable = this.brightnessIcon;
        if (drawable == null) {
            super.onMeasure(i, i2);
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Drawable brightnessIconMode = getBrightnessIconMode();
        if (brightnessIconMode != null) {
            int intrinsicWidth2 = brightnessIconMode.getIntrinsicWidth();
            if (intrinsicWidth < intrinsicWidth2) {
                intrinsicWidth = intrinsicWidth2;
            }
            int intrinsicHeight2 = brightnessIconMode.getIntrinsicHeight();
            if (intrinsicHeight < intrinsicHeight2) {
                intrinsicHeight = intrinsicHeight2;
            }
        }
        int i3 = this.padding;
        setMeasuredDimension((i3 * 2) + intrinsicWidth, (i3 * 2) + intrinsicHeight);
    }

    public final void setAutoMode(boolean z) {
        this.autoMode.set(Boolean.valueOf(z));
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        postInvalidate();
    }

    public final void setBrightnessIcon(Drawable drawable) {
        this.brightnessIcon = drawable;
    }

    public final void setIconColorFilter(int i, PorterDuff.Mode mode) {
        Drawable drawable = this.brightnessIcon;
        if (drawable != null) {
            drawable.clearColorFilter();
        }
        Drawable brightnessIconMode = getBrightnessIconMode();
        if (brightnessIconMode != null) {
            brightnessIconMode.clearColorFilter();
        }
        Drawable drawable2 = this.brightnessIcon;
        if (drawable2 != null) {
            drawable2.setColorFilter(i, mode);
        }
        Drawable brightnessIconMode2 = getBrightnessIconMode();
        if (brightnessIconMode2 != null) {
            brightnessIconMode2.setColorFilter(i, mode);
        }
    }

    public final void updateHighBrightnessState(boolean z) {
        this.isHighBrightnessState.set(Boolean.valueOf(z));
    }

    public void updateIconColor() {
        String str = this.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            FlavorTwoFeatureOption.INSTANCE.getClass();
            AodClockLayout$3$$ExternalSyntheticOutline0.m("updateIconColor isSupportPacMan:", "SystemUi--QuickSettings", sbM16m, FlavorTwoFeatureOption.sIsSupportPacMan);
        }
        boolean zBooleanValue = this.autoMode.get().booleanValue();
        boolean zBooleanValue2 = this.aboveThreshold.get().booleanValue();
        boolean zBooleanValue3 = this.nightMode.get().booleanValue();
        String str2 = this.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
            sbM16m2.append("setIconDrawable autoMode: " + this.autoMode);
            Log.d("SystemUi--QuickSettings", sbM16m2.toString());
        }
        Drawable drawable = getContext().getDrawable((this.isGlobalTheme.get().booleanValue() || !this.autoMode.get().booleanValue()) ? (this.isGlobalTheme.get().booleanValue() && this.autoMode.get().booleanValue()) ? this.disableTheme.get().booleanValue() ? R.drawable.qs_brightness_icon_auto_no_theme : R.drawable.status_bar_qs_brightness_icon_auto : this.disableTheme.get().booleanValue() ? R.drawable.qs_brightness_icon_no_theme : R.drawable.status_bar_qs_brightness_icon : R.drawable.status_bar_brightness_auto_mode_icon_sun);
        if (drawable != null) {
            int i = this.padding;
            drawable.setBounds(new Rect(i, i, drawable.getIntrinsicWidth() + this.padding, drawable.getIntrinsicHeight() + this.padding));
        } else {
            drawable = null;
        }
        this.brightnessIcon = drawable;
        if (FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported() && this.isHighBrightnessState.get().booleanValue()) {
            setIconColorFilter$default(this, ((View) this).mContext.getColor(R.color.status_bar_brightness_high_power_consumption));
            return;
        }
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.sIsSupportPacMan) {
            setIconColorFilter(((View) this).mContext.getColor(zBooleanValue3 ? R.color.op_pm_turquoise : R.color.op_pm_tint_color), PorterDuff.Mode.SRC_ATOP);
            return;
        }
        if (this.isGlobalTheme.get().booleanValue()) {
            Drawable drawable2 = this.brightnessIcon;
            if (drawable2 != null) {
                drawable2.clearColorFilter();
            }
            Drawable brightnessIconMode = getBrightnessIconMode();
            if (brightnessIconMode != null) {
                brightnessIconMode.clearColorFilter();
                return;
            }
            return;
        }
        if (zBooleanValue) {
            setIconColorFilter$default(this, QsColorUtil.BRIGHTNESS_ICON_COLOR);
            return;
        }
        if (!zBooleanValue2) {
            if (ScrimUtil.isWallpaperBlurDisable() && QsColorUtil.isLowGaussianLevelColor(getContext(), this.disableTheme.get().booleanValue())) {
                setIconColorFilter$default(this, QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR);
                return;
            } else {
                if (!ScrimUtil.isLowGaussianLevel(getContext(), false) || QsColorUtil.INSTANCE.getEnableSeparateNotificationAndQS() || zBooleanValue3) {
                    setIconColorFilter$default(this, QsColorUtil.ICON_VOLUME_MEDIA_MUTE_WHITE_COLOR);
                    return;
                }
                return;
            }
        }
        String str3 = this.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m3 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
            sbM16m3.append("should use light color autoMode:" + this.autoMode);
            Log.d("SystemUi--QuickSettings", sbM16m3.toString());
        }
        setIconColorFilter$default(this, QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR);
    }

    public final void updateIconColorWidthMarginBottom(int i) {
        this.aboveThreshold.set(Boolean.valueOf(i >= 20));
    }

    public final void updateIconConfig() {
        this.nightMode.set(Boolean.valueOf(getResources().getConfiguration().isNightModeActive()));
        this.isGlobalTheme.set(Boolean.valueOf(QsColorUtil.isGlobalThemeApplied(getContext())));
    }

    public final void updateRotation(float f) {
        this.degree = f;
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        postInvalidate();
    }

    public final void updateRotationAnimation(float f, float f2, int i) {
        updateIconColorWidthMarginBottom(i);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.degree, f);
        this.valueAnimator = valueAnimatorOfFloat;
        if (f2 > 16.0f) {
            f2 -= 16.0f;
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration((long) f2);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ClipBrightnessView$updateRotationAnimation$1$1 clipBrightnessView$updateRotationAnimation$1$1 = new ClipBrightnessView$updateRotationAnimation$1$1();
            clipBrightnessView$updateRotationAnimation$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(clipBrightnessView$updateRotationAnimation$1$1);
            valueAnimatorOfFloat.start();
        }
    }

    public void updateRotation(float f, int i) {
        updateIconColorWidthMarginBottom(i);
        updateRotation(f);
    }

    public ClipBrightnessView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.innerWidth = DeviceUtil.dp2px(((View) this).mContext, 11.0f);
        this.path = new Path();
        this.padding = getResources().getDimensionPixelSize(R.dimen.qs_toggle_view_padding);
        ClipBrightnessView$$ExternalSyntheticLambda0 clipBrightnessView$$ExternalSyntheticLambda0 = new ClipBrightnessView$$ExternalSyntheticLambda0();
        clipBrightnessView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.brightnessIconMode$delegate = LazyKt__LazyJVMKt.lazy(clipBrightnessView$$ExternalSyntheticLambda0);
        this.tag = getClass().getSimpleName();
        NonNullObservableField<Boolean> nonNullObservableField = new NonNullObservableField<>(Boolean.valueOf(QsColorUtil.isGlobalThemeApplied(getContext())), null, false, null, 14, null);
        this.isGlobalTheme = nonNullObservableField;
        NonNullObservableField<Boolean> nonNullObservableField2 = new NonNullObservableField<>(Boolean.valueOf(getResources().getConfiguration().isNightModeActive()), null, false, null, 14, null);
        this.nightMode = nonNullObservableField2;
        Boolean bool = Boolean.FALSE;
        NonNullObservableField<Boolean> nonNullObservableField3 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.disableTheme = nonNullObservableField3;
        NonNullObservableField<Boolean> nonNullObservableField4 = new NonNullObservableField<>(Boolean.valueOf(getInitAutoMode()), null, false, null, 14, null);
        this.autoMode = nonNullObservableField4;
        NonNullObservableField<Boolean> nonNullObservableField5 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.aboveThreshold = nonNullObservableField5;
        NonNullObservableField<Boolean> nonNullObservableField6 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.isHighBrightnessState = nonNullObservableField6;
        ClipBrightnessView$$ExternalSyntheticLambda1 clipBrightnessView$$ExternalSyntheticLambda1 = new ClipBrightnessView$$ExternalSyntheticLambda1();
        clipBrightnessView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.iconColorUpdate = new NonNullObservableField<>(new ObservableField[]{nonNullObservableField, nonNullObservableField2, nonNullObservableField3, nonNullObservableField4, nonNullObservableField5, nonNullObservableField6}, false, clipBrightnessView$$ExternalSyntheticLambda1, 2, null);
        init();
    }

    public ClipBrightnessView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.innerWidth = DeviceUtil.dp2px(((View) this).mContext, 11.0f);
        this.path = new Path();
        this.padding = getResources().getDimensionPixelSize(R.dimen.qs_toggle_view_padding);
        ClipBrightnessView$$ExternalSyntheticLambda0 clipBrightnessView$$ExternalSyntheticLambda0 = new ClipBrightnessView$$ExternalSyntheticLambda0();
        clipBrightnessView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.brightnessIconMode$delegate = LazyKt__LazyJVMKt.lazy(clipBrightnessView$$ExternalSyntheticLambda0);
        this.tag = getClass().getSimpleName();
        NonNullObservableField<Boolean> nonNullObservableField = new NonNullObservableField<>(Boolean.valueOf(QsColorUtil.isGlobalThemeApplied(getContext())), null, false, null, 14, null);
        this.isGlobalTheme = nonNullObservableField;
        NonNullObservableField<Boolean> nonNullObservableField2 = new NonNullObservableField<>(Boolean.valueOf(getResources().getConfiguration().isNightModeActive()), null, false, null, 14, null);
        this.nightMode = nonNullObservableField2;
        Boolean bool = Boolean.FALSE;
        NonNullObservableField<Boolean> nonNullObservableField3 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.disableTheme = nonNullObservableField3;
        NonNullObservableField<Boolean> nonNullObservableField4 = new NonNullObservableField<>(Boolean.valueOf(getInitAutoMode()), null, false, null, 14, null);
        this.autoMode = nonNullObservableField4;
        NonNullObservableField<Boolean> nonNullObservableField5 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.aboveThreshold = nonNullObservableField5;
        NonNullObservableField<Boolean> nonNullObservableField6 = new NonNullObservableField<>(bool, null, false, null, 14, null);
        this.isHighBrightnessState = nonNullObservableField6;
        ClipBrightnessView$$ExternalSyntheticLambda1 clipBrightnessView$$ExternalSyntheticLambda1 = new ClipBrightnessView$$ExternalSyntheticLambda1();
        clipBrightnessView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.iconColorUpdate = new NonNullObservableField<>(new ObservableField[]{nonNullObservableField, nonNullObservableField2, nonNullObservableField3, nonNullObservableField4, nonNullObservableField5, nonNullObservableField6}, false, clipBrightnessView$$ExternalSyntheticLambda1, 2, null);
        init();
    }
}
