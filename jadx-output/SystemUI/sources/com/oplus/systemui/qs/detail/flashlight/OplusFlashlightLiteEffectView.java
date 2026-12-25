package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.oplus.systemui.flashlight.effect.FlashlightEffectAnchorHelper;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusFlashlightLiteEffectView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private final ImageView baseImageView;
    public float baseScaleFactor;
    private View boundIconAnchor;
    private final View.OnLayoutChangeListener iconAnchorLayoutListener;
    public float lastHorizontalProgress;
    public float lastVerticalProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.flashlight.OplusFlashlightLiteEffectView$setIconAnchorView$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusFlashlightLiteEffectView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.updatePivotTranslationAndScale();
        }
    }

    public OplusFlashlightLiteEffectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ImageView imageViewCreateLayerImageView = createLayerImageView();
        this.baseImageView = imageViewCreateLayerImageView;
        this.baseScaleFactor = 1.0f;
        OplusFlashlightLiteEffectView$iconAnchorLayoutListener$1 oplusFlashlightLiteEffectView$iconAnchorLayoutListener$1 = new OplusFlashlightLiteEffectView$iconAnchorLayoutListener$1();
        oplusFlashlightLiteEffectView$iconAnchorLayoutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconAnchorLayoutListener = oplusFlashlightLiteEffectView$iconAnchorLayoutListener$1;
        addView(imageViewCreateLayerImageView, new FrameLayout.LayoutParams(-1, -1));
        updatePivotTranslationAndScale();
    }

    public static float lerpInSegment(float f, float f2, float f3, float f4, float f5) {
        float f6 = f3 - f2;
        return f6 == 0.0f ? f5 : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f5, f4, (f - f2) / f6, f4);
    }

    public final void applyScaleAndAlpha() {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(this.lastHorizontalProgress, 0.0f, 1.0f);
        setScaleX((fCoerceIn <= 0.05f ? lerpInSegment(fCoerceIn, 0.0f, 0.05f, 0.3f, 0.35f) : fCoerceIn <= 0.95f ? lerpInSegment(fCoerceIn, 0.05f, 0.95f, 0.35f, 1.0f) : lerpInSegment(fCoerceIn, 0.95f, 1.0f, 1.0f, 1.05f)) * this.baseScaleFactor);
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(this.lastVerticalProgress, 0.0f, 1.0f);
        setScaleY((fCoerceIn2 <= 0.35f ? 0.35f : fCoerceIn2 <= 0.95f ? lerpInSegment(fCoerceIn2, 0.35f, 0.95f, 0.35f, 1.0f) : lerpInSegment(fCoerceIn2, 0.95f, 1.0f, 1.0f, 1.05f)) * this.baseScaleFactor);
        float fCoerceIn3 = RangesKt___RangesKt.coerceIn(this.lastVerticalProgress, 0.0f, 1.0f);
        setAlpha(fCoerceIn3 > 0.05f ? fCoerceIn3 <= 0.35f ? lerpInSegment(fCoerceIn3, 0.05f, 0.35f, 0.0f, 1.0f) : 1.0f : 0.0f);
    }

    public void attach() {
        FlashlightAssetCache.INSTANCE.getClass();
        FlashlightAssetCache.cancelAutoClear();
        loadBaseImage();
        updatePivotTranslationAndScale();
        setVisibility(0);
    }

    public final ImageView createLayerImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return imageView;
    }

    public final ImageView getBaseImageView() {
        return this.baseImageView;
    }

    public final float getBaseScaleFactor() {
        return this.baseScaleFactor;
    }

    public final View getBoundIconAnchor() {
        return this.boundIconAnchor;
    }

    public void loadBaseImage() {
        Bitmap liteBitmap = FlashlightAssetCache.INSTANCE.getLiteBitmap(getContext(), getContext().getResources().getConfiguration().orientation);
        if (liteBitmap != null) {
            this.baseImageView.setImageBitmap(liteBitmap);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
        FlashlightAssetCache.INSTANCE.getClass();
        FlashlightAssetCache.scheduleAutoClear();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updatePivotTranslationAndScale();
    }

    public void release() {
        setIconAnchorView(null);
        this.baseImageView.setImageDrawable(null);
        setVisibility(8);
    }

    public final void setBaseScaleFactor(float f) {
        this.baseScaleFactor = f;
    }

    public final void setBoundIconAnchor(View view) {
        this.boundIconAnchor = view;
    }

    public final void setIconAnchorView(View view) {
        View view2 = this.boundIconAnchor;
        if (view2 != null) {
            view2.removeOnLayoutChangeListener(this.iconAnchorLayoutListener);
        }
        this.boundIconAnchor = view;
        if (view != null) {
            view.addOnLayoutChangeListener(this.iconAnchorLayoutListener);
        }
        if (view == null) {
            updatePivotTranslationAndScale();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        post(anonymousClass1);
    }

    public void updateColorTemperatureOverlay(int i) {
    }

    public void updatePivotTranslationAndScale() {
        float fComputeLiteEmissionPivotY = FlashlightEffectAnchorHelper.INSTANCE.computeLiteEmissionPivotY(this);
        setPivotX(getWidth() / 2.0f);
        setPivotY(fComputeLiteEmissionPivotY);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        this.baseScaleFactor = 1.0f;
        applyScaleAndAlpha();
    }

    public OplusFlashlightLiteEffectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public /* synthetic */ OplusFlashlightLiteEffectView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    public OplusFlashlightLiteEffectView(Context context) {
        this(context, null, 6, 0);
    }
}
