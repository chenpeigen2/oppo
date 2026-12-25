package com.oplus.systemui.volume.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.keyguard.AlphaOptimizedImageButton;
import com.oplus.systemui.volume.utils.effect.OplusVolumeSpotLightGate;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplus.systemui.volume.utils.spotlight.OplusVolumeButtonSpotLightHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeSettingsButton extends AlphaOptimizedImageButton {
    public boolean isDefaultVolumeTheme;
    private final OplusVolumeButtonSpotLightHelper spotLight;

    public OplusVolumeSettingsButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.spotLight = new OplusVolumeButtonSpotLightHelper(this);
        this.isDefaultVolumeTheme = true;
        setPadding(0, 0, 0, 0);
        setMinimumWidth(0);
        setMinimumHeight(0);
        setBackground(null);
    }

    public final void applySpotLightPolicy() {
        if (!isAttachedToWindow() || getVisibility() != 0) {
            this.spotLight.releaseDrawable();
            return;
        }
        boolean zIsVolumeSpotLightEnabled = OplusVolumeSpotLightGate.isVolumeSpotLightEnabled(getContext(), this.isDefaultVolumeTheme);
        OplusVolumeButtonSpotLightHelper oplusVolumeButtonSpotLightHelper = this.spotLight;
        if (!zIsVolumeSpotLightEnabled) {
            oplusVolumeButtonSpotLightHelper.releaseDrawable();
            return;
        }
        oplusVolumeButtonSpotLightHelper.ensureDrawable();
        this.spotLight.updateDrawableBounds(getWidth(), getHeight());
        this.spotLight.syncDrawableEnabledFromHost();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        refreshBlurLightEnableState(this.isDefaultVolumeTheme);
        applySpotLightPolicy();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        this.spotLight.releaseDrawable();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isDefaultVolumeTheme) {
            this.spotLight.drawSpotLightEffect(canvas);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.spotLight.updateDrawableBounds(i, i2);
        if (VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            VolumeBlurManager.applySettingsButtonMixColors(this);
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.isDefaultVolumeTheme && this.spotLight.shouldHandleMotionEvent(motionEvent)) {
            this.spotLight.handleMotionEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view != this) {
            return;
        }
        applySpotLightPolicy();
    }

    public final void refreshBlurLightEnableState(boolean z) {
        this.isDefaultVolumeTheme = z;
        if (VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            VolumeBlurManager.applySettingsButtonMixColors(this);
        }
        refreshIconTintForPlatformBlur();
        invalidate();
    }

    public final void refreshIconTintForPlatformBlur() {
        if (this.isDefaultVolumeTheme && VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            setImageTintList(ColorStateList.valueOf(-1));
        }
    }

    public final void refreshSpotLightType() {
        this.spotLight.refreshSpotLightType();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.spotLight.syncDrawableEnabledFromHost();
    }

    public /* synthetic */ OplusVolumeSettingsButton(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusVolumeSettingsButton(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }
}
