package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import android.util.Log;
import android.view.View;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIViewTouchAnimator extends COUITouchMotionAnimator {
    public static final boolean DEBUG = Log.isLoggable("COUIViewTouchAnimator", 3);
    public final COUIViewTouchAnimator$$ExternalSyntheticLambda0 mOnLayoutChangeListener;
    public final COUIViewTouchAnimator$$ExternalSyntheticLambda1 mOnTouchListener;
    public boolean mTranslationCollectorOnly;

    public COUIViewTouchAnimator(Context context, View view) {
        super(context);
        COUIViewTouchAnimator$$ExternalSyntheticLambda0 cOUIViewTouchAnimator$$ExternalSyntheticLambda0 = new COUIViewTouchAnimator$$ExternalSyntheticLambda0();
        cOUIViewTouchAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnLayoutChangeListener = cOUIViewTouchAnimator$$ExternalSyntheticLambda0;
        COUIViewTouchAnimator$$ExternalSyntheticLambda1 cOUIViewTouchAnimator$$ExternalSyntheticLambda1 = new COUIViewTouchAnimator$$ExternalSyntheticLambda1();
        cOUIViewTouchAnimator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnTouchListener = cOUIViewTouchAnimator$$ExternalSyntheticLambda1;
        this.mTranslationCollectorOnly = false;
        this.mTarget = view;
        if (view != null) {
            view.setOnTouchListener(cOUIViewTouchAnimator$$ExternalSyntheticLambda1);
            view.addOnLayoutChangeListener(cOUIViewTouchAnimator$$ExternalSyntheticLambda0);
        }
        COUIViewTouchAnimator$$ExternalSyntheticLambda2 cOUIViewTouchAnimator$$ExternalSyntheticLambda2 = new COUIViewTouchAnimator$$ExternalSyntheticLambda2();
        cOUIViewTouchAnimator$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        addOnAnimationUpdateCallback(cOUIViewTouchAnimator$$ExternalSyntheticLambda2);
    }

    @Override // com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator
    public final void release() {
        super.release();
        View view = this.mTarget;
        if (view != null) {
            view.setOnTouchListener(null);
            this.mTarget.removeOnLayoutChangeListener(this.mOnLayoutChangeListener);
        }
        this.mTarget = null;
    }

    public COUIViewTouchAnimator setTranslationCollectorOnly(boolean z) {
        this.mTranslationCollectorOnly = z;
        return this;
    }
}
