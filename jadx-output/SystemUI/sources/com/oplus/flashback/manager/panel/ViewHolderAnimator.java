package com.oplus.flashback.manager.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.ArrayMap;
import android.view.Choreographer;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.android.systemui.R;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.oplus.flashback.animation.IOnAnimationEnd;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.manager.panel.FlashBackViewAdapter;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ViewHolderAnimator {
    public FlashBackViewAdapter mAdapter;
    public AnimatorSet mAnimatorSet;
    public ArrayMap mBlackLayerForCard;
    public Context mContext;
    public ArrayList mDelayedAnimatorList;
    public FlashViewsWindowManager mManager;
    public ArrayList mRecyclerViewList;
    public Rect mScreenSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$17, reason: invalid class name */
    public final class AnonymousClass17 implements Animator.AnimatorListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;
        public /* synthetic */ View val$v;

        public /* synthetic */ AnonymousClass17(int i) {
            this.$r8$classId = i;
        }

        private final void onAnimationCancel$com$oplus$flashback$manager$panel$ViewHolderAnimator$17(Animator animator) {
        }

        private final void onAnimationCancel$com$oplus$flashback$manager$panel$ViewHolderAnimator$18(Animator animator) {
        }

        private final void onAnimationCancel$com$oplus$flashback$manager$panel$ViewHolderAnimator$20(Animator animator) {
        }

        private final void onAnimationCancel$com$oplus$flashback$manager$panel$ViewHolderAnimator$21(Animator animator) {
        }

        private final void onAnimationCancel$com$oplus$flashback$manager$panel$ViewHolderAnimator$31(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$flashback$manager$panel$ViewHolderAnimator$17(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$flashback$manager$panel$ViewHolderAnimator$18(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$flashback$manager$panel$ViewHolderAnimator$20(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$flashback$manager$panel$ViewHolderAnimator$21(Animator animator) {
        }

        private final void onAnimationRepeat$com$oplus$flashback$manager$panel$ViewHolderAnimator$31(Animator animator) {
        }

        private final void onAnimationStart$com$oplus$flashback$manager$panel$ViewHolderAnimator$17(Animator animator) {
        }

        private final void onAnimationStart$com$oplus$flashback$manager$panel$ViewHolderAnimator$18(Animator animator) {
        }

        private final void onAnimationStart$com$oplus$flashback$manager$panel$ViewHolderAnimator$20(Animator animator) {
        }

        private final void onAnimationStart$com$oplus$flashback$manager$panel$ViewHolderAnimator$21(Animator animator) {
        }

        private final void onAnimationStart$com$oplus$flashback$manager$panel$ViewHolderAnimator$31(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            int i = this.$r8$classId;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    View view = this.val$v;
                    ViewHolderAnimator$17$$ExternalSyntheticLambda0 viewHolderAnimator$17$$ExternalSyntheticLambda0 = new ViewHolderAnimator$17$$ExternalSyntheticLambda0(0);
                    viewHolderAnimator$17$$ExternalSyntheticLambda0.f$0 = this;
                    viewHolderAnimator$17$$ExternalSyntheticLambda0.f$1 = view;
                    VarHandle.storeStoreFence();
                    ViewHolderAnimator.postFrameCallback(viewHolderAnimator$17$$ExternalSyntheticLambda0);
                    break;
                case 1:
                    View view2 = this.val$v;
                    ViewHolderAnimator$17$$ExternalSyntheticLambda0 viewHolderAnimator$17$$ExternalSyntheticLambda02 = new ViewHolderAnimator$17$$ExternalSyntheticLambda0(1);
                    viewHolderAnimator$17$$ExternalSyntheticLambda02.f$0 = this;
                    viewHolderAnimator$17$$ExternalSyntheticLambda02.f$1 = view2;
                    VarHandle.storeStoreFence();
                    ViewHolderAnimator.postFrameCallback(viewHolderAnimator$17$$ExternalSyntheticLambda02);
                    break;
                case 2:
                    ViewHolderAnimator viewHolderAnimator = (ViewHolderAnimator) this.this$0;
                    View view3 = this.val$v;
                    ViewHolderAnimator$17$$ExternalSyntheticLambda0 viewHolderAnimator$17$$ExternalSyntheticLambda03 = new ViewHolderAnimator$17$$ExternalSyntheticLambda0(2);
                    viewHolderAnimator$17$$ExternalSyntheticLambda03.f$0 = this;
                    viewHolderAnimator$17$$ExternalSyntheticLambda03.f$1 = view3;
                    VarHandle.storeStoreFence();
                    viewHolderAnimator.getClass();
                    ViewHolderAnimator.postFrameCallback(viewHolderAnimator$17$$ExternalSyntheticLambda03);
                    break;
                case 3:
                    ViewHolderAnimator viewHolderAnimator2 = (ViewHolderAnimator) this.this$0;
                    View view4 = this.val$v;
                    ViewHolderAnimator$17$$ExternalSyntheticLambda0 viewHolderAnimator$17$$ExternalSyntheticLambda04 = new ViewHolderAnimator$17$$ExternalSyntheticLambda0(3);
                    viewHolderAnimator$17$$ExternalSyntheticLambda04.f$0 = this;
                    viewHolderAnimator$17$$ExternalSyntheticLambda04.f$1 = view4;
                    VarHandle.storeStoreFence();
                    viewHolderAnimator2.getClass();
                    ViewHolderAnimator.postFrameCallback(viewHolderAnimator$17$$ExternalSyntheticLambda04);
                    break;
                default:
                    this.val$v.setAlpha(1.0f);
                    ((FlashViewsWindowManager$$ExternalSyntheticLambda20) this.this$0).onAnimationEnd();
                    break;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            int i = this.$r8$classId;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i = this.$r8$classId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$19, reason: invalid class name */
    public final class AnonymousClass19 implements Animator.AnimatorListener {
        public /* synthetic */ ViewHolderAnimator this$0;
        public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda11 val$callback;
        public /* synthetic */ View val$removeView;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ViewHolderAnimator.access$200(this.this$0, this.val$removeView);
            this.val$callback.onAnimationEnd();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$22, reason: invalid class name */
    public final class AnonymousClass22 implements Animator.AnimatorListener {
        public /* synthetic */ ViewHolderAnimator this$0;
        public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda11 val$callback;
        public /* synthetic */ boolean val$left;
        public /* synthetic */ View val$removeView;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ViewHolderAnimator.access$200(this.this$0, this.val$removeView);
            this.val$callback.onAnimationEnd();
            if (this.this$0.mManager.isResourceReleased() || !this.val$left) {
                return;
            }
            this.this$0.updatePositionWhenLandscapeLeft();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$23, reason: invalid class name */
    public final class AnonymousClass23 extends AnimatorListenerAdapter {
        public final /* synthetic */ AnimatorSet val$animatorSet;
        public final /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda11 val$callback;
        public final /* synthetic */ View val$switchAfterView;
        public final /* synthetic */ View val$switchBeforeView;

        public AnonymousClass23(AnimatorSet animatorSet, FlashViewsWindowManager$$ExternalSyntheticLambda11 flashViewsWindowManager$$ExternalSyntheticLambda11, View view, View view2) {
            this.val$animatorSet = animatorSet;
            this.val$callback = flashViewsWindowManager$$ExternalSyntheticLambda11;
            this.val$switchAfterView = view;
            this.val$switchBeforeView = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.val$animatorSet.removeAllListeners();
            if (ViewHolderAnimator.this.mManager.isResourceReleased()) {
                this.val$callback.onAnimationEnd();
                return;
            }
            View panelArrowLayout = ViewHolderAnimator.this.mManager.getPanelArrowLayout();
            if (panelArrowLayout != null) {
                panelArrowLayout.setVisibility(0);
            }
            ViewHolderAnimator.this.mManager.startPanelArrowAnim();
            View view = this.val$switchAfterView;
            View view2 = this.val$switchBeforeView;
            ViewHolderAnimator$23$$ExternalSyntheticLambda0 viewHolderAnimator$23$$ExternalSyntheticLambda0 = new ViewHolderAnimator$23$$ExternalSyntheticLambda0();
            viewHolderAnimator$23$$ExternalSyntheticLambda0.f$0 = this;
            viewHolderAnimator$23$$ExternalSyntheticLambda0.f$1 = view;
            viewHolderAnimator$23$$ExternalSyntheticLambda0.f$2 = view2;
            VarHandle.storeStoreFence();
            ViewHolderAnimator.postFrameCallback(viewHolderAnimator$23$$ExternalSyntheticLambda0);
            ViewHolderAnimator.access$600(ViewHolderAnimator.this);
            this.val$callback.onAnimationEnd();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$24, reason: invalid class name */
    public final class AnonymousClass24 extends AnimatorListenerAdapter {
        public final /* synthetic */ AnimatorSet val$animatorSet;
        public final /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda11 val$callback;
        public final /* synthetic */ boolean val$isLeftArrow;
        public final /* synthetic */ View val$switchAfterView;
        public final /* synthetic */ View val$switchBeforeView;

        public AnonymousClass24(AnimatorSet animatorSet, FlashViewsWindowManager$$ExternalSyntheticLambda11 flashViewsWindowManager$$ExternalSyntheticLambda11, boolean z, View view, View view2) {
            this.val$animatorSet = animatorSet;
            this.val$callback = flashViewsWindowManager$$ExternalSyntheticLambda11;
            this.val$isLeftArrow = z;
            this.val$switchAfterView = view;
            this.val$switchBeforeView = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.val$animatorSet.removeAllListeners();
            if (ViewHolderAnimator.this.mManager.isResourceReleased()) {
                this.val$callback.onAnimationEnd();
                return;
            }
            ViewHolderAnimator.access$600(ViewHolderAnimator.this);
            if (this.val$isLeftArrow) {
                ViewHolderAnimator.this.updatePositionWhenLandscapeLeft();
            }
            View panelArrowLayout = ViewHolderAnimator.this.mManager.getPanelArrowLayout();
            int i = 0;
            if (panelArrowLayout != null) {
                panelArrowLayout.setVisibility(0);
            }
            ViewHolderAnimator.this.mManager.startPanelArrowAnim();
            ViewHolderAnimator viewHolderAnimator = ViewHolderAnimator.this;
            View view = this.val$switchAfterView;
            View view2 = this.val$switchBeforeView;
            FlashViewsWindowManager$$ExternalSyntheticLambda11 flashViewsWindowManager$$ExternalSyntheticLambda11 = this.val$callback;
            ViewHolderAnimator$24$$ExternalSyntheticLambda0 viewHolderAnimator$24$$ExternalSyntheticLambda0 = new ViewHolderAnimator$24$$ExternalSyntheticLambda0(i);
            viewHolderAnimator$24$$ExternalSyntheticLambda0.f$0 = this;
            viewHolderAnimator$24$$ExternalSyntheticLambda0.f$1 = view;
            viewHolderAnimator$24$$ExternalSyntheticLambda0.f$2 = view2;
            viewHolderAnimator$24$$ExternalSyntheticLambda0.f$3 = flashViewsWindowManager$$ExternalSyntheticLambda11;
            VarHandle.storeStoreFence();
            viewHolderAnimator.getClass();
            ViewHolderAnimator.postFrameCallback(viewHolderAnimator$24$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$25, reason: invalid class name */
    public final class AnonymousClass25 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ViewHolderAnimator this$0;
        public final /* synthetic */ AnimatorSet val$animatorSet;
        public final /* synthetic */ IOnAnimationEnd val$callback;
        public final /* synthetic */ View val$mArrowLayout;
        public final /* synthetic */ View val$switchAfterView;
        public final /* synthetic */ View val$switchBeforeView;

        public /* synthetic */ AnonymousClass25(ViewHolderAnimator viewHolderAnimator, AnimatorSet animatorSet, IOnAnimationEnd iOnAnimationEnd, View view, View view2, View view3, int i) {
            this.$r8$classId = i;
            this.this$0 = viewHolderAnimator;
            this.val$animatorSet = animatorSet;
            this.val$callback = iOnAnimationEnd;
            this.val$mArrowLayout = view;
            this.val$switchAfterView = view2;
            this.val$switchBeforeView = view3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.val$animatorSet.removeAllListeners();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        View view = this.val$mArrowLayout;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        this.this$0.mManager.startPanelArrowAnim();
                        FlashViewsWindowManager.getInstance(this.this$0.mContext).resetTopItemDecoration(DisplayConfigurationManager.getFlashViewsMargin());
                        View view2 = this.val$switchAfterView;
                        View view3 = this.val$switchBeforeView;
                        IOnAnimationEnd iOnAnimationEnd = this.val$callback;
                        ViewHolderAnimator$24$$ExternalSyntheticLambda0 viewHolderAnimator$24$$ExternalSyntheticLambda0 = new ViewHolderAnimator$24$$ExternalSyntheticLambda0(1);
                        viewHolderAnimator$24$$ExternalSyntheticLambda0.f$0 = this;
                        viewHolderAnimator$24$$ExternalSyntheticLambda0.f$1 = view2;
                        viewHolderAnimator$24$$ExternalSyntheticLambda0.f$2 = view3;
                        viewHolderAnimator$24$$ExternalSyntheticLambda0.f$3 = iOnAnimationEnd;
                        VarHandle.storeStoreFence();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$24$$ExternalSyntheticLambda0);
                        ViewHolderAnimator.access$600(this.this$0);
                        break;
                    } else {
                        this.val$callback.onAnimationEnd();
                        break;
                    }
                case 1:
                    this.val$animatorSet.removeAllListeners();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        View view4 = this.val$mArrowLayout;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                        this.this$0.mManager.startPanelArrowAnim();
                        FlashViewsWindowManager.getInstance(this.this$0.mContext).resetTopItemDecoration(DisplayConfigurationManager.getFlashViewsMargin());
                        View view5 = this.val$switchAfterView;
                        View view6 = this.val$switchBeforeView;
                        IOnAnimationEnd iOnAnimationEnd2 = this.val$callback;
                        ViewHolderAnimator$24$$ExternalSyntheticLambda0 viewHolderAnimator$24$$ExternalSyntheticLambda02 = new ViewHolderAnimator$24$$ExternalSyntheticLambda0(2);
                        viewHolderAnimator$24$$ExternalSyntheticLambda02.f$0 = this;
                        viewHolderAnimator$24$$ExternalSyntheticLambda02.f$1 = view5;
                        viewHolderAnimator$24$$ExternalSyntheticLambda02.f$2 = view6;
                        viewHolderAnimator$24$$ExternalSyntheticLambda02.f$3 = iOnAnimationEnd2;
                        VarHandle.storeStoreFence();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$24$$ExternalSyntheticLambda02);
                        ViewHolderAnimator.access$600(this.this$0);
                        break;
                    } else {
                        this.val$callback.onAnimationEnd();
                        break;
                    }
                case 2:
                    this.val$animatorSet.removeAllListeners();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        View view7 = this.val$mArrowLayout;
                        if (view7 != null) {
                            view7.setVisibility(0);
                        }
                        this.this$0.mManager.startPanelArrowAnim();
                        FlashViewsWindowManager.getInstance(this.this$0.mContext).resetTopItemDecoration(DisplayConfigurationManager.getFlashViewsMargin());
                        ViewHolderAnimator viewHolderAnimator = this.this$0;
                        View view8 = this.val$switchAfterView;
                        View view9 = this.val$switchBeforeView;
                        IOnAnimationEnd iOnAnimationEnd3 = this.val$callback;
                        ViewHolderAnimator$24$$ExternalSyntheticLambda0 viewHolderAnimator$24$$ExternalSyntheticLambda03 = new ViewHolderAnimator$24$$ExternalSyntheticLambda0(3);
                        viewHolderAnimator$24$$ExternalSyntheticLambda03.f$0 = this;
                        viewHolderAnimator$24$$ExternalSyntheticLambda03.f$1 = view8;
                        viewHolderAnimator$24$$ExternalSyntheticLambda03.f$2 = view9;
                        viewHolderAnimator$24$$ExternalSyntheticLambda03.f$3 = iOnAnimationEnd3;
                        VarHandle.storeStoreFence();
                        viewHolderAnimator.getClass();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$24$$ExternalSyntheticLambda03);
                        ViewHolderAnimator.access$600(this.this$0);
                        break;
                    } else {
                        this.val$callback.onAnimationEnd();
                        break;
                    }
                case 3:
                    this.val$animatorSet.removeAllListeners();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        View view10 = this.val$mArrowLayout;
                        if (view10 != null) {
                            view10.setVisibility(0);
                        }
                        this.this$0.mManager.startPanelArrowAnim();
                        FlashViewsWindowManager.getInstance(this.this$0.mContext).resetTopItemDecoration(DisplayConfigurationManager.getFlashViewsMargin());
                        ViewHolderAnimator viewHolderAnimator2 = this.this$0;
                        View view11 = this.val$switchAfterView;
                        View view12 = this.val$switchBeforeView;
                        IOnAnimationEnd iOnAnimationEnd4 = this.val$callback;
                        ViewHolderAnimator$24$$ExternalSyntheticLambda0 viewHolderAnimator$24$$ExternalSyntheticLambda04 = new ViewHolderAnimator$24$$ExternalSyntheticLambda0(4);
                        viewHolderAnimator$24$$ExternalSyntheticLambda04.f$0 = this;
                        viewHolderAnimator$24$$ExternalSyntheticLambda04.f$1 = view11;
                        viewHolderAnimator$24$$ExternalSyntheticLambda04.f$2 = view12;
                        viewHolderAnimator$24$$ExternalSyntheticLambda04.f$3 = iOnAnimationEnd4;
                        VarHandle.storeStoreFence();
                        viewHolderAnimator2.getClass();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$24$$ExternalSyntheticLambda04);
                        ViewHolderAnimator.access$600(this.this$0);
                        break;
                    } else {
                        this.val$callback.onAnimationEnd();
                        break;
                    }
                case 4:
                    this.val$animatorSet.removeAllListeners();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        ViewHolderAnimator.access$600(this.this$0);
                        this.this$0.updatePositionWhenLandscapeLeft();
                        View view13 = this.val$mArrowLayout;
                        if (view13 != null) {
                            view13.setVisibility(0);
                        }
                        this.this$0.mManager.startPanelArrowAnim();
                        FlashViewsWindowManager.getInstance(this.this$0.mContext).resetTopItemDecoration(DisplayConfigurationManager.getFlashViewsMargin());
                        ViewHolderAnimator viewHolderAnimator3 = this.this$0;
                        View view14 = this.val$switchAfterView;
                        View view15 = this.val$switchBeforeView;
                        IOnAnimationEnd iOnAnimationEnd5 = this.val$callback;
                        ViewHolderAnimator$24$$ExternalSyntheticLambda0 viewHolderAnimator$24$$ExternalSyntheticLambda05 = new ViewHolderAnimator$24$$ExternalSyntheticLambda0(5);
                        viewHolderAnimator$24$$ExternalSyntheticLambda05.f$0 = this;
                        viewHolderAnimator$24$$ExternalSyntheticLambda05.f$1 = view14;
                        viewHolderAnimator$24$$ExternalSyntheticLambda05.f$2 = view15;
                        viewHolderAnimator$24$$ExternalSyntheticLambda05.f$3 = iOnAnimationEnd5;
                        VarHandle.storeStoreFence();
                        viewHolderAnimator3.getClass();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$24$$ExternalSyntheticLambda05);
                        break;
                    } else {
                        this.val$callback.onAnimationEnd();
                        break;
                    }
                default:
                    this.val$animatorSet.removeAllListeners();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        View view16 = this.val$mArrowLayout;
                        if (view16 != null) {
                            view16.setVisibility(0);
                        }
                        this.this$0.mManager.startPanelArrowAnim();
                        FlashViewsWindowManager.getInstance(this.this$0.mContext).resetTopItemDecoration(DisplayConfigurationManager.getFlashViewsMargin());
                        ViewHolderAnimator viewHolderAnimator4 = this.this$0;
                        View view17 = this.val$switchAfterView;
                        View view18 = this.val$switchBeforeView;
                        IOnAnimationEnd iOnAnimationEnd6 = this.val$callback;
                        ViewHolderAnimator$24$$ExternalSyntheticLambda0 viewHolderAnimator$24$$ExternalSyntheticLambda06 = new ViewHolderAnimator$24$$ExternalSyntheticLambda0(6);
                        viewHolderAnimator$24$$ExternalSyntheticLambda06.f$0 = this;
                        viewHolderAnimator$24$$ExternalSyntheticLambda06.f$1 = view17;
                        viewHolderAnimator$24$$ExternalSyntheticLambda06.f$2 = view18;
                        viewHolderAnimator$24$$ExternalSyntheticLambda06.f$3 = iOnAnimationEnd6;
                        VarHandle.storeStoreFence();
                        viewHolderAnimator4.getClass();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$24$$ExternalSyntheticLambda06);
                        ViewHolderAnimator.access$600(this.this$0);
                        break;
                    } else {
                        this.val$callback.onAnimationEnd();
                        break;
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$5, reason: invalid class name */
    public final class AnonymousClass5 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ View val$view;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    if (valueAnimator != null && valueAnimator.getAnimatedValue() != null) {
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(36.0f);
                        gradientDrawable.setColor(iIntValue);
                        this.val$view.setForeground(gradientDrawable);
                        break;
                    }
                    break;
                case 1:
                    if (valueAnimator != null && valueAnimator.getAnimatedValue() != null) {
                        int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(0);
                        gradientDrawable2.setCornerRadius(36.0f);
                        gradientDrawable2.setColor(iIntValue2);
                        this.val$view.setForeground(gradientDrawable2);
                        break;
                    }
                    break;
                case 2:
                    if (valueAnimator != null && valueAnimator.getAnimatedValue() != null) {
                        int iIntValue3 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        GradientDrawable gradientDrawable3 = new GradientDrawable();
                        gradientDrawable3.setShape(0);
                        gradientDrawable3.setCornerRadius(36.0f);
                        gradientDrawable3.setColor(iIntValue3);
                        this.val$view.setForeground(gradientDrawable3);
                        break;
                    }
                    break;
                case 3:
                    if (valueAnimator != null && valueAnimator.getAnimatedValue() != null) {
                        int iIntValue4 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        GradientDrawable gradientDrawable4 = new GradientDrawable();
                        gradientDrawable4.setShape(0);
                        gradientDrawable4.setCornerRadius(36.0f);
                        gradientDrawable4.setColor(iIntValue4);
                        this.val$view.setForeground(gradientDrawable4);
                        break;
                    }
                    break;
                case 4:
                    if (valueAnimator != null && valueAnimator.getAnimatedValue() != null) {
                        int iIntValue5 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        GradientDrawable gradientDrawable5 = new GradientDrawable();
                        gradientDrawable5.setShape(0);
                        gradientDrawable5.setCornerRadius(36.0f);
                        gradientDrawable5.setColor(iIntValue5);
                        this.val$view.setForeground(gradientDrawable5);
                        break;
                    }
                    break;
                default:
                    if (valueAnimator != null && valueAnimator.getAnimatedValue() != null) {
                        int iIntValue6 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        GradientDrawable gradientDrawable6 = new GradientDrawable();
                        gradientDrawable6.setShape(0);
                        gradientDrawable6.setCornerRadius(36.0f);
                        gradientDrawable6.setColor(iIntValue6);
                        this.val$view.setForeground(gradientDrawable6);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.ViewHolderAnimator$6, reason: invalid class name */
    public final class AnonymousClass6 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ViewHolderAnimator this$0;
        public final /* synthetic */ List val$animatorViewList;
        public final /* synthetic */ IOnAnimationEnd val$callback;
        public final /* synthetic */ int val$size;

        public /* synthetic */ AnonymousClass6(ViewHolderAnimator viewHolderAnimator, IOnAnimationEnd iOnAnimationEnd, int i, List list, int i2) {
            this.$r8$classId = i2;
            this.this$0 = viewHolderAnimator;
            this.val$callback = iOnAnimationEnd;
            this.val$size = i;
            this.val$animatorViewList = list;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i = 1;
            int i2 = 0;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mAnimatorSet.removeAllListeners();
                    this.val$callback.onAnimationEnd();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        for (int i3 = 0; i3 < this.val$size - 1; i3++) {
                            View view = ((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i3)).mView;
                            ViewHolderAnimator.access$200(this.this$0, view);
                            view.setPivotX(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i3)).mPivotX);
                            view.setPivotY(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i3)).mPivotY);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            gradientDrawable.setCornerRadius(36.0f);
                            gradientDrawable.setColor(this.this$0.mContext.getColor(R.color.first_card_black_layer));
                            view.setForeground(gradientDrawable);
                        }
                        ((FlashBackViewAdapter.FlashViewHolder) this.this$0.mAdapter.holderList.get(0)).itemView.setTranslationZ(0.0f);
                        ViewHolderAnimator$6$$ExternalSyntheticLambda0 viewHolderAnimator$6$$ExternalSyntheticLambda0 = new ViewHolderAnimator$6$$ExternalSyntheticLambda0(i2);
                        viewHolderAnimator$6$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$6$$ExternalSyntheticLambda0);
                        break;
                    }
                    break;
                case 1:
                    this.this$0.mAnimatorSet.removeAllListeners();
                    this.val$callback.onAnimationEnd();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        for (int i4 = 0; i4 < this.val$size - 1; i4++) {
                            View view2 = ((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i4)).mView;
                            ViewHolderAnimator.access$200(this.this$0, view2);
                            view2.setPivotX(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i4)).mPivotX);
                            view2.setPivotY(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i4)).mPivotY);
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setShape(0);
                            gradientDrawable2.setCornerRadius(36.0f);
                            gradientDrawable2.setColor(this.this$0.mContext.getColor(R.color.first_card_black_layer));
                            view2.setForeground(gradientDrawable2);
                        }
                        ((FlashBackViewAdapter.FlashViewHolder) this.this$0.mAdapter.holderList.get(0)).itemView.setTranslationZ(0.0f);
                        ViewHolderAnimator$6$$ExternalSyntheticLambda0 viewHolderAnimator$6$$ExternalSyntheticLambda02 = new ViewHolderAnimator$6$$ExternalSyntheticLambda0(i);
                        viewHolderAnimator$6$$ExternalSyntheticLambda02.f$0 = this;
                        VarHandle.storeStoreFence();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$6$$ExternalSyntheticLambda02);
                        break;
                    }
                    break;
                case 2:
                    this.this$0.mAnimatorSet.removeAllListeners();
                    this.val$callback.onAnimationEnd();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        ViewHolderAnimator.access$600(this.this$0);
                        for (int i5 = 0; i5 < this.val$size - 1; i5++) {
                            View view3 = ((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i5)).mView;
                            ViewHolderAnimator.access$200(this.this$0, view3);
                            view3.setPivotX(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i5)).mPivotX);
                            view3.setPivotY(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i5)).mPivotY);
                            GradientDrawable gradientDrawable3 = new GradientDrawable();
                            gradientDrawable3.setShape(0);
                            gradientDrawable3.setCornerRadius(36.0f);
                            gradientDrawable3.setColor(this.this$0.mContext.getColor(R.color.first_card_black_layer));
                            view3.setForeground(gradientDrawable3);
                        }
                        ((FlashBackViewAdapter.FlashViewHolder) this.this$0.mAdapter.holderList.get(0)).itemView.setTranslationZ(0.0f);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.this$0.mManager.getPanelArrowLayout(), MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 0.0f, 0.0f);
                        objectAnimatorOfFloat.setDuration(0L);
                        objectAnimatorOfFloat.start();
                        objectAnimatorOfFloat.addListener(new ViewHolderAnimator$12$1(this));
                        break;
                    }
                    break;
                case 3:
                    this.this$0.mAnimatorSet.removeAllListeners();
                    this.val$callback.onAnimationEnd();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        ViewHolderAnimator.access$600(this.this$0);
                        for (int i6 = 0; i6 < this.val$size - 1; i6++) {
                            View view4 = ((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i6)).mView;
                            ViewHolderAnimator.access$200(this.this$0, view4);
                            view4.setPivotX(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i6)).mPivotX);
                            view4.setPivotY(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i6)).mPivotY);
                            GradientDrawable gradientDrawable4 = new GradientDrawable();
                            gradientDrawable4.setShape(0);
                            gradientDrawable4.setCornerRadius(36.0f);
                            gradientDrawable4.setColor(this.this$0.mContext.getColor(R.color.first_card_black_layer));
                            view4.setForeground(gradientDrawable4);
                        }
                        ((FlashBackViewAdapter.FlashViewHolder) this.this$0.mAdapter.holderList.get(0)).itemView.setTranslationZ(0.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.this$0.mManager.getPanelArrowLayout(), MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0.0f, 0.0f);
                        objectAnimatorOfFloat2.setDuration(0L);
                        objectAnimatorOfFloat2.start();
                        objectAnimatorOfFloat2.addListener(new ViewHolderAnimator$12$1(this, (byte) 0));
                        break;
                    }
                    break;
                case 4:
                    this.this$0.mAnimatorSet.removeAllListeners();
                    this.val$callback.onAnimationEnd();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        ViewHolderAnimator.access$600(this.this$0);
                        for (int i7 = 0; i7 < this.val$size - 1; i7++) {
                            View view5 = ((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i7)).mView;
                            ViewHolderAnimator.access$200(this.this$0, view5);
                            view5.setPivotX(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i7)).mPivotX);
                            view5.setPivotY(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i7)).mPivotY);
                            GradientDrawable gradientDrawable5 = new GradientDrawable();
                            gradientDrawable5.setShape(0);
                            gradientDrawable5.setCornerRadius(36.0f);
                            gradientDrawable5.setColor(this.this$0.mContext.getColor(R.color.first_card_black_layer));
                            view5.setForeground(gradientDrawable5);
                        }
                        ((FlashBackViewAdapter.FlashViewHolder) this.this$0.mAdapter.holderList.get(0)).itemView.setTranslationZ(0.0f);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.this$0.mManager.getPanelArrowLayout(), MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0.0f, 0.0f);
                        objectAnimatorOfFloat3.setDuration(0L);
                        objectAnimatorOfFloat3.start();
                        this.this$0.updatePositionWhenLandscapeLeft();
                        ViewHolderAnimator$6$$ExternalSyntheticLambda0 viewHolderAnimator$6$$ExternalSyntheticLambda03 = new ViewHolderAnimator$6$$ExternalSyntheticLambda0(4);
                        viewHolderAnimator$6$$ExternalSyntheticLambda03.f$0 = this;
                        VarHandle.storeStoreFence();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$6$$ExternalSyntheticLambda03);
                        break;
                    }
                    break;
                default:
                    this.this$0.mAnimatorSet.removeAllListeners();
                    this.val$callback.onAnimationEnd();
                    if (!this.this$0.mManager.isResourceReleased()) {
                        for (int i8 = 0; i8 < this.val$size - 1; i8++) {
                            View view6 = ((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i8)).mView;
                            ViewHolderAnimator.access$200(this.this$0, view6);
                            view6.setPivotX(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i8)).mPivotX);
                            view6.setPivotY(((ExpandCollapseAnimatorView) ((ArrayList) this.val$animatorViewList).get(i8)).mPivotY);
                            GradientDrawable gradientDrawable6 = new GradientDrawable();
                            gradientDrawable6.setShape(0);
                            gradientDrawable6.setCornerRadius(36.0f);
                            gradientDrawable6.setColor(this.this$0.mContext.getColor(R.color.first_card_black_layer));
                            view6.setForeground(gradientDrawable6);
                        }
                        ((FlashBackViewAdapter.FlashViewHolder) this.this$0.mAdapter.holderList.get(0)).itemView.setTranslationZ(0.0f);
                        ViewHolderAnimator$6$$ExternalSyntheticLambda0 viewHolderAnimator$6$$ExternalSyntheticLambda04 = new ViewHolderAnimator$6$$ExternalSyntheticLambda0(5);
                        viewHolderAnimator$6$$ExternalSyntheticLambda04.f$0 = this;
                        VarHandle.storeStoreFence();
                        ViewHolderAnimator.postFrameCallback(viewHolderAnimator$6$$ExternalSyntheticLambda04);
                        break;
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 1:
                    this.this$0.mManager.onPanelViewSizeChanged();
                    super.onAnimationStart(animator);
                    break;
                case 5:
                    this.this$0.mManager.onPanelViewSizeChanged();
                    super.onAnimationStart(animator);
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DelayedAnimator {
        public IOnAnimationEnd callback;
        public String type;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExpandCollapseAnimatorView {
        public final float mPivotX;
        public final float mPivotY;
        public final View mView;

        public ExpandCollapseAnimatorView(float f, float f2, View view) {
            this.mView = view;
            this.mPivotX = f;
            this.mPivotY = f2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IOnMoveAnimationEnd {
        void onAnimationEnd(int i, int i2);

        default void onAnimationStart() {
        }
    }

    public static void access$200(ViewHolderAnimator viewHolderAnimator, View view) {
        viewHolderAnimator.getClass();
        if (view != null) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setTranslationZ(0.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public static void access$600(ViewHolderAnimator viewHolderAnimator) {
        viewHolderAnimator.getClass();
        FlashBackViewAdapter.mFakeSize = 1;
        FlashBackViewAdapter.mUseFake = true;
        viewHolderAnimator.mManager.notifyDataSetChanged();
        FlashViewsWindowManager.getInstance(viewHolderAnimator.mContext).onPanelViewSizeChanged();
    }

    public static float getScaleRate(float f, float f2, int i) {
        return f > f2 ? 1.0f - (i * 0.05f) : ((1.0f - (i * 0.05f)) * f) / f2;
    }

    public static void playItemZoomAnimation(View view, boolean z) {
        float f;
        float f2;
        char c;
        long j;
        float f3;
        float f4;
        if (view == null) {
            return;
        }
        float[] fArr = {0.4f, 0.0f, 0.2f, 1.0f};
        float f5 = 0.9f;
        float f6 = 0.92f;
        if (z) {
            f = 0.9f;
            f2 = 0.92f;
            f5 = 1.0f;
            f6 = 1.0f;
            c = 1;
            j = 200;
            f3 = 1.0f;
            f4 = 0.92f;
        } else {
            fArr = new float[]{0.0f, 0.0f, 0.2f, 1.0f};
            f = 1.0f;
            f2 = 1.0f;
            c = 1;
            j = 295;
            f4 = 1.0f;
            f3 = 0.92f;
        }
        float[] fArr2 = new float[2];
        fArr2[0] = f6;
        fArr2[c] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, fArr2);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(fArr[0], fArr[c], fArr[2], fArr[3]));
        objectAnimatorOfFloat.setDuration(j);
        float[] fArr3 = new float[2];
        fArr3[0] = f3;
        fArr3[c] = f4;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, fArr3);
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(fArr[0], fArr[c], fArr[2], fArr[3]));
        objectAnimatorOfFloat2.setDuration(j);
        float[] fArr4 = new float[2];
        fArr4[0] = f5;
        fArr4[c] = f;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", fArr4);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
        objectAnimatorOfFloat3.setDuration(j);
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        animatorArr[0] = objectAnimatorOfFloat;
        animatorArr[c] = objectAnimatorOfFloat2;
        animatorSet.playTogether(animatorArr);
        animatorSet.start();
    }

    public static void postFrameCallback(Choreographer.FrameCallback frameCallback) {
        Choreographer choreographer = Choreographer.getInstance();
        if (choreographer != null) {
            choreographer.postFrameCallback(frameCallback);
        }
    }

    public static void topIconStateChangeAnimation(final View view, final boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
            view.setAlpha(0.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.flashback.manager.panel.ViewHolderAnimator.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (z) {
                    return;
                }
                view.setVisibility(8);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.start();
    }

    public final void collapsePanelViewAnimator(IOnAnimationEnd iOnAnimationEnd) {
        if (this.mAnimatorSet.isRunning() && this.mAnimatorSet.getTotalDuration() - this.mAnimatorSet.getCurrentPlayTime() > 0) {
            storeDelayedAnimator(iOnAnimationEnd, "collapse");
            return;
        }
        this.mManager.setExpanded(false);
        ViewHolderAnimator$$ExternalSyntheticLambda0 viewHolderAnimator$$ExternalSyntheticLambda0 = new ViewHolderAnimator$$ExternalSyntheticLambda0(1);
        viewHolderAnimator$$ExternalSyntheticLambda0.f$0 = this;
        viewHolderAnimator$$ExternalSyntheticLambda0.f$1 = iOnAnimationEnd;
        VarHandle.storeStoreFence();
        postFrameCallback(viewHolderAnimator$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void collapsePanelViewAnimatorForPortrait(IOnAnimationEnd iOnAnimationEnd) {
        FlashBackViewAdapter flashBackViewAdapter = this.mAdapter;
        View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
        float y = view.getY();
        float height = view.getHeight();
        float width = view.getWidth();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Object[] objArr = false;
        int showingViewSize = flashBackViewAdapter.getShowingViewSize();
        FlashViewsWindowManager flashViewsWindowManager = this.mManager;
        arrayList.add(getArrowAnimator(flashViewsWindowManager.getPanelState()));
        ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView.setTranslationZ(0.005f);
        int i = 1;
        while (i < showingViewSize) {
            FlashBackViewAdapter.FlashViewHolder flashViewHolder = (FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i));
            if (flashViewHolder == null) {
                break;
            }
            View view2 = flashViewHolder.itemView;
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(this.mContext.getColor(R.color.first_card_black_layer), this.mContext.getColor(getColorForLayer(i)));
            Object[] objArr2 = objArr;
            FlashBackViewAdapter flashBackViewAdapter2 = flashBackViewAdapter;
            int i2 = showingViewSize;
            valueAnimatorOfArgb.setDuration(400L).setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(1);
            anonymousClass5.val$view = view2;
            VarHandle.storeStoreFence();
            valueAnimatorOfArgb.addUpdateListener(anonymousClass5);
            valueAnimatorOfArgb.start();
            float f = i;
            view2.setTranslationZ((5.0f - f) / 1000.0f);
            arrayList2.add(new ExpandCollapseAnimatorView(view2.getPivotX(), view2.getPivotY(), view2));
            view2.setPivotX(0.0f);
            view2.setPivotY(0.0f);
            float height2 = view2.getHeight();
            float width2 = view2.getWidth();
            float[] fArr = new float[2];
            fArr[objArr2 == true ? 1 : 0] = 1.0f;
            fArr[1] = 1.0f - (f * 0.05f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", fArr);
            float f2 = y;
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat);
            float scaleRate = getScaleRate(width, width2, i);
            float[] fArr2 = new float[2];
            fArr2[objArr2 == true ? 1 : 0] = 1.0f;
            fArr2[1] = scaleRate;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, fArr2);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
            objectAnimatorOfFloat2.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat2);
            float scaleRate2 = getScaleRate(height, height2, i);
            float[] fArr3 = new float[2];
            fArr3[objArr2 == true ? 1 : 0] = 1.0f;
            fArr3[1] = scaleRate2;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, fArr3);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
            objectAnimatorOfFloat3.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat3);
            float y2 = f2 - view2.getY();
            float[] fArr4 = new float[2];
            fArr4[objArr2 == true ? 1 : 0] = 0.0f;
            fArr4[1] = y2;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fArr4);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat4);
            objectAnimatorOfFloat4.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat4);
            float[] fArr5 = new float[2];
            fArr5[objArr2 == true ? 1 : 0] = 0.0f;
            fArr5[1] = ((f * width) * 0.05f) / 2.0f;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, fArr5);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat5);
            objectAnimatorOfFloat5.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat5);
            View panelArrowLayout = flashViewsWindowManager.getPanelArrowLayout();
            if (i == i2 - 1 && panelArrowLayout != null) {
                float y3 = ((f2 - view2.getY()) + height) - height2;
                float[] fArr6 = new float[2];
                fArr6[objArr2 == true ? 1 : 0] = 0.0f;
                fArr6[1] = y3;
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(panelArrowLayout, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fArr6);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat6);
                objectAnimatorOfFloat6.setDuration(380L);
                arrayList.add(objectAnimatorOfFloat6);
            }
            i++;
            objArr = objArr2 == true ? 1 : 0;
            flashBackViewAdapter = flashBackViewAdapter2;
            showingViewSize = i2;
            y = f2;
        }
        int i3 = showingViewSize;
        AnimatorSet animatorSet = new AnimatorSet();
        this.mAnimatorSet = animatorSet;
        animatorSet.playTogether(arrayList);
        this.mAnimatorSet.removeAllListeners();
        this.mAnimatorSet.addListener(new AnonymousClass6(this, iOnAnimationEnd, i3, arrayList2, 2));
        this.mAnimatorSet.start();
    }

    public final void expandPanelViewAnimator(IOnAnimationEnd iOnAnimationEnd) {
        FlashViewsWindowManager flashViewsWindowManager = this.mManager;
        if (this.mAnimatorSet.isRunning() && this.mAnimatorSet.getTotalDuration() - this.mAnimatorSet.getCurrentPlayTime() > 0) {
            storeDelayedAnimator(iOnAnimationEnd, "expand");
            return;
        }
        flashViewsWindowManager.setExpanded(true);
        flashViewsWindowManager.onPanelViewSizeChanged();
        ViewHolderAnimator$$ExternalSyntheticLambda0 viewHolderAnimator$$ExternalSyntheticLambda0 = new ViewHolderAnimator$$ExternalSyntheticLambda0(0);
        viewHolderAnimator$$ExternalSyntheticLambda0.f$0 = this;
        viewHolderAnimator$$ExternalSyntheticLambda0.f$1 = iOnAnimationEnd;
        VarHandle.storeStoreFence();
        postFrameCallback(viewHolderAnimator$$ExternalSyntheticLambda0);
    }

    public final void expandPanelViewAnimatorForPortrait(IOnAnimationEnd iOnAnimationEnd) {
        int i;
        int iDipToPixel;
        char c;
        char c2;
        ViewHolderAnimator viewHolderAnimator = this;
        FlashBackViewAdapter flashBackViewAdapter = viewHolderAnimator.mAdapter;
        View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
        float y = view.getY();
        float height = view.getHeight();
        float width = view.getWidth();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        FlashViewsWindowManager flashViewsWindowManager = viewHolderAnimator.mManager;
        View panelView = flashViewsWindowManager.getPanelView();
        if (panelView == null) {
            return;
        }
        int i2 = panelView.getLocationOnScreen()[1];
        Point pointCalculatePanelSize = flashViewsWindowManager.calculatePanelSize(DisplayConfigurationManager.getDisplayOrientation());
        if (DisplayConfigurationManager.isPortrait()) {
            iDipToPixel = FlashViewUtil.dipToPixel(68, viewHolderAnimator.mContext) + ((i2 + pointCalculatePanelSize.y) - viewHolderAnimator.mScreenSize.height());
            if (iDipToPixel <= 0) {
                iDipToPixel = 0;
            }
            i = 1;
        } else {
            boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
            boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
            i = 1;
            boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(viewHolderAnimator.mContext);
            if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode) ? (iDipToPixel = FlashViewUtil.dipToPixel(68, viewHolderAnimator.mContext) + ((i2 + pointCalculatePanelSize.y) - viewHolderAnimator.mScreenSize.height())) <= 0 : (iDipToPixel = FlashViewUtil.dipToPixel(12, viewHolderAnimator.mContext) + ((i2 + pointCalculatePanelSize.x) - viewHolderAnimator.mScreenSize.width())) <= 0) {
                iDipToPixel = 0;
            }
        }
        float f = iDipToPixel;
        float f2 = 0.0f;
        int i3 = 0;
        if (f > 0.0f) {
            float translationY = panelView.getTranslationY();
            float[] fArr = new float[2];
            fArr[0] = translationY;
            fArr[i] = translationY - f;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(panelView, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fArr);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat);
        }
        arrayList.add(viewHolderAnimator.getArrowAnimator(flashViewsWindowManager.getPanelState()));
        int showingViewSize = flashBackViewAdapter.getShowingViewSize();
        ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView.setTranslationZ(0.005f);
        int i4 = i;
        while (i4 < showingViewSize) {
            FlashBackViewAdapter.FlashViewHolder flashViewHolder = (FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i4));
            if (flashViewHolder == null) {
                break;
            }
            View view2 = flashViewHolder.itemView;
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(viewHolderAnimator.mContext.getColor(viewHolderAnimator.getColorForLayer(i4)), viewHolderAnimator.mContext.getColor(R.color.first_card_black_layer));
            FlashBackViewAdapter flashBackViewAdapter2 = flashBackViewAdapter;
            int i5 = showingViewSize;
            float f3 = y;
            valueAnimatorOfArgb.setDuration(400L).setInterpolator(new PathInterpolator(0.3f, f2, 0.1f, 1.0f));
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(i3);
            anonymousClass5.val$view = view2;
            VarHandle.storeStoreFence();
            valueAnimatorOfArgb.addUpdateListener(anonymousClass5);
            valueAnimatorOfArgb.start();
            float f4 = i4;
            view2.setTranslationZ((5.0f - f4) / 1000.0f);
            float height2 = view2.getHeight();
            float width2 = view2.getWidth();
            arrayList2.add(new ExpandCollapseAnimatorView(view2.getPivotX(), view2.getPivotY(), view2));
            view2.setPivotX(0.5f);
            view2.setPivotY(height2);
            float[] fArr2 = new float[2];
            fArr2[0] = 1.0f - (f4 * 0.05f);
            fArr2[i] = 1.0f;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", fArr2);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
            objectAnimatorOfFloat2.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat2);
            float[] fArr3 = new float[2];
            fArr3[0] = getScaleRate(width, width2, i4);
            fArr3[i] = 1.0f;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, fArr3);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
            float f5 = width;
            objectAnimatorOfFloat3.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat3);
            float[] fArr4 = new float[2];
            fArr4[0] = getScaleRate(height, height2, i4);
            fArr4[i] = 1.0f;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, fArr4);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat4);
            objectAnimatorOfFloat4.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat4);
            float[] fArr5 = new float[2];
            fArr5[0] = -getTranslationPathForExpand(i4, i);
            fArr5[i] = 0.0f;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fArr5);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat5);
            objectAnimatorOfFloat5.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat5);
            float[] fArr6 = new float[2];
            fArr6[0] = ((f5 * f4) * 0.05f) / 2.0f;
            fArr6[i] = 0.0f;
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, fArr6);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat6);
            objectAnimatorOfFloat6.setDuration(400L);
            arrayList.add(objectAnimatorOfFloat6);
            View panelArrowLayout = flashViewsWindowManager.getPanelArrowLayout();
            if (i4 != i5 - 1 || panelArrowLayout == null) {
                width = f5;
                c = 39322;
                c2 = 2;
                i3 = 0;
                i = 1;
            } else {
                c2 = 2;
                i3 = 0;
                i = 1;
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(panelArrowLayout, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, ((f3 - view2.getY()) + height) - height2, 0.0f);
                c = 39322;
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat7);
                width = f5;
                objectAnimatorOfFloat7.setDuration(400L);
                arrayList.add(objectAnimatorOfFloat7);
            }
            i4++;
            viewHolderAnimator = this;
            flashBackViewAdapter = flashBackViewAdapter2;
            showingViewSize = i5;
            y = f3;
            f2 = 0.0f;
        }
        ViewHolderAnimator viewHolderAnimator2 = viewHolderAnimator;
        int i6 = showingViewSize;
        AnimatorSet animatorSet = new AnimatorSet();
        viewHolderAnimator2.mAnimatorSet = animatorSet;
        animatorSet.playTogether(arrayList);
        viewHolderAnimator2.mAnimatorSet.removeAllListeners();
        viewHolderAnimator2.mAnimatorSet.addListener(new AnonymousClass6(this, iOnAnimationEnd, i6, arrayList2, 0));
        this.mAnimatorSet.start();
    }

    public final ObjectAnimator getArrowAnimator(int i) {
        FlashViewsWindowManager flashViewsWindowManager = this.mManager;
        ImageView panelArrowBtn = flashViewsWindowManager.getPanelArrowBtn(i);
        float currentRotation = flashViewsWindowManager.getCurrentRotation(i);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(panelArrowBtn, "rotation", currentRotation - 180.0f, currentRotation);
        objectAnimatorOfFloat.setDuration(400L);
        return objectAnimatorOfFloat;
    }

    public final int getColorForLayer(int i) {
        Integer num = (Integer) this.mBlackLayerForCard.get(Integer.valueOf(i));
        return num == null ? R.color.second_card_black_layer : num.intValue();
    }

    public final int getTranslationPathForExpand(int i, int i2) {
        int height;
        int flashViewsMargin;
        FlashBackViewAdapter flashBackViewAdapter = this.mAdapter;
        if (i <= 0 || i >= flashBackViewAdapter.holderList.size()) {
            return -1;
        }
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mContext);
        int i3 = 0;
        for (int i4 = 1; i4 <= i; i4++) {
            View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i4))).itemView;
            if (i2 == 1) {
                height = view.getHeight() + i3;
                flashViewsMargin = DisplayConfigurationManager.getFlashViewsMargin();
            } else if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
                height = view.getHeight() + i3;
                flashViewsMargin = DisplayConfigurationManager.getFlashViewsMargin();
            } else {
                height = view.getWidth() + i3;
                flashViewsMargin = DisplayConfigurationManager.getFlashViewsMargin();
            }
            i3 = flashViewsMargin + height;
        }
        return i3;
    }

    public final boolean isLeftArrow() {
        return this.mManager.getPanelState() == 10000;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void moveViewAnimator(final int r21, final int r22, final com.oplus.flashback.manager.panel.ViewHolderAnimator.IOnMoveAnimationEnd r23) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.panel.ViewHolderAnimator.moveViewAnimator(int, int, com.oplus.flashback.manager.panel.ViewHolderAnimator$IOnMoveAnimationEnd):void");
    }

    public final void startDelayedAnimator() {
        if (this.mDelayedAnimatorList.isEmpty()) {
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d("ViewHolderAnimator", "startDelayedAnimator: return cuz null");
                return;
            }
            return;
        }
        if (this.mAnimatorSet.isRunning()) {
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d("ViewHolderAnimator", "startDelayedAnimator: return cuz set running");
                return;
            }
            return;
        }
        DelayedAnimator delayedAnimator = (DelayedAnimator) this.mDelayedAnimatorList.remove(r0.size() - 1);
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d("ViewHolderAnimator", "startDelayedAnimator: type = ".concat(delayedAnimator.type));
        }
        String str = delayedAnimator.type;
        IOnAnimationEnd iOnAnimationEnd = delayedAnimator.callback;
        if (str.equals("expand")) {
            expandPanelViewAnimator(iOnAnimationEnd);
        } else if (str.equals("collapse")) {
            collapsePanelViewAnimator(iOnAnimationEnd);
        } else if (LogUtils.DEBUG_ALL) {
            LogUtils.d("ViewHolderAnimator", "startDelayedAnimator, not start cuz type unknown !!");
        }
    }

    public final void startViewRemovedAnimationForPortrait(FlashViewsWindowManager$$ExternalSyntheticLambda11 flashViewsWindowManager$$ExternalSyntheticLambda11) {
        FlashBackViewAdapter flashBackViewAdapter = this.mAdapter;
        View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
        View view2 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(1)).itemView;
        int iDipToPixel = FlashViewUtil.dipToPixel(view.getHeight() == view2.getHeight() ? 28 : 50);
        float f = -(DisplayConfigurationManager.getFlashViewsMargin() + view.getHeight());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
        objectAnimatorOfFloat.setStartDelay(100L);
        objectAnimatorOfFloat.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
        objectAnimatorOfFloat3.setDuration(400L);
        float f2 = iDipToPixel;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f2, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat4);
        objectAnimatorOfFloat4.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 0.0f, f2);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat5);
        objectAnimatorOfFloat5.setStartDelay(200L);
        objectAnimatorOfFloat5.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat6);
        objectAnimatorOfFloat6.setDuration(350L);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat7);
        objectAnimatorOfFloat7.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat8);
        objectAnimatorOfFloat8.setDuration(550L);
        float f3 = f + f2;
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f, f3);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat9);
        objectAnimatorOfFloat9.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f3, f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.52f, 0.46f, 1.0f, objectAnimatorOfFloat10);
        objectAnimatorOfFloat10.setStartDelay(200L);
        objectAnimatorOfFloat10.setDuration(350L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10);
        animatorSet.removeAllListeners();
        animatorSet.addListener(new AnonymousClass23(animatorSet, flashViewsWindowManager$$ExternalSyntheticLambda11, view2, view));
        animatorSet.start();
    }

    public final void startViewRemovedAnimationWithExpandForPortrait(int i, int i2, FlashViewsWindowManager$$ExternalSyntheticLambda11 flashViewsWindowManager$$ExternalSyntheticLambda11) {
        int i3;
        FlashBackViewAdapter flashBackViewAdapter = this.mAdapter;
        View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i))).itemView;
        int flashViewsMargin = DisplayConfigurationManager.getFlashViewsMargin() + view.getHeight();
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(300L);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.9f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(300L);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.9f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
        objectAnimatorOfFloat3.setDuration(300L);
        arrayList.add(objectAnimatorOfFloat3);
        int i4 = 1;
        int i5 = i + 1;
        while (true) {
            i3 = i4;
            if (i5 >= i2) {
                break;
            }
            View view2 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i5))).itemView;
            float[] fArr = new float[2];
            fArr[0] = 0.0f;
            fArr[i3] = -flashViewsMargin;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fArr);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat4);
            objectAnimatorOfFloat4.setDuration(400L);
            AnonymousClass17 anonymousClass17 = new AnonymousClass17(0);
            anonymousClass17.this$0 = this;
            anonymousClass17.val$v = view2;
            VarHandle.storeStoreFence();
            objectAnimatorOfFloat4.addListener(anonymousClass17);
            arrayList.add(objectAnimatorOfFloat4);
            i5++;
            i4 = i3;
        }
        View panelArrowLayout = this.mManager.getPanelArrowLayout();
        if (panelArrowLayout != null) {
            float[] fArr2 = new float[2];
            fArr2[0] = 0.0f;
            fArr2[i3] = -flashViewsMargin;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(panelArrowLayout, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fArr2);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat5);
            objectAnimatorOfFloat5.setDuration(400L);
            AnonymousClass17 anonymousClass172 = new AnonymousClass17(i3);
            anonymousClass172.this$0 = this;
            anonymousClass172.val$v = panelArrowLayout;
            VarHandle.storeStoreFence();
            objectAnimatorOfFloat5.addListener(anonymousClass172);
            arrayList.add(objectAnimatorOfFloat5);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        AnonymousClass19 anonymousClass19 = new AnonymousClass19();
        anonymousClass19.this$0 = this;
        anonymousClass19.val$removeView = view;
        anonymousClass19.val$callback = flashViewsWindowManager$$ExternalSyntheticLambda11;
        VarHandle.storeStoreFence();
        animatorSet.addListener(anonymousClass19);
        animatorSet.start();
    }

    public final void storeDelayedAnimator(IOnAnimationEnd iOnAnimationEnd, String str) {
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d("ViewHolderAnimator", "storeDelayedAnimator type = ".concat(str));
        }
        if (this.mAnimatorSet.getTotalDuration() - this.mAnimatorSet.getCurrentPlayTime() <= 0) {
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d("ViewHolderAnimator", "storeDelayedAnimator delta < 0");
                return;
            }
            return;
        }
        if (!this.mDelayedAnimatorList.isEmpty() && this.mDelayedAnimatorList.size() > 0) {
            for (int i = 0; i < this.mDelayedAnimatorList.size(); i++) {
                if (((DelayedAnimator) this.mDelayedAnimatorList.get(i)).type.equals(str)) {
                    if (LogUtils.DEBUG_ALL) {
                        LogUtils.d("ViewHolderAnimator", "storeDelayedAnimator skip store cuz type already exist!");
                        return;
                    }
                    return;
                }
            }
        }
        ArrayList arrayList = this.mDelayedAnimatorList;
        DelayedAnimator delayedAnimator = new DelayedAnimator();
        delayedAnimator.callback = iOnAnimationEnd;
        delayedAnimator.type = str;
        arrayList.add(delayedAnimator);
    }

    public final void switchAnimator(IOnAnimationEnd iOnAnimationEnd) {
        FlashBackViewAdapter flashBackViewAdapter = this.mAdapter;
        FlashViewsWindowManager flashViewsWindowManager = this.mManager;
        if (DisplayConfigurationManager.isPortrait()) {
            switchAnimatorForPortrait(iOnAnimationEnd);
            return;
        }
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mContext);
        if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
            switchAnimatorForPortrait(iOnAnimationEnd);
            return;
        }
        if (!isLeftArrow()) {
            int size = flashViewsWindowManager.getRecyclerViewList().size();
            int size2 = flashBackViewAdapter.holderList.size();
            if (size <= 1 || size2 <= 1) {
                iOnAnimationEnd.onAnimationEnd();
                return;
            }
            if (flashViewsWindowManager.getFlashMoveTopPopup() != null) {
                flashViewsWindowManager.getFlashMoveTopPopup().setVisibility(8);
            }
            View panelArrowLayout = flashViewsWindowManager.getPanelArrowLayout();
            if (panelArrowLayout != null) {
                panelArrowLayout.setVisibility(4);
            }
            View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
            View view2 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(1)).itemView;
            if (view2.getWidth() == view.getWidth()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
                objectAnimatorOfFloat.setStartDelay(100L);
                objectAnimatorOfFloat.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
                objectAnimatorOfFloat2.setDuration(400L);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
                objectAnimatorOfFloat3.setDuration(400L);
                float f = -(view.getWidth() + 36.0f);
                float f2 = f + 0.0f;
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, f2, FlashViewUtil.dipToPixel(28) + f + 0.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat4);
                objectAnimatorOfFloat4.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, FlashViewUtil.dipToPixel(28) + f + 0.0f, f2);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat5);
                objectAnimatorOfFloat5.setStartDelay(200L);
                objectAnimatorOfFloat5.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat6);
                objectAnimatorOfFloat6.setDuration(350L);
                ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat7);
                objectAnimatorOfFloat7.setDuration(550L);
                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat8);
                objectAnimatorOfFloat8.setDuration(550L);
                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0.0f, FlashViewUtil.dipToPixel(-28) + 0.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat9);
                objectAnimatorOfFloat9.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, FlashViewUtil.dipToPixel(-28) + 0.0f, 0.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.52f, 0.46f, 1.0f, objectAnimatorOfFloat10);
                objectAnimatorOfFloat10.setStartDelay(200L);
                objectAnimatorOfFloat10.setDuration(350L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10);
                animatorSet.removeAllListeners();
                animatorSet.addListener(new AnonymousClass25(this, animatorSet, iOnAnimationEnd, panelArrowLayout, view, view2, 2));
                animatorSet.start();
                return;
            }
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat11);
            objectAnimatorOfFloat11.setStartDelay(115L);
            objectAnimatorOfFloat11.setDuration(345L);
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat12);
            objectAnimatorOfFloat12.setDuration(460L);
            ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat13);
            objectAnimatorOfFloat13.setDuration(460L);
            float f3 = -(view.getWidth() + 36.0f);
            float f4 = f3 + 0.0f;
            ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, f4, FlashViewUtil.dipToPixel(-28) + f3 + 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat14);
            objectAnimatorOfFloat14.setDuration(230L);
            ObjectAnimator objectAnimatorOfFloat15 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, FlashViewUtil.dipToPixel(-28) + f3 + 0.0f, f4);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat15);
            objectAnimatorOfFloat15.setStartDelay(230L);
            objectAnimatorOfFloat15.setDuration(230L);
            ObjectAnimator objectAnimatorOfFloat16 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat16);
            objectAnimatorOfFloat16.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat17 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat17);
            objectAnimatorOfFloat17.setDuration(633L);
            ObjectAnimator objectAnimatorOfFloat18 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat18);
            objectAnimatorOfFloat18.setDuration(633L);
            ObjectAnimator objectAnimatorOfFloat19 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0.0f, FlashViewUtil.dipToPixel(50) + 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat19);
            objectAnimatorOfFloat19.setDuration(230L);
            ObjectAnimator objectAnimatorOfFloat20 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, FlashViewUtil.dipToPixel(50) + 0.0f, 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.53f, 0.46f, 1.0f, objectAnimatorOfFloat20);
            objectAnimatorOfFloat20.setStartDelay(230L);
            objectAnimatorOfFloat20.setDuration(400L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat11, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14, objectAnimatorOfFloat15, objectAnimatorOfFloat15, objectAnimatorOfFloat16, objectAnimatorOfFloat17, objectAnimatorOfFloat18, objectAnimatorOfFloat19, objectAnimatorOfFloat20);
            animatorSet2.removeAllListeners();
            animatorSet2.addListener(new AnonymousClass25(this, animatorSet2, iOnAnimationEnd, panelArrowLayout, view, view2, 3));
            animatorSet2.start();
            return;
        }
        View panelView = flashViewsWindowManager.getPanelView();
        if (panelView == null) {
            return;
        }
        if (FlashViewUtil.getDisplayBounds(flashViewsWindowManager.getWindowManager()) != null) {
            flashViewsWindowManager.updatePanelViewPosition((r6.right - DisplayConfigurationManager.getAlignValue()) - flashViewsWindowManager.calculatePanelSize(2).x, panelView.getTranslationY());
        }
        int size3 = flashViewsWindowManager.getRecyclerViewList().size();
        int size4 = flashBackViewAdapter.holderList.size();
        if (size3 <= 1 || size4 <= 1) {
            iOnAnimationEnd.onAnimationEnd();
            return;
        }
        if (flashViewsWindowManager.getFlashMoveTopPopup() != null) {
            flashViewsWindowManager.getFlashMoveTopPopup().setVisibility(8);
        }
        View panelArrowLayout2 = flashViewsWindowManager.getPanelArrowLayout();
        if (panelArrowLayout2 != null) {
            panelArrowLayout2.setVisibility(4);
        }
        View view3 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
        View view4 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(1)).itemView;
        if (view4.getWidth() == view3.getWidth()) {
            ObjectAnimator objectAnimatorOfFloat21 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat21);
            objectAnimatorOfFloat21.setStartDelay(100L);
            objectAnimatorOfFloat21.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat22 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat22);
            objectAnimatorOfFloat22.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat23 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat23);
            objectAnimatorOfFloat23.setDuration(400L);
            float width = view3.getWidth() + 36.0f;
            float f5 = width + 0.0f;
            ObjectAnimator objectAnimatorOfFloat24 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, f5, FlashViewUtil.dipToPixel(-28) + width + 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat24);
            objectAnimatorOfFloat24.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat25 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, FlashViewUtil.dipToPixel(-28) + width + 0.0f, f5);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat25);
            objectAnimatorOfFloat25.setStartDelay(200L);
            objectAnimatorOfFloat25.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat26 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat26);
            objectAnimatorOfFloat26.setDuration(350L);
            ObjectAnimator objectAnimatorOfFloat27 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat27);
            objectAnimatorOfFloat27.setDuration(550L);
            ObjectAnimator objectAnimatorOfFloat28 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat28);
            objectAnimatorOfFloat28.setDuration(550L);
            ObjectAnimator objectAnimatorOfFloat29 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0.0f, FlashViewUtil.dipToPixel(28) + 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat29);
            objectAnimatorOfFloat29.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat30 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, FlashViewUtil.dipToPixel(28) + 0.0f, 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.52f, 0.46f, 1.0f, objectAnimatorOfFloat30);
            objectAnimatorOfFloat30.setStartDelay(200L);
            objectAnimatorOfFloat30.setDuration(350L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(objectAnimatorOfFloat21, objectAnimatorOfFloat22, objectAnimatorOfFloat23, objectAnimatorOfFloat24, objectAnimatorOfFloat25, objectAnimatorOfFloat25, objectAnimatorOfFloat26, objectAnimatorOfFloat27, objectAnimatorOfFloat28, objectAnimatorOfFloat29, objectAnimatorOfFloat30);
            animatorSet3.removeAllListeners();
            animatorSet3.addListener(new AnonymousClass25(this, animatorSet3, iOnAnimationEnd, panelArrowLayout2, view3, view4, 4));
            animatorSet3.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat31 = ObjectAnimator.ofFloat(view4, "alpha", 1.0f, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat31);
        objectAnimatorOfFloat31.setStartDelay(115L);
        objectAnimatorOfFloat31.setDuration(345L);
        ObjectAnimator objectAnimatorOfFloat32 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat32);
        objectAnimatorOfFloat32.setDuration(460L);
        ObjectAnimator objectAnimatorOfFloat33 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat33);
        objectAnimatorOfFloat33.setDuration(460L);
        float width2 = view3.getWidth() + 36.0f;
        float f6 = width2 + 0.0f;
        ObjectAnimator objectAnimatorOfFloat34 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, f6, FlashViewUtil.dipToPixel(-28) + width2 + 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat34);
        objectAnimatorOfFloat34.setDuration(230L);
        ObjectAnimator objectAnimatorOfFloat35 = ObjectAnimator.ofFloat(view4, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, FlashViewUtil.dipToPixel(-28) + width2 + 0.0f, f6);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat35);
        objectAnimatorOfFloat35.setStartDelay(230L);
        objectAnimatorOfFloat35.setDuration(230L);
        ObjectAnimator objectAnimatorOfFloat36 = ObjectAnimator.ofFloat(view3, "alpha", 0.0f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat36);
        objectAnimatorOfFloat36.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat37 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat37);
        objectAnimatorOfFloat37.setDuration(633L);
        ObjectAnimator objectAnimatorOfFloat38 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat38);
        objectAnimatorOfFloat38.setDuration(633L);
        ObjectAnimator objectAnimatorOfFloat39 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0.0f - DisplayConfigurationManager.getArrowWidth(), (FlashViewUtil.dipToPixel(50) + 0.0f) - DisplayConfigurationManager.getArrowWidth());
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat39);
        objectAnimatorOfFloat39.setDuration(230L);
        ObjectAnimator objectAnimatorOfFloat40 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, (FlashViewUtil.dipToPixel(50) + 0.0f) - DisplayConfigurationManager.getArrowWidth(), 0.0f - DisplayConfigurationManager.getArrowWidth());
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.53f, 0.46f, 1.0f, objectAnimatorOfFloat40);
        objectAnimatorOfFloat40.setStartDelay(230L);
        objectAnimatorOfFloat40.setDuration(400L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(objectAnimatorOfFloat31, objectAnimatorOfFloat32, objectAnimatorOfFloat33, objectAnimatorOfFloat34, objectAnimatorOfFloat35, objectAnimatorOfFloat35, objectAnimatorOfFloat36, objectAnimatorOfFloat37, objectAnimatorOfFloat38, objectAnimatorOfFloat39, objectAnimatorOfFloat40);
        animatorSet4.removeAllListeners();
        animatorSet4.addListener(new AnonymousClass25(this, animatorSet4, iOnAnimationEnd, panelArrowLayout2, view3, view4, 5));
        animatorSet4.start();
    }

    public final void switchAnimatorForPortrait(IOnAnimationEnd iOnAnimationEnd) {
        FlashViewsWindowManager flashViewsWindowManager = this.mManager;
        int size = flashViewsWindowManager.getRecyclerViewList().size();
        FlashBackViewAdapter flashBackViewAdapter = this.mAdapter;
        int size2 = flashBackViewAdapter.holderList.size();
        if (size <= 1 || size2 <= 1) {
            iOnAnimationEnd.onAnimationEnd();
            return;
        }
        if (flashViewsWindowManager.getFlashMoveTopPopup() != null) {
            flashViewsWindowManager.getFlashMoveTopPopup().setVisibility(8);
        }
        View panelArrowLayout = flashViewsWindowManager.getPanelArrowLayout();
        if (panelArrowLayout != null) {
            panelArrowLayout.setVisibility(4);
        }
        View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(0)).itemView;
        View view2 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(1)).itemView;
        if (view2.getHeight() == view.getHeight()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
            objectAnimatorOfFloat.setStartDelay(100L);
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
            objectAnimatorOfFloat2.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
            objectAnimatorOfFloat3.setDuration(400L);
            float f = -(view.getHeight() + 36.0f);
            float f2 = f + 0.0f;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f2, FlashViewUtil.dipToPixel(-28) + f + 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat4);
            objectAnimatorOfFloat4.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, FlashViewUtil.dipToPixel(-28) + f + 0.0f, f2);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat5);
            objectAnimatorOfFloat5.setStartDelay(200L);
            objectAnimatorOfFloat5.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat6);
            objectAnimatorOfFloat6.setDuration(350L);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat7);
            objectAnimatorOfFloat7.setDuration(550L);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat8);
            objectAnimatorOfFloat8.setDuration(550L);
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 0.0f, FlashViewUtil.dipToPixel(28) + 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat9);
            objectAnimatorOfFloat9.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, FlashViewUtil.dipToPixel(28) + 0.0f, 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.52f, 0.46f, 1.0f, objectAnimatorOfFloat10);
            objectAnimatorOfFloat10.setStartDelay(200L);
            objectAnimatorOfFloat10.setDuration(350L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10);
            animatorSet.removeAllListeners();
            animatorSet.addListener(new AnonymousClass25(this, animatorSet, iOnAnimationEnd, panelArrowLayout, view, view2, 0));
            animatorSet.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat11);
        objectAnimatorOfFloat11.setStartDelay(115L);
        objectAnimatorOfFloat11.setDuration(345L);
        ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_X, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat12);
        objectAnimatorOfFloat12.setDuration(460L);
        ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 1.0f, 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat13);
        objectAnimatorOfFloat13.setDuration(460L);
        float f3 = -(view.getHeight() + 36.0f);
        float f4 = f3 + 0.0f;
        ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f4, FlashViewUtil.dipToPixel(-28) + f3 + 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.45f, 0.0f, 0.34f, 0.9f, objectAnimatorOfFloat14);
        objectAnimatorOfFloat14.setDuration(230L);
        ObjectAnimator objectAnimatorOfFloat15 = ObjectAnimator.ofFloat(view2, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, FlashViewUtil.dipToPixel(-28) + f3 + 0.0f, f4);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.23f, 0.04f, 0.54f, 1.0f, objectAnimatorOfFloat15);
        objectAnimatorOfFloat15.setStartDelay(230L);
        objectAnimatorOfFloat15.setDuration(230L);
        ObjectAnimator objectAnimatorOfFloat16 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat16);
        objectAnimatorOfFloat16.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat17 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat17);
        objectAnimatorOfFloat17.setDuration(633L);
        ObjectAnimator objectAnimatorOfFloat18 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.8f, 1.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat18);
        objectAnimatorOfFloat18.setDuration(633L);
        ObjectAnimator objectAnimatorOfFloat19 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, 0.0f, FlashViewUtil.dipToPixel(50) + 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.51f, 0.0f, 0.49f, 0.58f, objectAnimatorOfFloat19);
        objectAnimatorOfFloat19.setDuration(230L);
        ObjectAnimator objectAnimatorOfFloat20 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, FlashViewUtil.dipToPixel(50) + 0.0f, 0.0f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.18f, 0.53f, 0.46f, 1.0f, objectAnimatorOfFloat20);
        objectAnimatorOfFloat20.setStartDelay(230L);
        objectAnimatorOfFloat20.setDuration(400L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat11, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14, objectAnimatorOfFloat15, objectAnimatorOfFloat15, objectAnimatorOfFloat16, objectAnimatorOfFloat17, objectAnimatorOfFloat18, objectAnimatorOfFloat19, objectAnimatorOfFloat20);
        animatorSet2.removeAllListeners();
        animatorSet2.addListener(new AnonymousClass25(this, animatorSet2, iOnAnimationEnd, panelArrowLayout, view, view2, 1));
        animatorSet2.start();
    }

    public final void updatePositionWhenLandscapeLeft() {
        Rect displayBounds;
        FlashViewsWindowManager flashViewsWindowManager = this.mManager;
        View panelView = flashViewsWindowManager.getPanelView();
        if (panelView == null || (displayBounds = FlashViewUtil.getDisplayBounds(flashViewsWindowManager.getWindowManager())) == null) {
            return;
        }
        flashViewsWindowManager.updatePanelViewPosition(DisplayConfigurationManager.getArrowWidth() + ((displayBounds.right - DisplayConfigurationManager.getAlignValue()) - flashViewsWindowManager.calculatePanelSize(2).x), panelView.getTranslationY());
    }
}
