package com.oplus.flexibletask.animation;

import com.oplus.animation.DynamicAnimation;
import com.oplus.animation.SpringAnimation;
import com.oplus.flexibletask.utils.LogUtils;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FlexibleSpringAnimationSet {
    public static final String TAG = "FlexibleSpringAnimationSet";
    private final ArrayList<SpringAnimation> mAnimations = new ArrayList<>();
    private FlexibleAnimationAdapter mFlexibleAnimationAdapter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class FlexibleAnimationAdapter {
        public void onAllAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        }

        public void onAnimationStart() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSpringAnimation$0(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        boolean zIsAnimationRunning = isAnimationRunning();
        LogUtils.d(TAG, "OnAnimationEndListener isAnimationRunning:" + zIsAnimationRunning);
        if (zIsAnimationRunning) {
            return;
        }
        clear();
        FlexibleAnimationAdapter flexibleAnimationAdapter = this.mFlexibleAnimationAdapter;
        if (flexibleAnimationAdapter != null) {
            flexibleAnimationAdapter.onAllAnimationEnd(dynamicAnimation, z, f, f2);
        }
        this.mFlexibleAnimationAdapter = null;
    }

    public void addSpringAnimation(SpringAnimation springAnimation) {
        FlexibleSpringAnimationSet$$ExternalSyntheticLambda2 flexibleSpringAnimationSet$$ExternalSyntheticLambda2 = new FlexibleSpringAnimationSet$$ExternalSyntheticLambda2();
        flexibleSpringAnimationSet$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        springAnimation.addEndListener(flexibleSpringAnimationSet$$ExternalSyntheticLambda2);
        synchronized (this.mAnimations) {
            this.mAnimations.add(springAnimation);
        }
    }

    public void clear() {
        synchronized (this.mAnimations) {
            this.mAnimations.clear();
        }
    }

    public boolean isAnimationRunning() {
        boolean zAnyMatch;
        synchronized (this.mAnimations) {
            zAnyMatch = this.mAnimations.stream().anyMatch(new FlexibleSpringAnimationSet$$ExternalSyntheticLambda0());
        }
        return zAnyMatch;
    }

    public void setAnimationAdapter(FlexibleAnimationAdapter flexibleAnimationAdapter) {
        this.mFlexibleAnimationAdapter = flexibleAnimationAdapter;
    }

    public void start() {
        try {
            FlexibleAnimationAdapter flexibleAnimationAdapter = this.mFlexibleAnimationAdapter;
            if (flexibleAnimationAdapter != null) {
                flexibleAnimationAdapter.onAnimationStart();
            }
            synchronized (this.mAnimations) {
                this.mAnimations.forEach(new FlexibleSpringAnimationSet$$ExternalSyntheticLambda1());
                LogUtils.d(TAG, "start all mAnimations.");
            }
        } catch (UnsupportedOperationException e) {
            LogUtils.e(TAG, "start animation error:" + e.getMessage());
        }
    }
}
