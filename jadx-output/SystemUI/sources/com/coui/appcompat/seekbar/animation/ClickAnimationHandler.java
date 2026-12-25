package com.coui.appcompat.seekbar.animation;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.seekbar.core.COUISeekBarAdvanced;
import com.coui.appcompat.seekbar.core.SeekBarState;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClickAnimationHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClickAnimationHandler";
    private COUISpringAnimation mClickAnim;
    private OnClickAnimUpdateListener mClickAnimUpdateListener;
    private COUIDynamicAnimation.OnAnimationEndListener mLastEndClickListener;
    private SeekBarState mState;
    private View mView;
    public float pixPerProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnClickAnimUpdateListener {
    }

    public static void $r8$lambda$OdMJ0n5jQlkLLzamaMrre77iuss(ClickAnimationHandler clickAnimationHandler, float f) {
        OnClickAnimUpdateListener onClickAnimUpdateListener = clickAnimationHandler.mClickAnimUpdateListener;
        if (onClickAnimUpdateListener != null) {
            COUISeekBarAdvanced cOUISeekBarAdvanced = ((COUISeekBarAdvanced.AnonymousClass1) onClickAnimUpdateListener).this$0;
            float mPixPerProgress = 0.0f;
            if (cOUISeekBarAdvanced.getMPixPerProgress() <= 0.0f) {
                return;
            }
            float seekBarLength = cOUISeekBarAdvanced.getSeekBarLength();
            float fInteractionFloorScale = cOUISeekBarAdvanced.interactionFloorScale();
            int iEffectiveLowerBound = cOUISeekBarAdvanced.effectiveLowerBound();
            float mPixPerProgress2 = cOUISeekBarAdvanced.getMPixPerProgress() * iEffectiveLowerBound;
            if (fInteractionFloorScale > 0.0f && f < mPixPerProgress2) {
                f = mPixPerProgress2;
            }
            cOUISeekBarAdvanced.getMState().setProgress((int) (f / cOUISeekBarAdvanced.getMPixPerProgress()));
            cOUISeekBarAdvanced.getMState().setProgress(RangesKt___RangesKt.coerceIn(cOUISeekBarAdvanced.getMState().getProgress(), iEffectiveLowerBound, cOUISeekBarAdvanced.getMState().getMax()));
            SeekBarState mState = cOUISeekBarAdvanced.getMState();
            if (seekBarLength > 0.0f) {
                mPixPerProgress = (f - (cOUISeekBarAdvanced.getMPixPerProgress() * cOUISeekBarAdvanced.getMState().getMin())) / seekBarLength;
            }
            mState.setScale(mPixPerProgress);
            cOUISeekBarAdvanced.getMState().setScale(RangesKt___RangesKt.coerceIn(cOUISeekBarAdvanced.getMState().getScale(), fInteractionFloorScale, 1.0f));
            cOUISeekBarAdvanced.getMState().setDrawProgressScale(cOUISeekBarAdvanced.getMState().getScale());
            cOUISeekBarAdvanced.syncProgressToParent(cOUISeekBarAdvanced.getMState().getProgress());
            cOUISeekBarAdvanced.invalidate();
        }
    }

    public final void addEndListener(COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        COUISpringAnimation cOUISpringAnimation = this.mClickAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener2 = this.mLastEndClickListener;
        if (onAnimationEndListener2 != null) {
            cOUISpringAnimation.removeEndListener(onAnimationEndListener2);
        }
        cOUISpringAnimation.addEndListener(onAnimationEndListener);
        this.mLastEndClickListener = onAnimationEndListener;
    }

    public final COUISpringAnimation getClickAnim() {
        return this.mClickAnim;
    }

    public final float getPixPerProgress() {
        return this.pixPerProgress;
    }

    public final void initClickAnim() {
        if (this.mClickAnim != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.3f));
        this.mClickAnim = spring;
        if (spring != null) {
            ClickAnimationHandler$$ExternalSyntheticLambda0 clickAnimationHandler$$ExternalSyntheticLambda0 = new ClickAnimationHandler$$ExternalSyntheticLambda0();
            clickAnimationHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(clickAnimationHandler$$ExternalSyntheticLambda0);
        }
    }

    public final boolean isRunning() {
        COUISpringAnimation cOUISpringAnimation = this.mClickAnim;
        return cOUISpringAnimation != null && cOUISpringAnimation.mRunning;
    }

    public final void setOnClickAnimUpdateListener(OnClickAnimUpdateListener onClickAnimUpdateListener) {
        this.mClickAnimUpdateListener = onClickAnimUpdateListener;
    }

    public final void setPixPerProgress(float f) {
        this.pixPerProgress = f;
    }

    public final void setState(SeekBarState seekBarState) {
        this.mState = seekBarState;
    }

    public final void setView(View view) {
        this.mView = view;
    }

    public final void startClickAnim(float f) {
        COUISpringAnimation cOUISpringAnimation = this.mClickAnim;
        if (cOUISpringAnimation == null) {
            return;
        }
        cOUISpringAnimation.animateToFinalPosition(f);
    }

    public final void stopClikAnim() {
        COUISpringAnimation cOUISpringAnimation = this.mClickAnim;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancelComplete();
    }
}
