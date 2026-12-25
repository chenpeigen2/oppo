package com.coui.appcompat.seekbar.effect;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.seekbar.core.SeekBarState;
import com.coui.appcompat.seekbar.effect.IEffectRenderer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TouchMotionEffectRenderer implements IEffectRenderer {
    public static final Companion Companion = new Companion();
    private final View hostView;
    private final COUITouchMotionAnimator mAnimator;
    private final EffectParams mParams = new EffectParams();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    public TouchMotionEffectRenderer(Context context, View view) {
        this.hostView = view;
        COUITouchMotionAnimator cOUITouchMotionAnimator = new COUITouchMotionAnimator(context);
        TouchMotionEffectRenderer$$ExternalSyntheticLambda0 touchMotionEffectRenderer$$ExternalSyntheticLambda0 = new TouchMotionEffectRenderer$$ExternalSyntheticLambda0();
        touchMotionEffectRenderer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUITouchMotionAnimator.addOnAnimationUpdateCallback(touchMotionEffectRenderer$$ExternalSyntheticLambda0);
        cOUITouchMotionAnimator.setDeformationEnable(true).setRubberEnable(true).setPressScaleEnable(true).config(new TouchMotionParamConfig().setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType.SLIDE).setMovementStrength(0.3f));
        this.mAnimator = cOUITouchMotionAnimator;
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void drawEffect(Canvas canvas, SeekBarState seekBarState, float f) {
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public DrawPhase getDrawPhase() {
        return IEffectRenderer.DefaultImpls.getDrawPhase(this);
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public EffectParams getEffectParams() {
        return this.mParams;
    }

    public final COUITouchMotionAnimator getTouchMotionAnimator() {
        return this.mAnimator;
    }

    public final void handleTouchEvent(MotionEvent motionEvent) {
        if (this.mParams.getEnabled()) {
            this.mAnimator.handleTouchEvent(motionEvent);
        }
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public final boolean isEnabled() {
        return this.mParams.getEnabled();
    }

    public final void onViewSizeChanged(int i, int i2) {
        if (this.mParams.getEnabled()) {
            this.mAnimator.onSizeChange(i, i2);
        }
    }

    public final void release() {
        this.mAnimator.cancel();
        this.mAnimator.reset(false);
        this.hostView.setTranslationX(0.0f);
        this.hostView.setTranslationY(0.0f);
        this.hostView.setScaleX(1.0f);
        this.hostView.setScaleY(1.0f);
    }

    @Override // com.coui.appcompat.seekbar.effect.IEffectRenderer
    public void setEffectParams(EffectParams effectParams) {
        this.mParams.setEnabled(effectParams.getEnabled());
    }
}
