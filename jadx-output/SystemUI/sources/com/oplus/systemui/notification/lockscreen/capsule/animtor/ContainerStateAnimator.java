package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.Log;
import android.util.Property;
import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.StackStateLogger;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.CapsuleItemBaseAnimator;
import com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.CapsuleItemPhysicalAnimator;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Stack;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ContainerStateAnimator {
    private static final String TAG = "ContainerStateAnimator";
    private final OplusAnimationProperties animationProperties;
    private final NotificationCapsuleContainer hostLayout;
    private final ContainerAnimatorViewHelper hostLayoutHelper;
    public long mCurrentAdditionalDelay;
    public long mCurrentLength;
    private StackStateLogger mLogger;
    private final CapsuleItemBaseAnimator springItemAnimator;
    public static final Companion Companion = new Companion();
    private static final COUISpringInterpolator CAPSULE_TO_STACK_INTERPOLATOR = new COUISpringInterpolator(0.8d, 0.15d);
    private final HashSet<Object> animatorSet = new HashSet<>();
    private final OplusAnimationFilter animationFilter = new OplusAnimationFilter();
    private final ArrayList<AnimationEvent> mNewEvents = new ArrayList<>();
    private final ArrayList<View> mNewAddChildren = new ArrayList<>();
    private final Stack<AnimatorListenerAdapter> mAnimationListenerPool = new Stack<>();
    private final Stack<DynamicAnimation.OnAnimationEndListener> mAnimationEndPool = new Stack<>();
    private final Stack<COUIDynamicAnimation.OnAnimationEndListener> mCouiAnimationEndPool = new Stack<>();
    public final boolean mShadeExpanded = true;
    private final ArrayList<ExpandableView> mTransientViewsToRemove = new ArrayList<>();
    private final ArrayList<ExpandableView> withOutAnimation = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerStateAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 extends OplusAnimationProperties {
        public ContainerStateAnimator$1$mDynamicAnimationConsumer$1 couiDynamicAnimationConsumer;
        public ContainerStateAnimator$1$mDynamicAnimationConsumer$1 mDynamicAnimationConsumer;
        public /* synthetic */ ContainerStateAnimator this$0;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final DynamicAnimation.OnAnimationEndListener getAnimationEndListener(Property property) {
            return this.this$0.getGlobalAnimationEndListener();
        }

        @Override // com.oplus.systemui.notification.lockscreen.capsule.animtor.OplusAnimationProperties, com.android.systemui.statusbar.notification.stack.AnimationProperties
        public OplusAnimationFilter getAnimationFilter() {
            return this.this$0.getAnimationFilter();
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
            return this.couiDynamicAnimationConsumer;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final boolean wasAdded(View view) {
            return this.this$0.mNewAddChildren.contains(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ContainerStateAnimator(Context context, NotificationCapsuleContainer notificationCapsuleContainer, ContainerAnimatorViewHelper containerAnimatorViewHelper) {
        this.hostLayout = notificationCapsuleContainer;
        this.hostLayoutHelper = containerAnimatorViewHelper;
        this.springItemAnimator = new CapsuleItemPhysicalAnimator(notificationCapsuleContainer, new ContainerStateAnimator$springItemAnimator$1(0, this, ContainerStateAnimator.class, "onAnimationFinished", "onAnimationFinished()V", 0));
        initView(context);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        ContainerStateAnimator$1$mDynamicAnimationConsumer$1 containerStateAnimator$1$mDynamicAnimationConsumer$1 = new ContainerStateAnimator$1$mDynamicAnimationConsumer$1(0);
        containerStateAnimator$1$mDynamicAnimationConsumer$1.this$0 = this;
        VarHandle.storeStoreFence();
        anonymousClass1.mDynamicAnimationConsumer = containerStateAnimator$1$mDynamicAnimationConsumer$1;
        ContainerStateAnimator$1$mDynamicAnimationConsumer$1 containerStateAnimator$1$mDynamicAnimationConsumer$12 = new ContainerStateAnimator$1$mDynamicAnimationConsumer$1(1);
        containerStateAnimator$1$mDynamicAnimationConsumer$12.this$0 = this;
        VarHandle.storeStoreFence();
        anonymousClass1.couiDynamicAnimationConsumer = containerStateAnimator$1$mDynamicAnimationConsumer$12;
        VarHandle.storeStoreFence();
        this.animationProperties = anonymousClass1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUIDynamicAnimation.OnAnimationEndListener getCouiGlobalAnimationEndListener() {
        if (!this.mCouiAnimationEndPool.empty()) {
            return this.mCouiAnimationEndPool.pop();
        }
        ContainerStateAnimator$couiGlobalAnimationEndListener$1 containerStateAnimator$couiGlobalAnimationEndListener$1 = new ContainerStateAnimator$couiGlobalAnimationEndListener$1();
        containerStateAnimator$couiGlobalAnimationEndListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        return containerStateAnimator$couiGlobalAnimationEndListener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DynamicAnimation.OnAnimationEndListener getGlobalAnimationEndListener() {
        if (!this.mAnimationEndPool.empty()) {
            return this.mAnimationEndPool.pop();
        }
        ContainerStateAnimator$globalAnimationEndListener$1 containerStateAnimator$globalAnimationEndListener$1 = new ContainerStateAnimator$globalAnimationEndListener$1();
        containerStateAnimator$globalAnimationEndListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        return containerStateAnimator$globalAnimationEndListener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnimatorListenerAdapter getGlobalAnimationFinishedListener() {
        return !this.mAnimationListenerPool.empty() ? this.mAnimationListenerPool.pop() : new AnimatorListenerAdapter() { // from class: com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerStateAnimator$globalAnimationFinishedListener$1
            public boolean mWasCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mWasCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.this$0.animatorSet.remove(animator);
                StackStateLogger stackStateLogger = this.this$0.mLogger;
                if (stackStateLogger != null) {
                    stackStateLogger.logHUNViewAppearingWithAddEvent("mWasCancelled = " + this.mWasCancelled);
                }
                if (this.this$0.animatorSet.isEmpty() && !this.mWasCancelled) {
                    this.this$0.onAnimationFinished();
                }
                this.this$0.mAnimationListenerPool.push(this);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.mWasCancelled = false;
                this.this$0.animatorSet.add(animator);
            }
        };
    }

    public final OplusAnimationFilter getAnimationFilter() {
        return this.animationFilter;
    }

    public final OplusAnimationProperties getAnimationProperties() {
        return this.animationProperties;
    }

    public final CapsuleItemBaseAnimator getItemAnimator() {
        return this.springItemAnimator;
    }

    public final void initView(Context context) {
    }

    public final boolean isRunning() {
        return !this.animatorSet.isEmpty();
    }

    public final void onAnimationFinished() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "ContainerStateAnimator-->onAnimationFinished");
        }
        this.hostLayoutHelper.onChildAnimationFinished();
        ArrayList<ExpandableView> arrayList = this.mTransientViewsToRemove;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ExpandableView expandableView = arrayList.get(i);
            i++;
            expandableView.removeFromTransientContainer();
        }
        this.mTransientViewsToRemove.clear();
    }

    public final void setLogger(StackStateLogger stackStateLogger) {
        this.mLogger = stackStateLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startAnimationForEvents(java.util.ArrayList<com.oplus.systemui.notification.lockscreen.capsule.animtor.AnimationEvent> r22, long r23, com.oplus.systemui.notification.lockscreen.capsule.animtor.LockScreenAmbientState r25) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.capsule.animtor.ContainerStateAnimator.startAnimationForEvents(java.util.ArrayList, long, com.oplus.systemui.notification.lockscreen.capsule.animtor.LockScreenAmbientState):void");
    }
}
