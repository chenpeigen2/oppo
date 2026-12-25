package com.android.systemui.clipboardoverlay;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        ClipboardOverlayView clipboardOverlayView = this.f$0;
        switch (i) {
            case 0:
                int i2 = ClipboardOverlayView.$r8$clinit;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                clipboardOverlayView.mActionContainer.setAlpha(fFloatValue);
                clipboardOverlayView.mPreviewBorder.setAlpha(fFloatValue);
                break;
            case 1:
                int i3 = ClipboardOverlayView.$r8$clinit;
                float fLerp = MathUtils.lerp(0.9f, 1.0f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mClipboardPreview.setScaleX(fLerp);
                clipboardOverlayView.mClipboardPreview.setScaleY(fLerp);
                clipboardOverlayView.mPreviewBorder.setScaleX(fLerp);
                clipboardOverlayView.mPreviewBorder.setScaleY(fLerp);
                float x = clipboardOverlayView.mClipboardPreview.getX() + (clipboardOverlayView.mClipboardPreview.getWidth() / 2.0f);
                LinearLayout linearLayout = clipboardOverlayView.mActionContainer;
                linearLayout.setPivotX(x - ((View) linearLayout.getParent()).getX());
                float fLerp2 = MathUtils.lerp(0.7f, 1.0f, valueAnimator.getAnimatedFraction());
                float fLerp3 = MathUtils.lerp(0.9f, 1.0f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mActionContainer.setScaleX(fLerp2);
                clipboardOverlayView.mActionContainer.setScaleY(fLerp3);
                break;
            case 2:
                int i4 = ClipboardOverlayView.$r8$clinit;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                clipboardOverlayView.mClipboardPreview.setAlpha(animatedFraction);
                clipboardOverlayView.mPreviewBorder.setAlpha(animatedFraction);
                clipboardOverlayView.mActionContainer.setAlpha(animatedFraction);
                break;
            case 3:
                int i5 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                break;
            case 4:
                int i6 = ClipboardOverlayView.$r8$clinit;
                float fLerp4 = MathUtils.lerp(1.0f, 0.9f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mClipboardPreview.setScaleX(fLerp4);
                clipboardOverlayView.mClipboardPreview.setScaleY(fLerp4);
                clipboardOverlayView.mPreviewBorder.setScaleX(fLerp4);
                clipboardOverlayView.mPreviewBorder.setScaleY(fLerp4);
                float x2 = clipboardOverlayView.mClipboardPreview.getX() + (clipboardOverlayView.mClipboardPreview.getWidth() / 2.0f);
                LinearLayout linearLayout2 = clipboardOverlayView.mActionContainer;
                linearLayout2.setPivotX(x2 - ((View) linearLayout2.getParent()).getX());
                float fLerp5 = MathUtils.lerp(1.0f, 0.8f, valueAnimator.getAnimatedFraction());
                float fLerp6 = MathUtils.lerp(1.0f, 0.9f, valueAnimator.getAnimatedFraction());
                clipboardOverlayView.mActionContainer.setScaleX(fLerp5);
                clipboardOverlayView.mActionContainer.setScaleY(fLerp6);
                break;
            case 5:
                int i7 = ClipboardOverlayView.$r8$clinit;
                float animatedFraction2 = 1.0f - valueAnimator.getAnimatedFraction();
                clipboardOverlayView.mClipboardPreview.setAlpha(animatedFraction2);
                clipboardOverlayView.mPreviewBorder.setAlpha(animatedFraction2);
                clipboardOverlayView.mActionContainer.setAlpha(animatedFraction2);
                break;
            default:
                int i8 = ClipboardOverlayView.$r8$clinit;
                clipboardOverlayView.setAlpha(valueAnimator.getAnimatedFraction());
                break;
        }
    }
}
