package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.R;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Stack;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StackStateAnimator {
    public Stack mAnimationEndPool;
    public AnimationFilter mAnimationFilter;
    public Stack mAnimationListenerPool;
    public AnonymousClass1 mAnimationProperties;
    public HashSet mAnimatorSet;
    public ValueAnimator mBottomOverScrollAnimator;
    public Stack mCouiAnimationEndPool;
    public long mCurrentAdditionalDelay;
    public long mCurrentLength;
    public OplusStackStateAnimatorEx mExt;

    @VisibleForTesting
    int mGoToFullShadeAppearingTranslation;
    public HeadsUpAnimator mHeadsUpAnimator;
    public HashSet mHeadsUpAppearChildren;

    @VisibleForTesting
    float mHeadsUpAppearStartAboveScreen;
    public float mHeadsUpCyclingPadding;
    public HashSet mHeadsUpDisappearChildren;
    public NotificationStackScrollLayout mHostLayout;
    public StackStateLogger mLogger;
    public ArrayList mNewAddChildren;
    public ArrayList mNewEvents;
    public boolean mShadeExpanded;
    public NotificationShelf mShelf;
    public ExpandableViewState mTmpState;
    public ValueAnimator mTopOverScrollAnimator;
    public ArrayList mTransientViewsToRemove;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimationProperties {
        public StackStateAnimator$1$$ExternalSyntheticLambda0 mCouiDynamicAnimationConsumer;
        public StackStateAnimator$1$$ExternalSyntheticLambda0 mDynamicAnimationConsumer;
        public /* synthetic */ StackStateAnimator this$0;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final DynamicAnimation.OnAnimationEndListener getAnimationEndListener(Property property) {
            return this.this$0.getGlobalAnimationEndListener();
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.this$0.mAnimationFilter;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final AnimatorListenerAdapter getAnimationFinishListener(Property property) {
            return this.this$0.getGlobalAnimationFinishedListener();
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final Consumer getAnimationStartListener() {
            return this.mDynamicAnimationConsumer;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final COUIDynamicAnimation.OnAnimationEndListener getCouiAnimationEndListener(Property property) {
            return this.this$0.getCouiGlobalAnimationEndListener();
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final Consumer getCouiAnimationStartListener() {
            return this.mCouiDynamicAnimationConsumer;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final boolean wasAdded(View view) {
            return this.this$0.mNewAddChildren.contains(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ StackStateAnimator this$0;

        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            this.this$0.mAnimatorSet.remove(dynamicAnimation);
            if (this.this$0.mAnimatorSet.isEmpty()) {
                this.this$0.onAnimationFinished();
            }
            this.this$0.mAnimationEndPool.push(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$4, reason: invalid class name */
    public final class AnonymousClass4 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ StackStateAnimator this$0;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            StackStateAnimator stackStateAnimator = this.this$0;
            stackStateAnimator.mAnimatorSet.remove(cOUIDynamicAnimation);
            if (stackStateAnimator.mAnimatorSet.isEmpty()) {
                stackStateAnimator.onAnimationFinished();
            }
            stackStateAnimator.mCouiAnimationEndPool.push(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$5, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass5 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ StackStateAnimator this$0;
        public /* synthetic */ boolean val$isRubberbanded;
        public /* synthetic */ boolean val$onTop;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.mHostLayout.setOverScrollAmount(this.val$onTop, false, ((Float) valueAnimator.getAnimatedValue()).floatValue(), false, this.val$isRubberbanded);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public COUIDynamicAnimation.OnAnimationEndListener getCouiGlobalAnimationEndListener() {
        if (!this.mCouiAnimationEndPool.empty()) {
            return (COUIDynamicAnimation.OnAnimationEndListener) this.mCouiAnimationEndPool.pop();
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DynamicAnimation.OnAnimationEndListener getGlobalAnimationEndListener() {
        if (!this.mAnimationEndPool.empty()) {
            return (DynamicAnimation.OnAnimationEndListener) this.mAnimationEndPool.pop();
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnimatorListenerAdapter getGlobalAnimationFinishedListener() {
        return !this.mAnimationListenerPool.empty() ? (AnimatorListenerAdapter) this.mAnimationListenerPool.pop() : new AnonymousClass2();
    }

    public ArrayList<NotificationStackScrollLayout.AnimationEvent> getAnimationEvents() {
        return this.mNewEvents;
    }

    public final void initView(Context context) {
        this.mGoToFullShadeAppearingTranslation = context.getResources().getDimensionPixelSize(R.dimen.go_to_full_shade_appearing_translation);
        this.mHeadsUpAppearStartAboveScreen = context.getResources().getDimensionPixelSize(R.dimen.heads_up_appear_y_above_screen);
        this.mHeadsUpCyclingPadding = context.getResources().getDimensionPixelSize(R.dimen.heads_up_cycling_padding);
    }

    public final boolean isRunning() {
        return !this.mAnimatorSet.isEmpty();
    }

    public final void onAnimationFinished() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mHostLayout;
        int i = 0;
        notificationStackScrollLayout.setAnimationRunning(false);
        notificationStackScrollLayout.requestChildrenUpdate$1();
        notificationStackScrollLayout.runAnimationFinishedRunnables$1();
        Iterator it = notificationStackScrollLayout.mClearTransientViewsWhenFinished.iterator();
        while (it.hasNext()) {
            ((ExpandableView) it.next()).removeFromTransientContainer();
        }
        notificationStackScrollLayout.mClearTransientViewsWhenFinished.clear();
        notificationStackScrollLayout.clearHeadsUpDisappearRunning();
        ArrayList arrayList = this.mTransientViewsToRemove;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ExpandableView) obj).removeFromTransientContainer();
        }
        this.mTransientViewsToRemove.clear();
    }

    public void setLogger(StackStateLogger stackStateLogger) {
        this.mLogger = stackStateLogger;
    }

    public void setShadeExpanded(boolean z) {
        this.mShadeExpanded = z;
    }

    public void setShelf(NotificationShelf notificationShelf) {
        this.mShelf = notificationShelf;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0329  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startAnimationForEvents(java.util.ArrayList r32, long r33) {
        /*
            Method dump skipped, instructions count: 1679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.StackStateAnimator.startAnimationForEvents(java.util.ArrayList, long):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.StackStateAnimator$2, reason: invalid class name */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId = 0;
        public boolean mWasCancelled;

        public AnonymousClass2(boolean z) {
            this.mWasCancelled = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.mWasCancelled = true;
                    break;
                default:
                    super.onAnimationCancel(animator);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    StackStateAnimator.this.mAnimatorSet.remove(animator);
                    if (StackStateAnimator.this.mAnimatorSet.isEmpty() && !this.mWasCancelled) {
                        StackStateAnimator.this.onAnimationFinished();
                    }
                    StackStateAnimator.this.mAnimationListenerPool.push(this);
                    break;
                default:
                    boolean z = this.mWasCancelled;
                    StackStateAnimator stackStateAnimator = StackStateAnimator.this;
                    if (!z) {
                        stackStateAnimator.mBottomOverScrollAnimator = null;
                        break;
                    } else {
                        stackStateAnimator.mTopOverScrollAnimator = null;
                        break;
                    }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.mWasCancelled = false;
                    StackStateAnimator.this.mAnimatorSet.add(animator);
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }

        public AnonymousClass2() {
        }
    }
}
