package com.oplus.systemui.flashlight.effect;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.flashlight.colortemerature.FlashlightLiteEffectColorOverlayHelper;
import com.oplus.systemui.flashlight.feature.FlashlightThreeFlashFeature;
import com.oplus.systemui.qs.detail.flashlight.FlashlightSwipeGeometryHelper;
import com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightThreeFlashLiteEffectView extends OplusFlashlightLiteEffectView {
    public float baseImageAlpha;
    public float coolOverlayAlpha;
    private final ImageView coolOverlayView;
    public int lastColorTemperatureValue;
    public float warmOverlayAlpha;
    private final ImageView warmOverlayView;

    public FlashlightThreeFlashLiteEffectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ImageView imageViewCreateLayerImageView = createLayerImageView();
        this.warmOverlayView = imageViewCreateLayerImageView;
        ImageView imageViewCreateLayerImageView2 = createLayerImageView();
        this.coolOverlayView = imageViewCreateLayerImageView2;
        this.baseImageAlpha = 1.0f;
        this.lastColorTemperatureValue = 10;
        addView(imageViewCreateLayerImageView, new FrameLayout.LayoutParams(-1, -1));
        addView(imageViewCreateLayerImageView2, new FrameLayout.LayoutParams(-1, -1));
        configureColorOverlays(false);
    }

    public final void applyOverlayAlphas() {
        getBaseImageView().setAlpha(this.baseImageAlpha);
        this.warmOverlayView.setAlpha(this.warmOverlayAlpha);
        this.coolOverlayView.setAlpha(this.coolOverlayAlpha);
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView
    public final void attach() {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        configureColorOverlays(FlashlightThreeFlashFeature.enabled);
        super.attach();
        updateColorTemperatureOverlay(this.lastColorTemperatureValue);
    }

    public final void configureColorOverlays(boolean z) {
        if (!z) {
            this.warmOverlayView.setImageDrawable(null);
            this.coolOverlayView.setImageDrawable(null);
            this.warmOverlayView.setVisibility(8);
            this.coolOverlayView.setVisibility(8);
            this.baseImageAlpha = 1.0f;
            this.warmOverlayAlpha = 0.0f;
            this.coolOverlayAlpha = 0.0f;
            applyOverlayAlphas();
            return;
        }
        int i = getContext().getResources().getConfiguration().orientation;
        ImageView imageView = this.warmOverlayView;
        FlashlightLiteEffectColorOverlayHelper flashlightLiteEffectColorOverlayHelper = FlashlightLiteEffectColorOverlayHelper.INSTANCE;
        flashlightLiteEffectColorOverlayHelper.getClass();
        imageView.setImageResource(i == 2 ? R.drawable.qs_flashlight_lite_light_effect_warm_land : R.drawable.qs_flashlight_lite_light_effect_warm);
        ImageView imageView2 = this.coolOverlayView;
        flashlightLiteEffectColorOverlayHelper.getClass();
        imageView2.setImageResource(i == 2 ? R.drawable.qs_flashlight_lite_light_effect_cool_land : R.drawable.qs_flashlight_lite_light_effect_cool);
        this.warmOverlayView.setVisibility(0);
        this.coolOverlayView.setVisibility(0);
        this.baseImageAlpha = 1.0f;
        this.warmOverlayAlpha = 0.0f;
        this.coolOverlayAlpha = 0.0f;
        applyOverlayAlphas();
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView
    public final void loadBaseImage() {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (!FlashlightThreeFlashFeature.enabled) {
            super.loadBaseImage();
            return;
        }
        int i = getContext().getResources().getConfiguration().orientation;
        ImageView baseImageView = getBaseImageView();
        FlashlightLiteEffectColorOverlayHelper.INSTANCE.getClass();
        baseImageView.setImageResource(i == 2 ? R.drawable.qs_flashlight_lite_light_effect_land : R.drawable.qs_flashlight_lite_light_effect);
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView
    public final void release() {
        configureColorOverlays(false);
        super.release();
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView
    public final void updateColorTemperatureOverlay(int i) {
        this.lastColorTemperatureValue = i;
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (FlashlightThreeFlashFeature.enabled) {
            FlashlightLiteEffectColorOverlayHelper.INSTANCE.getClass();
            this.baseImageAlpha = RangesKt___RangesKt.coerceIn(1.0f - Math.max(i >= 10 ? 0.0f : RangesKt___RangesKt.coerceIn((10 - i) / 9.0f, 0.0f, 1.0f), i <= 10 ? 0.0f : RangesKt___RangesKt.coerceIn((i - 10) / 10.0f, 0.0f, 1.0f)), 0.0f, 1.0f);
            this.warmOverlayAlpha = i >= 10 ? 0.0f : RangesKt___RangesKt.coerceIn((10 - i) / 9.0f, 0.0f, 1.0f);
            this.coolOverlayAlpha = i > 10 ? RangesKt___RangesKt.coerceIn((i - 10) / 10.0f, 0.0f, 1.0f) : 0.0f;
            applyOverlayAlphas();
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView
    public final void updatePivotTranslationAndScale() {
        FlashlightThreeFlashFeature.INSTANCE.getClass();
        if (!FlashlightThreeFlashFeature.enabled) {
            super.updatePivotTranslationAndScale();
            return;
        }
        View boundIconAnchor = getBoundIconAnchor();
        FlashlightEffectAnchorHelper flashlightEffectAnchorHelper = FlashlightEffectAnchorHelper.INSTANCE;
        float fComputeLiteEmissionPivotY = flashlightEffectAnchorHelper.computeLiteEmissionPivotY(this);
        setBaseScaleFactor(FlashlightSwipeGeometryHelper.Companion.resolveEffectScaleFactor(getContext(), getResources().getDisplayMetrics().density));
        if (boundIconAnchor == null || boundIconAnchor.getHeight() <= 0 || getWidth() <= 0 || getHeight() <= 0) {
            setPivotX(getWidth() / 2.0f);
            setPivotY(fComputeLiteEmissionPivotY);
            setTranslationX(0.0f);
            setTranslationY(0.0f);
        } else {
            Float fComputeCoeOriginYInEffectView = flashlightEffectAnchorHelper.computeCoeOriginYInEffectView(boundIconAnchor, this);
            float fFloatValue = fComputeCoeOriginYInEffectView != null ? fComputeCoeOriginYInEffectView.floatValue() : fComputeLiteEmissionPivotY;
            float fComputeCoeOriginXInEffectView = flashlightEffectAnchorHelper.computeCoeOriginXInEffectView(boundIconAnchor, this);
            setPivotX(getWidth() / 2.0f);
            setPivotY(fComputeLiteEmissionPivotY);
            setTranslationX(fComputeCoeOriginXInEffectView - (getWidth() / 2.0f));
            setTranslationY(fFloatValue - fComputeLiteEmissionPivotY);
        }
        applyScaleAndAlpha();
    }

    public FlashlightThreeFlashLiteEffectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ FlashlightThreeFlashLiteEffectView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public FlashlightThreeFlashLiteEffectView(Context context) {
        this(context, null, 0, 6, null);
    }
}
