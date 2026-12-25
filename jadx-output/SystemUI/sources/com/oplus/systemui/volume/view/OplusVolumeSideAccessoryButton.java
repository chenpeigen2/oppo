package com.oplus.systemui.volume.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.log.table.TableChange;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.anim.SimpleColorFilter;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.value.EffectiveValueCallback;
import com.oplus.systemui.volume.utils.effect.OplusVolumeSpotLightGate;
import com.oplus.systemui.volume.utils.material.VolumeBlurManager;
import com.oplus.systemui.volume.utils.spotlight.OplusVolumeButtonSpotLightHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeSideAccessoryButton extends FrameLayout {
    private Function1 blurReadyCallback;
    public boolean isDefaultVolumeTheme;
    private final OplusVolumeButtonSpotLightHelper spotLight;
    public static final Companion Companion = new Companion();
    public static final int BLUR_ON_ICON_COLOR = Color.parseColor("#E6FFFFFF");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public /* synthetic */ OplusVolumeSideAccessoryButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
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

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.isDefaultVolumeTheme) {
            this.spotLight.drawSpotLightEffect(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.isDefaultVolumeTheme) {
            this.spotLight.handleMotionEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void notifyBlurReadyIfNeeded() {
        Function1 function1;
        if (isAttachedToWindow() && getVisibility() == 0) {
            if (!isLaidOut() || isLayoutRequested()) {
                OplusVolumeSideAccessoryButton$notifyBlurReadyIfNeeded$$inlined$doOnLayout$1 oplusVolumeSideAccessoryButton$notifyBlurReadyIfNeeded$$inlined$doOnLayout$1 = new OplusVolumeSideAccessoryButton$notifyBlurReadyIfNeeded$$inlined$doOnLayout$1();
                oplusVolumeSideAccessoryButton$notifyBlurReadyIfNeeded$$inlined$doOnLayout$1.this$0 = this;
                VarHandle.storeStoreFence();
                addOnLayoutChangeListener(oplusVolumeSideAccessoryButton$notifyBlurReadyIfNeeded$$inlined$doOnLayout$1);
                return;
            }
            if (!isAttachedToWindow() || !isShown() || getWidth() <= 0 || getHeight() <= 0 || (function1 = this.blurReadyCallback) == null) {
                return;
            }
            function1.invoke(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        refreshBlurLightEnableState(this.isDefaultVolumeTheme);
        applySpotLightPolicy();
        notifyBlurReadyIfNeeded();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.spotLight.releaseDrawable();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.spotLight.updateDrawableBounds(i, i2);
        if (VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            VolumeBlurManager.applyVolumeBarPanelBottomAmount(this, VolumeBlurManager.getVolumeBarPanelBottomAmount(), false);
        }
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (i3 <= 0 || i4 <= 0) {
            notifyBlurReadyIfNeeded();
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        refreshIconTintForPlatformBlur();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view != this) {
            return;
        }
        applySpotLightPolicy();
        if (i == 0) {
            notifyBlurReadyIfNeeded();
        }
    }

    public final void refreshBlurLightEnableState(boolean z) {
        this.isDefaultVolumeTheme = z;
        if (VolumeBlurManager.isVolumePlatformBlurEnabled(getContext())) {
            VolumeBlurManager.applyVolumeBarPanelBottomAmount(this, VolumeBlurManager.getVolumeBarPanelBottomAmount(), false);
        }
        VolumeBlurManager.syncSideAccessoryElevationAndOutline(this, z, getResources().getDimension(R.dimen.volume_vertical_button_radius));
        refreshIconTintForPlatformBlur();
        invalidate();
    }

    public final void refreshIconTintForPlatformBlur() {
        boolean z = this.isDefaultVolumeTheme && VolumeBlurManager.isVolumePlatformBlurEnabled(getContext()) && VolumeBlurManager.hasPlatformBlurScreenshot(getBackground());
        ColorStateList colorStateListValueOf = z ? ColorStateList.valueOf(BLUR_ON_ICON_COLOR) : null;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof EffectiveAnimationView) {
                ((EffectiveAnimationView) childAt).effectiveDrawable.addValueCallback(new KeyPath(TableChange.IS_INITIAL_PREFIX), EffectiveAnimationProperty.COLOR_FILTER, z ? new EffectiveValueCallback(new SimpleColorFilter(BLUR_ON_ICON_COLOR)) : null);
            } else if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageTintList(colorStateListValueOf);
            }
        }
    }

    public final void setBlurReadyListener(Function1 function1) {
        this.blurReadyCallback = function1;
        notifyBlurReadyIfNeeded();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.spotLight.syncDrawableEnabledFromHost();
    }

    public OplusVolumeSideAccessoryButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusVolumeSideAccessoryButton(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusVolumeSideAccessoryButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.spotLight = new OplusVolumeButtonSpotLightHelper(this);
        this.isDefaultVolumeTheme = true;
    }
}
