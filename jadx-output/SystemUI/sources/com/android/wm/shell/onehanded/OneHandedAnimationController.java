package com.android.wm.shell.onehanded;

import android.animation.AnimationHandler;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.BaseInterpolator;
import android.window.WindowContainerToken;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.wm.shell.onehanded.OneHandedSurfaceTransactionHelper;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OneHandedAnimationController {
    private static final float FRACTION_END = 1.0f;
    private static final float FRACTION_START = 0.0f;
    private static final String TAG = "OneHandedAnimationController";
    public static final int TRANSITION_DIRECTION_EXIT = 2;
    public static final int TRANSITION_DIRECTION_NONE = 0;
    public static final int TRANSITION_DIRECTION_TRIGGER = 1;
    private int mLayerCount;
    private SurfaceControl.Transaction mSharedTx;
    private final OneHandedSurfaceTransactionHelper mSurfaceTransactionHelper;
    private final HashMap<WindowContainerToken, OneHandedTransitionAnimator> mAnimatorMap = new HashMap<>();
    private final ThreadLocal<AnimationHandler> mSfAnimationHandlerThreadLocal = ThreadLocal.withInitial(new OneHandedAnimationController$$ExternalSyntheticLambda0());
    private final OneHandedInterpolator mInterpolator = new OneHandedInterpolator(this);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class OneHandedInterpolator extends BaseInterpolator {
        public OneHandedInterpolator(OneHandedAnimationController oneHandedAnimationController) {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) ((Math.sin((((f - 4.0f) / 4.0f) * 6.283185307179586d) / 4.0d) * Math.pow(2.0d, (-10.0f) * f)) + 1.0d);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface TransitionDirection {
    }

    public OneHandedAnimationController(Context context) {
        this.mSurfaceTransactionHelper = new OneHandedSurfaceTransactionHelper(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AnimationHandler lambda$new$0() {
        AnimationHandler animationHandler = new AnimationHandler();
        animationHandler.setProvider(new SfVsyncFrameCallbackProvider());
        return animationHandler;
    }

    public void applySharedTx() {
        int i = this.mLayerCount + 1;
        this.mLayerCount = i;
        if (this.mSharedTx == null || i < this.mAnimatorMap.size()) {
            return;
        }
        this.mSharedTx.apply();
        this.mSharedTx.close();
        this.mSharedTx = null;
        this.mLayerCount = 0;
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("OneHandedAnimationControllerstates: ");
        printWriter.print("  mAnimatorMap=");
        printWriter.println(this.mAnimatorMap);
        OneHandedSurfaceTransactionHelper oneHandedSurfaceTransactionHelper = this.mSurfaceTransactionHelper;
        if (oneHandedSurfaceTransactionHelper != null) {
            oneHandedSurfaceTransactionHelper.dump(printWriter);
        }
    }

    public OneHandedTransitionAnimator getAnimator(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, float f, float f2, Rect rect) {
        OneHandedTransitionAnimator oneHandedTransitionAnimator = this.mAnimatorMap.get(windowContainerToken);
        if (oneHandedTransitionAnimator == null) {
            this.mAnimatorMap.put(windowContainerToken, setupOneHandedTransitionAnimator(OneHandedTransitionAnimator.ofYOffset(windowContainerToken, surfaceControl, f, f2, rect)));
        } else if (oneHandedTransitionAnimator.isRunning()) {
            oneHandedTransitionAnimator.updateEndValue(f2);
        } else {
            oneHandedTransitionAnimator.cancel();
            this.mAnimatorMap.put(windowContainerToken, setupOneHandedTransitionAnimator(OneHandedTransitionAnimator.ofYOffset(windowContainerToken, surfaceControl, f, f2, rect)));
        }
        return this.mAnimatorMap.get(windowContainerToken);
    }

    public HashMap<WindowContainerToken, OneHandedTransitionAnimator> getAnimatorMap() {
        return this.mAnimatorMap;
    }

    public SurfaceControl.Transaction getSharedTx() {
        if (this.mSharedTx == null) {
            this.mSharedTx = new SurfaceControl.Transaction();
            this.mLayerCount = 0;
        }
        return this.mSharedTx;
    }

    public boolean isAnimatorsConsumed() {
        return this.mAnimatorMap.isEmpty();
    }

    public void onConfigurationChanged() {
        this.mSurfaceTransactionHelper.onConfigurationChanged();
    }

    public void removeAnimator(WindowContainerToken windowContainerToken) {
        SurfaceControl.Transaction transaction;
        OneHandedTransitionAnimator oneHandedTransitionAnimatorRemove = this.mAnimatorMap.remove(windowContainerToken);
        if (oneHandedTransitionAnimatorRemove != null && oneHandedTransitionAnimatorRemove.isRunning()) {
            oneHandedTransitionAnimatorRemove.cancel();
        }
        if (!this.mAnimatorMap.isEmpty() || (transaction = this.mSharedTx) == null) {
            return;
        }
        transaction.close();
        this.mSharedTx = null;
        this.mLayerCount = 0;
    }

    public OneHandedTransitionAnimator setupOneHandedTransitionAnimator(OneHandedTransitionAnimator oneHandedTransitionAnimator) {
        oneHandedTransitionAnimator.setSurfaceTransactionHelper(this.mSurfaceTransactionHelper);
        oneHandedTransitionAnimator.setInterpolator(this.mInterpolator);
        oneHandedTransitionAnimator.setFloatValues(0.0f, 1.0f);
        oneHandedTransitionAnimator.setAnimationHandler(this.mSfAnimationHandlerThreadLocal.get());
        oneHandedTransitionAnimator.setAnimationController(this);
        return oneHandedTransitionAnimator;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public abstract class OneHandedTransitionAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
        private OneHandedAnimationController mAnimController;
        private float mCurrentValue;
        private float mEndValue;
        private final SurfaceControl mLeash;
        private final List<OneHandedAnimationCallback> mOneHandedAnimationCallbacks;
        private float mStartValue;
        private OneHandedSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
        private OneHandedSurfaceTransactionHelper mSurfaceTransactionHelper;
        private final WindowContainerToken mToken;
        private int mTransitionDirection;

        private OneHandedTransitionAnimator(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, float f, float f2) {
            this.mOneHandedAnimationCallbacks = new CopyOnWriteArrayList();
            this.mLeash = surfaceControl;
            this.mToken = windowContainerToken;
            this.mStartValue = f;
            this.mEndValue = f2;
            addListener(this);
            addUpdateListener(this);
            this.mSurfaceControlTransactionFactory = new BackgroundWindowManager$$ExternalSyntheticLambda0();
            this.mTransitionDirection = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancel$2(OneHandedAnimationCallback oneHandedAnimationCallback) {
            oneHandedAnimationCallback.onOneHandedAnimationCancel(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationEnd$1(SurfaceControl.Transaction transaction, OneHandedAnimationCallback oneHandedAnimationCallback) {
            oneHandedAnimationCallback.onOneHandedAnimationEnd(transaction, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$0(OneHandedAnimationCallback oneHandedAnimationCallback) {
            oneHandedAnimationCallback.onOneHandedAnimationStart(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationUpdate$3(SurfaceControl.Transaction transaction, OneHandedAnimationCallback oneHandedAnimationCallback) {
            oneHandedAnimationCallback.onAnimationUpdate(transaction, 0.0f, this.mCurrentValue);
        }

        public static OneHandedTransitionAnimator ofYOffset(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, float f, float f2, Rect rect) {
            return new OneHandedTransitionAnimator(windowContainerToken, surfaceControl, f, f2, rect) { // from class: com.android.wm.shell.onehanded.OneHandedAnimationController.OneHandedTransitionAnimator.1
                private final Rect mTmpRect;
                final /* synthetic */ Rect val$displayBounds;

                {
                    this.val$displayBounds = rect;
                    int i = 0;
                    this.mTmpRect = new Rect(rect);
                }

                private float getCastedFractionValue(float f3, float f4, float f5) {
                    return (f4 * f5) + ((1.0f - f5) * f3) + 0.5f;
                }

                @Override // com.android.wm.shell.onehanded.OneHandedAnimationController.OneHandedTransitionAnimator
                public void applySurfaceControlTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction, float f3) {
                    float castedFractionValue = getCastedFractionValue(getStartValue(), getEndValue(), f3);
                    Rect rect2 = this.mTmpRect;
                    int i = rect2.left;
                    int iRound = Math.round(castedFractionValue) + rect2.top;
                    Rect rect3 = this.mTmpRect;
                    rect2.set(i, iRound, rect3.right, Math.round(castedFractionValue) + rect3.bottom);
                    setCurrentValue(castedFractionValue);
                    getSurfaceTransactionHelper().crop(transaction, surfaceControl2, this.mTmpRect).round(transaction, surfaceControl2).translate(transaction, surfaceControl2, castedFractionValue);
                }

                @Override // com.android.wm.shell.onehanded.OneHandedAnimationController.OneHandedTransitionAnimator
                public void onStartTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction) {
                    getSurfaceTransactionHelper().crop(transaction, surfaceControl2, this.mTmpRect).round(transaction, surfaceControl2).translate(transaction, surfaceControl2, getStartValue());
                    transaction.apply();
                }
            };
        }

        public OneHandedTransitionAnimator addOneHandedAnimationCallback(@Nullable OneHandedAnimationCallback oneHandedAnimationCallback) {
            if (oneHandedAnimationCallback != null) {
                this.mOneHandedAnimationCallbacks.add(oneHandedAnimationCallback);
            }
            return this;
        }

        public abstract void applySurfaceControlTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, float f);

        public void clearOneHandedAnimationCallbacks() {
            this.mOneHandedAnimationCallbacks.clear();
        }

        public float getDestinationOffset() {
            return this.mEndValue - this.mStartValue;
        }

        public float getEndValue() {
            return this.mEndValue;
        }

        public float getStartValue() {
            return this.mStartValue;
        }

        public OneHandedSurfaceTransactionHelper getSurfaceTransactionHelper() {
            return this.mSurfaceTransactionHelper;
        }

        public WindowContainerToken getToken() {
            return this.mToken;
        }

        public int getTransitionDirection() {
            return this.mTransitionDirection;
        }

        public SurfaceControl.Transaction newSurfaceControlTransaction() {
            return this.mSurfaceControlTransactionFactory.getTransaction();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.mCurrentValue = this.mEndValue;
            List<OneHandedAnimationCallback> list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0(0);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            list.forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0);
            this.mOneHandedAnimationCallbacks.clear();
            OneHandedAnimationUtil.setAnimationThreadUx(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.mCurrentValue = this.mEndValue;
            SurfaceControl.Transaction transactionNewSurfaceControlTransaction = newSurfaceControlTransaction();
            onEndTransaction(this.mLeash, transactionNewSurfaceControlTransaction);
            List<OneHandedAnimationCallback> list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2(0);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$0 = this;
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$1 = transactionNewSurfaceControlTransaction;
            VarHandle.storeStoreFence();
            list.forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2);
            this.mOneHandedAnimationCallbacks.clear();
            OneHandedAnimationUtil.setAnimationThreadUx(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.mCurrentValue = this.mStartValue;
            List<OneHandedAnimationCallback> list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0(1);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            list.forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda0);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            OneHandedAnimationController oneHandedAnimationController = this.mAnimController;
            SurfaceControl.Transaction sharedTx = oneHandedAnimationController != null ? oneHandedAnimationController.getSharedTx() : newSurfaceControlTransaction();
            List<OneHandedAnimationCallback> list = this.mOneHandedAnimationCallbacks;
            OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2 = new OneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2(1);
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$0 = this;
            oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2.f$1 = sharedTx;
            VarHandle.storeStoreFence();
            list.forEach(oneHandedAnimationController$OneHandedTransitionAnimator$$ExternalSyntheticLambda2);
            applySurfaceControlTransaction(this.mLeash, sharedTx, valueAnimator.getAnimatedFraction());
            OneHandedAnimationController oneHandedAnimationController2 = this.mAnimController;
            if (oneHandedAnimationController2 != null) {
                oneHandedAnimationController2.applySharedTx();
            } else {
                sharedTx.apply();
            }
        }

        public void onEndTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        }

        public void onStartTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        }

        public void setAnimationController(OneHandedAnimationController oneHandedAnimationController) {
            this.mAnimController = oneHandedAnimationController;
        }

        public void setCurrentValue(float f) {
            this.mCurrentValue = f;
        }

        public void setSurfaceTransactionHelper(OneHandedSurfaceTransactionHelper oneHandedSurfaceTransactionHelper) {
            this.mSurfaceTransactionHelper = oneHandedSurfaceTransactionHelper;
        }

        public OneHandedTransitionAnimator setTransitionDirection(int i) {
            this.mTransitionDirection = i;
            return this;
        }

        public void updateEndValue(float f) {
            this.mEndValue = f;
        }

        public /* synthetic */ OneHandedTransitionAnimator(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, float f, float f2, int i) {
            this(windowContainerToken, surfaceControl, f, f2);
        }
    }
}
