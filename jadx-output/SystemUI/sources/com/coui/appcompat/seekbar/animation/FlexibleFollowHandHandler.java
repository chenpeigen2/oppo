package com.coui.appcompat.seekbar.animation;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.seekbar.core.SeekBarState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlexibleFollowHandHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FlexibleFollowHandHandler";
    private COUISpringAnimation mFlexibleFollowHandAnim;
    private SeekBarState mState;
    private View mView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public static void $r8$lambda$Q67zis2jr_TLDuL5qKRC8Gr9nbI(FlexibleFollowHandHandler flexibleFollowHandHandler, float f) {
        SeekBarState seekBarState = flexibleFollowHandHandler.mState;
        if (seekBarState != null) {
            seekBarState.setDrawProgressScale(f / 1000.0f);
            View view = flexibleFollowHandHandler.mView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public final void cancelFlexibleFollowHandAnim() {
        COUISpringAnimation cOUISpringAnimation = this.mFlexibleFollowHandAnim;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    public final void initFlexibleFollowHandAnim() {
        if (this.mFlexibleFollowHandAnim != null) {
            return;
        }
        FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
        COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(ChildHelper$$ExternalSyntheticOutline0.m(0.0f, 0.15f));
        this.mFlexibleFollowHandAnim = spring;
        if (spring != null) {
            FlexibleFollowHandHandler$$ExternalSyntheticLambda0 flexibleFollowHandHandler$$ExternalSyntheticLambda0 = new FlexibleFollowHandHandler$$ExternalSyntheticLambda0();
            flexibleFollowHandHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            spring.addUpdateListener(flexibleFollowHandHandler$$ExternalSyntheticLambda0);
        }
    }

    public final void setFlexibleFollowHandValue(float f) {
        SeekBarState seekBarState = this.mState;
        if (seekBarState != null) {
            seekBarState.setDrawProgressScale(f);
            View view = this.mView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public final void setStartValue(float f) {
        COUISpringAnimation cOUISpringAnimation = this.mFlexibleFollowHandAnim;
        if (cOUISpringAnimation != null) {
        }
    }

    public final void setState(SeekBarState seekBarState) {
        this.mState = seekBarState;
    }

    public final void setView(View view) {
        this.mView = view;
    }

    public final void updateFlexibleFollowHand(float f) {
        COUISpringAnimation cOUISpringAnimation = this.mFlexibleFollowHandAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.animateToFinalPosition(f * 1000.0f);
        }
    }
}
