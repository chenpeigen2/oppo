package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DraggableConstraintLayout extends ConstraintLayout implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public View mActionsContainer;
    public SwipeDismissCallbacks mCallbacks;
    public final DisplayMetrics mDisplayMetrics;
    public final GestureDetector mSwipeDetector;
    public final SwipeDismissHandler mSwipeDismissHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.DraggableConstraintLayout$2, reason: invalid class name */
    public final class AnonymousClass2 implements SwipeDismissCallbacks {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SwipeDismissCallbacks {
        default void onDismissComplete() {
        }

        default void onInteraction() {
        }

        default void onSwipeDismissInitiated(Animator animator) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SwipeDismissHandler implements View.OnTouchListener {
        public int mDirectionX;
        public ValueAnimator mDismissAnimation;
        public DisplayMetrics mDisplayMetrics;
        public GestureDetector mGestureDetector;
        public float mPreviousX;
        public float mStartX;
        public DraggableConstraintLayout mView;
        public /* synthetic */ DraggableConstraintLayout this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissHandler$1, reason: invalid class name */
        public final class AnonymousClass1 extends AnimatorListenerAdapter {
            public boolean mCancelled;

            public AnonymousClass1() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.mCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (this.mCancelled) {
                    return;
                }
                SwipeDismissHandler.this.this$0.mCallbacks.onDismissComplete();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SwipeDismissGestureListener extends GestureDetector.SimpleOnGestureListener {
            public SwipeDismissGestureListener() {
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (SwipeDismissHandler.this.mView.getTranslationX() * f <= 0.0f) {
                    return false;
                }
                ValueAnimator valueAnimator = SwipeDismissHandler.this.mDismissAnimation;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    return false;
                }
                ValueAnimator valueAnimatorCreateSwipeDismissAnimation = SwipeDismissHandler.this.createSwipeDismissAnimation(f / 1000.0f);
                SwipeDismissHandler.this.this$0.mCallbacks.onSwipeDismissInitiated(valueAnimatorCreateSwipeDismissAnimation);
                SwipeDismissHandler swipeDismissHandler = SwipeDismissHandler.this;
                swipeDismissHandler.mDismissAnimation = valueAnimatorCreateSwipeDismissAnimation;
                valueAnimatorCreateSwipeDismissAnimation.addListener(swipeDismissHandler.new AnonymousClass1());
                swipeDismissHandler.mDismissAnimation.start();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                SwipeDismissHandler.this.mView.setTranslationX(motionEvent2.getRawX() - SwipeDismissHandler.this.mStartX);
                SwipeDismissHandler swipeDismissHandler = SwipeDismissHandler.this;
                float rawX = motionEvent2.getRawX();
                SwipeDismissHandler swipeDismissHandler2 = SwipeDismissHandler.this;
                swipeDismissHandler.mDirectionX = rawX < swipeDismissHandler2.mPreviousX ? -1 : 1;
                swipeDismissHandler2.mPreviousX = motionEvent2.getRawX();
                return true;
            }
        }

        public final ValueAnimator createSwipeDismissAnimation(float f) {
            float fMin = Math.min(3.0f, Math.max(1.0f, f));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            float translationX = this.mView.getTranslationX();
            float backgroundRight = ((translationX > 0.0f || (translationX == 0.0f && this.mView.getContext().getResources().getConfiguration().getLayoutDirection() == 1)) ? this.mDisplayMetrics.widthPixels : this.this$0.getBackgroundRight() * (-1)) - translationX;
            float fMin2 = Math.min(Math.abs(backgroundRight), FloatingWindowUtil.dpToPx(this.mDisplayMetrics, 400.0f));
            float fCopySign = Math.copySign(fMin2, backgroundRight);
            DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0 draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0 = new DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0();
            draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0.f$0 = this;
            draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0.f$1 = translationX;
            draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0.f$2 = fCopySign;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.setDuration((long) Math.abs(fMin2 / fMin));
            return valueAnimatorOfFloat;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            boolean zOnTouchEvent = this.mGestureDetector.onTouchEvent(motionEvent);
            this.this$0.mCallbacks.onInteraction();
            if (motionEvent.getActionMasked() == 0) {
                float rawX = motionEvent.getRawX();
                this.mStartX = rawX;
                this.mPreviousX = rawX;
                return true;
            }
            if (motionEvent.getActionMasked() != 1) {
                return zOnTouchEvent;
            }
            ValueAnimator valueAnimator = this.mDismissAnimation;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                return true;
            }
            float translationX = this.mView.getTranslationX();
            if (this.mDirectionX * translationX > 0.0f && Math.abs(translationX) >= FloatingWindowUtil.dpToPx(this.mDisplayMetrics, 20.0f)) {
                ValueAnimator valueAnimatorCreateSwipeDismissAnimation = createSwipeDismissAnimation(FloatingWindowUtil.dpToPx(this.mDisplayMetrics, 1.0f));
                this.this$0.mCallbacks.onSwipeDismissInitiated(valueAnimatorCreateSwipeDismissAnimation);
                this.mDismissAnimation = valueAnimatorCreateSwipeDismissAnimation;
                valueAnimatorCreateSwipeDismissAnimation.addListener(new AnonymousClass1());
                this.mDismissAnimation.start();
                return true;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            float translationX2 = this.mView.getTranslationX();
            DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1 draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1 = new DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1();
            draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1.f$0 = this;
            draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1.f$1 = translationX2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1);
            valueAnimatorOfFloat.start();
            return true;
        }
    }

    public DraggableConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mDisplayMetrics = displayMetrics;
        ((ViewGroup) this).mContext.getDisplay().getRealMetrics(displayMetrics);
        Context context2 = ((ViewGroup) this).mContext;
        SwipeDismissHandler swipeDismissHandler = new SwipeDismissHandler();
        swipeDismissHandler.this$0 = this;
        swipeDismissHandler.mView = this;
        swipeDismissHandler.mGestureDetector = new GestureDetector(context2, swipeDismissHandler.new SwipeDismissGestureListener());
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        swipeDismissHandler.mDisplayMetrics = displayMetrics2;
        context2.getDisplay().getRealMetrics(displayMetrics2);
        VarHandle.storeStoreFence();
        this.mSwipeDismissHandler = swipeDismissHandler;
        setOnTouchListener(swipeDismissHandler);
        GestureDetector gestureDetector = new GestureDetector(((ViewGroup) this).mContext, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.screenshot.DraggableConstraintLayout.1
            public final Rect mActionsRect = new Rect();

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                DraggableConstraintLayout.this.mActionsContainer.getBoundsOnScreen(this.mActionsRect);
                return (this.mActionsRect.contains((int) motionEvent2.getRawX(), (int) motionEvent2.getRawY()) && DraggableConstraintLayout.this.mActionsContainer.canScrollHorizontally((int) f)) ? false : true;
            }
        });
        this.mSwipeDetector = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.mCallbacks = new AnonymousClass2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBackgroundRight() {
        View viewFindViewById = findViewById(R.id.actions_container_background);
        if (viewFindViewById == null) {
            return 0;
        }
        return viewFindViewById.getRight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        Region region = new Region();
        Rect rect = new Rect();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                childAt.getGlobalVisibleRect(rect);
                rect.inset((int) FloatingWindowUtil.dpToPx(this.mDisplayMetrics, -12.0f), (int) FloatingWindowUtil.dpToPx(this.mDisplayMetrics, -12.0f));
                region.op(rect, Region.Op.UNION);
            }
        }
        internalInsetsInfo.setTouchableInsets(3);
        internalInsetsInfo.touchableRegion.set(region);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        this.mActionsContainer = findViewById(R.id.actions_container);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        this.mCallbacks.onInteraction();
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.mSwipeDismissHandler.onTouch(this, motionEvent);
        }
        return this.mSwipeDetector.onTouchEvent(motionEvent);
    }

    public void setCallbacks(SwipeDismissCallbacks swipeDismissCallbacks) {
        this.mCallbacks = swipeDismissCallbacks;
    }

    public DraggableConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DraggableConstraintLayout(Context context) {
        this(context, null);
    }
}
