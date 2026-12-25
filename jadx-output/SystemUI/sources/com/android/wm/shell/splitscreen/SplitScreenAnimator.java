package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.ClipRectAnimation;
import android.view.animation.PathInterpolator;
import android.view.animation.Transformation;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SplitScreenAnimator {
    private static final long SWAP_ANIMATOR_DURATION = 480;
    private static final float SWAP_ANIMATOR_SCALE = 0.9f;
    private ValueAnimator mSwapAnimator;
    private final PathInterpolator mSwapInterpolator = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    private final SurfaceControl.Transaction mAnimTransaction = new SurfaceControl.Transaction();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    abstract class AnimationAdapter {
        protected Animation mAnim;
        protected SurfaceControl mLeash;
        protected final Transformation mTransformation = new Transformation();
        protected Rect mRect = new Rect();

        public AnimationAdapter(SurfaceControl surfaceControl, Animation animation) {
            this.mLeash = surfaceControl;
            this.mAnim = animation;
        }

        public final long getDurationHint() {
            return this.mAnim.computeDurationHint();
        }

        public void onAnimationEnd(SurfaceControl.Transaction transaction) {
        }

        public abstract void onAnimationUpdate(SurfaceControl.Transaction transaction, long j, float f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SwapAnimationAdapter extends AnimationAdapter {
        private boolean mNeedScale;
        private int x;
        private int y;

        public SwapAnimationAdapter(SurfaceControl surfaceControl, Animation animation, boolean z) {
            super(surfaceControl, animation);
            this.mNeedScale = z;
        }

        private float getCurrentScale(float f) {
            float f2 = f <= 0.5f ? 1.0f - ((f * 0.100000024f) * 2.0f) : (((f * 2.0f) - 1.0f) * 0.100000024f) + 0.9f;
            float f3 = f2 >= 0.9f ? f2 : 0.9f;
            if (f3 > 1.0f) {
                return 1.0f;
            }
            return f3;
        }

        @Override // com.android.wm.shell.splitscreen.SplitScreenAnimator.AnimationAdapter
        public void onAnimationUpdate(SurfaceControl.Transaction transaction, long j, float f) {
            SurfaceControl surfaceControl;
            Animation animation = this.mAnim;
            animation.getTransformation(Math.min(j, animation.getDuration()), this.mTransformation);
            if (this.mTransformation.hasClipRect() && (surfaceControl = this.mLeash) != null && surfaceControl.isValid()) {
                Rect clipRect = this.mTransformation.getClipRect();
                this.x = clipRect.left;
                this.y = clipRect.top;
                if (this.mNeedScale) {
                    float currentScale = getCurrentScale(f);
                    transaction.setScale(this.mLeash, currentScale, currentScale);
                    float f2 = 1.0f - currentScale;
                    this.x = (int) Cam$$ExternalSyntheticOutline0.m$1(clipRect.width(), f2, 2.0f, this.x);
                    this.y = (int) Cam$$ExternalSyntheticOutline0.m$1(clipRect.height(), f2, 2.0f, this.y);
                }
                transaction.setPosition(this.mLeash, this.x, this.y);
            }
        }
    }

    private void cancelAllAnimator() {
        ValueAnimator valueAnimator = this.mSwapAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    private SwapAnimationAdapter createSwapAnimationAdapter(Rect rect, Rect rect2, SurfaceControl surfaceControl, boolean z) {
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(rect, rect2);
        clipRectAnimation.setInterpolator(this.mSwapInterpolator);
        clipRectAnimation.setDuration(SWAP_ANIMATOR_DURATION);
        clipRectAnimation.initialize(0, 0, 0, 0);
        return new SwapAnimationAdapter(surfaceControl, clipRectAnimation, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSwapAnimation$0(List list, ValueAnimator valueAnimator) {
        SurfaceControl.Transaction transaction = this.mAnimTransaction;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AnimationAdapter) it.next()).onAnimationUpdate(transaction, this.mSwapAnimator.getCurrentPlayTime(), this.mSwapAnimator.getAnimatedFraction());
        }
        transaction.apply();
    }

    public void startSwapAnimation(Rect rect, Rect rect2, Rect rect3, Rect rect4, SurfaceControl surfaceControl, final SurfaceControl surfaceControl2, final AnimatorListenerAdapter animatorListenerAdapter) {
        cancelAllAnimator();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(createSwapAnimationAdapter(rect, rect3, surfaceControl, false));
        arrayList.add(createSwapAnimationAdapter(rect2, rect4, surfaceControl2, true));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mSwapAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.mSwapInterpolator);
        int size = arrayList.size();
        long jMax = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jMax = Math.max(jMax, ((AnimationAdapter) obj).getDurationHint());
        }
        this.mSwapAnimator.setDuration(jMax);
        ValueAnimator valueAnimator = this.mSwapAnimator;
        SplitScreenAnimator$$ExternalSyntheticLambda0 splitScreenAnimator$$ExternalSyntheticLambda0 = new SplitScreenAnimator$$ExternalSyntheticLambda0();
        splitScreenAnimator$$ExternalSyntheticLambda0.f$0 = this;
        splitScreenAnimator$$ExternalSyntheticLambda0.f$1 = arrayList;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(splitScreenAnimator$$ExternalSyntheticLambda0);
        this.mSwapAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.SplitScreenAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                new SurfaceControl.Transaction().setScale(surfaceControl2, 1.0f, 1.0f).setLayer(surfaceControl2, 0).apply();
                AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                if (animatorListenerAdapter2 != null) {
                    animatorListenerAdapter2.onAnimationEnd(animator);
                }
                SplitScreenAnimator.this.mSwapAnimator = null;
            }
        });
        new SurfaceControl.Transaction().setLayer(surfaceControl2, -1).apply();
        this.mSwapAnimator.start();
    }
}
