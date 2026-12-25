package com.oplus.flashback.manager.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Vibrator;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.slideview.COUISlideDeleteAnimation$$ExternalSyntheticOutline0;
import com.oplus.flashback.animation.FlashPhysicalAnimator;
import com.oplus.flashback.animation.FlashViewAnimatorHelper;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.base.IConfigurationListener;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.manager.DragViewHelper;
import com.oplus.flashback.manager.DragViewHelper$$ExternalSyntheticLambda1;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.manager.IFlashViewsWindow;
import com.oplus.flashback.manager.panel.FlashBackViewAdapter;
import com.oplus.flashback.manager.panel.ViewHolderAnimator;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.observer.OplusModeObserver;
import com.oplus.flashback.observer.ZoomWindowObserver;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.FlashViewHelper;
import com.oplus.flashback.utils.FlashViewUtil;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashback.view.widget.FlashMoveTopPopup;
import com.oplus.flashback.view.widget.FlashMoveTopView;
import com.oplus.flashback.view.widget.FlashViewsImageView;
import com.oplus.flashback.view.widget.MarqueeTextView;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.physicsengine.engine.AnimationListener;
import com.oplus.physicsengine.engine.AnimationUpdateListener;
import com.oplus.physicsengine.engine.BaseBehavior;
import com.oplus.physicsengine.engine.DragBehavior;
import com.oplus.physicsengine.engine.Transform;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlashViewsWindowManager implements IFlashViewsWindow, IConfigurationListener, AnimationListener, AnimationUpdateListener, IDumper {
    public static DisplayMetrics displayMetrics;
    public static volatile FlashViewsWindowManager sInstance;
    public boolean isDelayRemoved;
    public boolean isMoveToEdge;
    public FlashBackViewAdapter mAdapter;
    public FlashViewAnimatorHelper mAnimationHelper;
    public final Context mContext;
    public int mCurrentViewPosition;
    public final DragViewHelper mDragViewHelper;
    public FlashMoveTopPopup mFlashMoveTopPopup;
    public final AnonymousClass4 mFlashMoveTopViewClickListener;
    public FlashPhysicalAnimator mFlashPhysicalAnimator;
    public final AnonymousClass3 mHandler;
    public boolean mIsExpand;
    public boolean mIsPanelAdding;
    public boolean mIsSteady;
    public FlashViewItemDecoration mItemDecoration;
    public FlashBackPanelLandLayoutManager mLandManager;
    public Point mLastPanelViewPosition;
    public WindowManager.LayoutParams mLayoutParams;
    public AnonymousClass1 mLinearLayoutManager;
    public final OplusModeObserver mOplusModeObserver;
    public ImageView mPanelArrowBtnLand;
    public ImageView mPanelArrowBtnLandLeft;
    public ImageView mPanelArrowBtnPort;
    public LinearLayout mPanelArrowLayoutLand;
    public LinearLayout mPanelArrowLayoutLandLeft;
    public LinearLayout mPanelArrowLayoutPort;
    public FlashViewPanelLayout mPanelLayout;
    public View mPanelView;
    public boolean mPerformLongClick;
    public FlashBackRecyclerView mRecyclerView;
    public final ArrayList mResourceListeners;
    public boolean mShowAnimation;
    public StackContainerLayout mStackContainerLayout;
    public final Vibrator mVibrator;
    public ViewHolderAnimator mViewHolderAnimator;
    public final WindowManager mWindowManager;
    public final ArrayList mRecyclerViewList = new ArrayList();
    public final ArrayList mPendingRemoveViewList = new ArrayList();
    public final ArrayList mPendingAnimationMessages = new ArrayList();
    public boolean mViewAnimationRunning = false;
    public boolean mWindowEnterAnimationRunning = false;
    public boolean mWindowExitAnimationRunning = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashViewsWindowManager$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollHorizontally() {
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollVertically() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashViewsWindowManager$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlashBackViewAdapter.onItemClickListener {
        public /* synthetic */ FlashViewsWindowManager this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashViewsWindowManager$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass4 implements View.OnClickListener {
        public /* synthetic */ FlashViewsWindowManager this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!this.this$0.isResourceReleased()) {
                int size = this.this$0.mRecyclerViewList.size();
                FlashViewsWindowManager flashViewsWindowManager = this.this$0;
                int i = flashViewsWindowManager.mCurrentViewPosition;
                if (size > i) {
                    ViewState viewState = (ViewState) flashViewsWindowManager.mRecyclerViewList.get(i);
                    boolean zIsTop = viewState.isTop();
                    FlashViewsWindowManager flashViewsWindowManager2 = this.this$0;
                    if (zIsTop) {
                        ViewHolderAnimator viewHolderAnimator = flashViewsWindowManager2.mViewHolderAnimator;
                        View topIcon = viewState.getTopIcon();
                        viewHolderAnimator.getClass();
                        ViewHolderAnimator.topIconStateChangeAnimation(topIcon, false);
                        viewState.setTop(false);
                    } else {
                        int i2 = flashViewsWindowManager2.mCurrentViewPosition;
                        if (i2 == 0) {
                            ViewHolderAnimator viewHolderAnimator2 = flashViewsWindowManager2.mViewHolderAnimator;
                            View topIcon2 = viewState.getTopIcon();
                            viewHolderAnimator2.getClass();
                            ViewHolderAnimator.topIconStateChangeAnimation(topIcon2, true);
                            if (viewState.isShowing()) {
                                viewState.setTop(true);
                            }
                        } else {
                            flashViewsWindowManager2.moveViewToTop(i2, true);
                        }
                    }
                    this.this$0.mFlashMoveTopPopup.dismiss();
                    return;
                }
            }
            this.this$0.mFlashMoveTopPopup.dismiss();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashViewsWindowManager$5, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass5 implements ViewHolderAnimator.IOnMoveAnimationEnd {
        public /* synthetic */ FlashViewsWindowManager this$0;
        public /* synthetic */ boolean val$needSetTop;
        public /* synthetic */ int val$position;

        @Override // com.oplus.flashback.manager.panel.ViewHolderAnimator.IOnMoveAnimationEnd
        public final void onAnimationEnd(int i, int i2) {
            FlashViewsWindowManager flashViewsWindowManager = this.this$0;
            if (flashViewsWindowManager.isResourceReleased() || flashViewsWindowManager.mRecyclerViewList.size() <= i) {
                return;
            }
            ViewState viewState = (ViewState) flashViewsWindowManager.mRecyclerViewList.get(i);
            flashViewsWindowManager.mRecyclerViewList.remove(i);
            flashViewsWindowManager.mRecyclerViewList.add(i2, viewState);
            flashViewsWindowManager.mAdapter.notifyDataSetChanged();
            MonitorManager.getInstance().notifyAll(9);
        }

        @Override // com.oplus.flashback.manager.panel.ViewHolderAnimator.IOnMoveAnimationEnd
        public final void onAnimationStart() {
            ViewState viewState;
            FlashViewsWindowManager flashViewsWindowManager = this.this$0;
            if (!this.val$needSetTop || (viewState = (ViewState) flashViewsWindowManager.mRecyclerViewList.get(this.val$position)) == null) {
                return;
            }
            if (viewState.isShowing()) {
                viewState.setTop(true);
            }
            ViewHolderAnimator viewHolderAnimator = flashViewsWindowManager.mViewHolderAnimator;
            View topIcon = viewState.getTopIcon();
            viewHolderAnimator.getClass();
            ViewHolderAnimator.topIconStateChangeAnimation(topIcon, true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.manager.panel.FlashViewsWindowManager$6, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass6 implements Choreographer.FrameCallback {
        public /* synthetic */ FlashViewsWindowManager this$0;
        public int times;
        public /* synthetic */ int val$position;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            if (this.this$0.isResourceReleased()) {
                return;
            }
            final int i = 1;
            this.times++;
            if (this.this$0.mAdapter.holderList.size() < this.this$0.mRecyclerViewList.size() && this.times < 20) {
                FlashViewsWindowManager.postFrameCallback(this);
                return;
            }
            final ViewHolderAnimator viewHolderAnimator = this.this$0.mViewHolderAnimator;
            int i2 = this.val$position;
            FlashViewsWindowManager flashViewsWindowManager = viewHolderAnimator.mManager;
            FlashBackViewAdapter flashBackViewAdapter = viewHolderAnimator.mAdapter;
            int size = flashBackViewAdapter.holderList.size();
            if (i2 >= viewHolderAnimator.mRecyclerViewList.size() || i2 >= size) {
                flashViewsWindowManager.showPanelArrowIfNeed();
                return;
            }
            final View view = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i2))).itemView;
            int i3 = i2 + 1;
            FlashBackViewAdapter.FlashViewHolder flashViewHolder = (FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i3));
            if (flashViewHolder == null) {
                flashViewsWindowManager.showPanelArrowIfNeed();
                return;
            }
            View view2 = flashViewHolder.itemView;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.9f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
            objectAnimatorOfFloat.setStartDelay(100L);
            objectAnimatorOfFloat.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.9f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
            objectAnimatorOfFloat2.setStartDelay(100L);
            objectAnimatorOfFloat2.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 0.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
            objectAnimatorOfFloat3.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat4);
            objectAnimatorOfFloat4.setStartDelay(100L);
            objectAnimatorOfFloat4.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            final int i4 = 0;
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.flashback.manager.panel.ViewHolderAnimator.2
                public final /* synthetic */ int $r8$classId;
                public final /* synthetic */ ViewHolderAnimator this$0;
                public final /* synthetic */ View val$addView;

                public /* synthetic */ AnonymousClass2(final ViewHolderAnimator viewHolderAnimator2, final View view3, final int i42) {
                    i = i42;
                    viewHolderAnimator = viewHolderAnimator2;
                    view = view3;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 0:
                            super.onAnimationEnd(animator);
                            ViewHolderAnimator.access$200(viewHolderAnimator, view);
                            viewHolderAnimator.mManager.showPanelArrowIfNeed();
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            ViewHolderAnimator.access$200(viewHolderAnimator, view);
                            break;
                    }
                }
            });
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet.start();
            while (i3 < size) {
                final View view3 = ((FlashBackViewAdapter.FlashViewHolder) flashBackViewAdapter.holderList.get(Integer.valueOf(i3))).itemView;
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view3, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, view3.getTop() - view2.getTop(), 0.0f);
                COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat5);
                objectAnimatorOfFloat5.setDuration(400L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.flashback.manager.panel.ViewHolderAnimator.2
                    public final /* synthetic */ int $r8$classId;
                    public final /* synthetic */ ViewHolderAnimator this$0;
                    public final /* synthetic */ View val$addView;

                    public /* synthetic */ AnonymousClass2(final ViewHolderAnimator viewHolderAnimator2, final View view32, final int i5) {
                        i = i5;
                        viewHolderAnimator = viewHolderAnimator2;
                        view = view32;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i) {
                            case 0:
                                super.onAnimationEnd(animator);
                                ViewHolderAnimator.access$200(viewHolderAnimator, view);
                                viewHolderAnimator.mManager.showPanelArrowIfNeed();
                                break;
                            default:
                                super.onAnimationEnd(animator);
                                ViewHolderAnimator.access$200(viewHolderAnimator, view);
                                break;
                        }
                    }
                });
                animatorSet2.playTogether(objectAnimatorOfFloat5);
                animatorSet2.start();
                i3++;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.oplus.flashback.manager.panel.FlashViewsWindowManager$3] */
    public FlashViewsWindowManager(Context context) {
        new ArrayList();
        this.mResourceListeners = new ArrayList();
        this.mIsExpand = false;
        this.mIsSteady = true;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFlashMoveTopViewClickListener = anonymousClass4;
        LogUtils.d("FlashViewsWindowManager", "initEnv...");
        this.mContext = context;
        displayMetrics = context.getResources().getDisplayMetrics();
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        DisplayConfigurationManager.registerConfigurationListener(this);
        this.mHandler = new Handler(Looper.getMainLooper()) { // from class: com.oplus.flashback.manager.panel.FlashViewsWindowManager.3
            /* JADX WARN: Removed duplicated region for block: B:87:0x02a9  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x02d5  */
            @Override // android.os.Handler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handleMessage(android.os.Message r22) {
                /*
                    Method dump skipped, instructions count: 1514
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.panel.FlashViewsWindowManager.AnonymousClass3.handleMessage(android.os.Message):void");
            }
        };
        FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda9 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(0);
        flashViewsWindowManager$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        DragViewHelper dragViewHelper = new DragViewHelper();
        dragViewHelper.isDragging = false;
        dragViewHelper.mFlashViewsWindowManager = this;
        dragViewHelper.listener = flashViewsWindowManager$$ExternalSyntheticLambda9;
        VarHandle.storeStoreFence();
        this.mDragViewHelper = dragViewHelper;
        this.mVibrator = (Vibrator) context.getSystemService("vibrator");
        FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda92 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(1);
        flashViewsWindowManager$$ExternalSyntheticLambda92.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOplusModeObserver = new OplusModeObserver(context, flashViewsWindowManager$$ExternalSyntheticLambda92);
        DumpHelper.registerDumper("wm", this);
    }

    public static void access$1100(FlashViewsWindowManager flashViewsWindowManager, boolean z) {
        if (flashViewsWindowManager.mIsPanelAdding) {
            flashViewsWindowManager.executeNextPendingAnimation();
            return;
        }
        LogUtils.d("FlashViewsWindowManager", "addPanelView: " + flashViewsWindowManager.mLayoutParams);
        if (flashViewsWindowManager.isResourceReleased()) {
            flashViewsWindowManager.initResource$3();
        }
        int i = 1;
        flashViewsWindowManager.mIsPanelAdding = true;
        flashViewsWindowManager.mWindowEnterAnimationRunning = true;
        flashViewsWindowManager.mWindowManager.addView(flashViewsWindowManager.mStackContainerLayout, flashViewsWindowManager.getLayoutParams());
        FlashViewAnimatorHelper flashViewAnimatorHelper = flashViewsWindowManager.mAnimationHelper;
        FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda9 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(5);
        flashViewsWindowManager$$ExternalSyntheticLambda9.f$0 = flashViewsWindowManager;
        VarHandle.storeStoreFence();
        if (flashViewAnimatorHelper.mPanelView != null) {
            AnimatorSet animatorSet = flashViewAnimatorHelper.mWindowEnterAnim;
            if (animatorSet != null && animatorSet.isRunning()) {
                flashViewAnimatorHelper.mWindowEnterAnim.cancel();
            } else if (flashViewAnimatorHelper.mWindowEnterAnim == null) {
                flashViewAnimatorHelper.mWindowEnterAnim = new AnimatorSet();
            }
            ArrayList arrayList = new ArrayList();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(flashViewAnimatorHelper.mPanelView, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.9f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat);
            objectAnimatorOfFloat.setDuration(300L);
            arrayList.add(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(flashViewAnimatorHelper.mPanelView, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.9f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat2);
            objectAnimatorOfFloat2.setDuration(300L);
            arrayList.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(flashViewAnimatorHelper.mPanelView, "alpha", 0.0f, 1.0f);
            COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.3f, 0.0f, 0.1f, 1.0f, objectAnimatorOfFloat3);
            objectAnimatorOfFloat3.setDuration(300L);
            arrayList.add(objectAnimatorOfFloat3);
            flashViewAnimatorHelper.mWindowEnterAnim.removeAllListeners();
            AnimatorSet animatorSet2 = flashViewAnimatorHelper.mWindowEnterAnim;
            FlashViewAnimatorHelper.AnonymousClass1 anonymousClass1 = new FlashViewAnimatorHelper.AnonymousClass1(0);
            anonymousClass1.val$callback = flashViewsWindowManager$$ExternalSyntheticLambda9;
            VarHandle.storeStoreFence();
            animatorSet2.addListener(anonymousClass1);
            flashViewAnimatorHelper.mWindowEnterAnim.playTogether(arrayList);
            flashViewAnimatorHelper.mWindowEnterAnim.setStartDelay(300L);
            flashViewAnimatorHelper.mWindowEnterAnim.start();
        }
        flashViewsWindowManager.onPanelViewSizeChanged();
        if (!flashViewsWindowManager.isResourceReleased()) {
            Point panelDefaultPosition = flashViewsWindowManager.mLastPanelViewPosition;
            if (panelDefaultPosition == null) {
                panelDefaultPosition = DisplayConfigurationManager.getPanelDefaultPosition();
            }
            flashViewsWindowManager.updatePanelViewPosition(panelDefaultPosition.x, panelDefaultPosition.y);
        }
        Handler handler = BgHandlerThread.getInstance().getHandler();
        FlashViewsWindowManager$$ExternalSyntheticLambda16 flashViewsWindowManager$$ExternalSyntheticLambda16 = new FlashViewsWindowManager$$ExternalSyntheticLambda16(i);
        flashViewsWindowManager$$ExternalSyntheticLambda16.f$0 = flashViewsWindowManager;
        flashViewsWindowManager$$ExternalSyntheticLambda16.f$1 = z;
        VarHandle.storeStoreFence();
        handler.postDelayed(flashViewsWindowManager$$ExternalSyntheticLambda16, 500L);
    }

    public static DisplayMetrics getDisplayMetrics() {
        return displayMetrics;
    }

    public static synchronized FlashViewsWindowManager getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new FlashViewsWindowManager(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public static void postFrameCallback(Choreographer.FrameCallback frameCallback) {
        Choreographer choreographer = Choreographer.getInstance();
        if (choreographer != null) {
            choreographer.postFrameCallbackDelayed(frameCallback, 0L);
        }
    }

    public final Point calculatePanelSize(int i) {
        int bottom;
        int right;
        int i2 = 0;
        if (isResourceReleased()) {
            return new Point(0, 0);
        }
        int flashViewsMargin = DisplayConfigurationManager.getFlashViewsMargin();
        int arrowWidth = DisplayConfigurationManager.getArrowWidth();
        int childCount = this.mRecyclerView.getChildCount();
        int size = this.mRecyclerViewList.size();
        if (i == 2) {
            boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
            boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
            boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
            if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
                bottom = 0;
                right = 0;
                while (i2 < childCount) {
                    View childAt = this.mRecyclerView.getChildAt(i2);
                    bottom += childAt.getBottom() - childAt.getTop();
                    if (this.mIsExpand) {
                        right = Math.max(right, childAt.getRight() - childAt.getLeft());
                    } else if (i2 == 0) {
                        right = childAt.getRight() - childAt.getLeft();
                    }
                    i2++;
                }
                if (this.mIsExpand) {
                    bottom += (childCount - 1) * flashViewsMargin;
                }
                if (size > 1) {
                    bottom += arrowWidth;
                }
                i2 = right;
            } else {
                int right2 = 0;
                int bottom2 = 0;
                while (i2 < childCount) {
                    View childAt2 = this.mRecyclerView.getChildAt(i2);
                    right2 += childAt2.getRight() - childAt2.getLeft();
                    if (this.mIsExpand) {
                        bottom2 = Math.max(bottom2, childAt2.getBottom() - childAt2.getTop());
                    } else if (i2 == 0) {
                        bottom2 = childAt2.getBottom() - childAt2.getTop();
                    }
                    i2++;
                }
                i2 = this.mIsExpand ? ((childCount - 1) * flashViewsMargin) + right2 : right2;
                bottom = bottom2;
            }
        } else if (i == 1) {
            int bottom3 = 0;
            right = 0;
            while (i2 < childCount) {
                View childAt3 = this.mRecyclerView.getChildAt(i2);
                bottom3 += childAt3.getBottom() - childAt3.getTop();
                if (this.mIsExpand) {
                    right = Math.max(right, childAt3.getRight() - childAt3.getLeft());
                } else if (i2 == 0) {
                    right = childAt3.getRight() - childAt3.getLeft();
                }
                i2++;
            }
            int i3 = this.mIsExpand ? ((childCount - 1) * flashViewsMargin) + bottom3 : bottom3;
            if (size > 1) {
                i3 += arrowWidth;
            }
            bottom = i3;
            i2 = right;
        } else {
            bottom = 0;
        }
        return new Point((arrowWidth * 2) + i2, bottom);
    }

    public final void changeArrowBackground() {
        if (isResourceReleased()) {
            return;
        }
        try {
            boolean zIsNightMode = COUIDarkModeUtil.isNightMode(this.mContext);
            LinearLayout linearLayout = this.mPanelArrowLayoutPort;
            if (zIsNightMode) {
                linearLayout.setBackgroundResource(R.drawable.flashback_arrow_background_dark);
                this.mPanelArrowLayoutLand.setBackgroundResource(R.drawable.flashback_arrow_background_dark);
                this.mPanelArrowLayoutLandLeft.setBackgroundResource(R.drawable.flashback_arrow_background_dark);
            } else {
                linearLayout.setBackgroundResource(R.drawable.flashback_arrow_background);
                this.mPanelArrowLayoutLand.setBackgroundResource(R.drawable.flashback_arrow_background);
                this.mPanelArrowLayoutLandLeft.setBackgroundResource(R.drawable.flashback_arrow_background);
            }
        } catch (Exception e) {
            e.printStackTrace();
            LogUtils.d("FlashViewsWindowManager", "FlashViewsServiceVersion = 15.0.1.51");
        }
        changeArrowDirection();
    }

    public final void changeArrowDirection() {
        if (isResourceReleased()) {
            return;
        }
        ImageView panelArrowBtn = getPanelArrowBtn(getPanelState());
        panelArrowBtn.setImageResource(R.drawable.ic_flashback_expand_arrow);
        panelArrowBtn.setRotation(getCurrentRotation(getPanelState()));
    }

    public final void changeArrowLinearLandVisibility(int i) {
        changeArrowDirection();
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean z = zIsFoldDevice && !SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
        if (i == 10000 && DisplayConfigurationManager.isLandscape$3() && ((!zIsFoldDevice && !zIsTabletDevice) || z)) {
            this.mPanelArrowLayoutLandLeft.setVisibility(0);
            this.mPanelArrowLayoutLand.setVisibility(4);
        } else if (i == 10001 && DisplayConfigurationManager.isLandscape$3() && ((!zIsFoldDevice && !zIsTabletDevice) || z)) {
            this.mPanelArrowLayoutLand.setVisibility(0);
            this.mPanelArrowLayoutLandLeft.setVisibility(4);
        } else {
            this.mPanelArrowLayoutLand.setVisibility(4);
            this.mPanelArrowLayoutLandLeft.setVisibility(4);
        }
    }

    public final void collapsePanelView() {
        if (!this.mIsExpand || isResourceReleased()) {
            return;
        }
        LogUtils.d("FlashViewsWindowManager", "collapsePanelView " + this.mRecyclerViewList);
        if (!this.mIsSteady) {
            LogUtils.d("FlashViewsWindowManager", "collapsePanelView is not steady");
            return;
        }
        if (this.mRecyclerView.isAnimating()) {
            LogUtils.d("FlashViewsWindowManager", "collapsePanelView isAnimating");
            return;
        }
        ViewHolderAnimator viewHolderAnimator = this.mViewHolderAnimator;
        FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda9 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(4);
        flashViewsWindowManager$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        viewHolderAnimator.collapsePanelViewAnimator(flashViewsWindowManager$$ExternalSyntheticLambda9);
    }

    @Override // com.oplus.flashback.manager.IFlashViewsWindow
    public final void destroy(ViewState viewState, String str) {
        LogUtils.d("FlashViewsWindowManager", "destroy view : " + viewState + ", reason : " + str);
        FlashViewsWindowManager$$ExternalSyntheticLambda3 flashViewsWindowManager$$ExternalSyntheticLambda3 = new FlashViewsWindowManager$$ExternalSyntheticLambda3(0);
        flashViewsWindowManager$$ExternalSyntheticLambda3.f$0 = this;
        flashViewsWindowManager$$ExternalSyntheticLambda3.f$1 = viewState;
        flashViewsWindowManager$$ExternalSyntheticLambda3.f$2 = str;
        VarHandle.storeStoreFence();
        post(flashViewsWindowManager$$ExternalSyntheticLambda3);
    }

    @Override // com.oplus.flashback.utils.IDumper
    public final void dump(PrintWriter printWriter, String... strArr) {
        int i;
        if (strArr != null && strArr.length != 1) {
            if (strArr.length == 2 && "remove".equals(strArr[1])) {
                recordPanelViewPosition();
                sendEmptyMessage(10002);
            }
            if (strArr.length == 3 && "setTop".equals(strArr[1]) && (i = Integer.parseInt(strArr[2])) <= getRecyclerViewList().size() - 1) {
                if (!this.mIsExpand && i > 0) {
                    expandPanelView();
                }
                AnonymousClass3 anonymousClass3 = this.mHandler;
                FlashViewsWindowManager$$ExternalSyntheticLambda5 flashViewsWindowManager$$ExternalSyntheticLambda5 = new FlashViewsWindowManager$$ExternalSyntheticLambda5(0);
                flashViewsWindowManager$$ExternalSyntheticLambda5.f$0 = this;
                flashViewsWindowManager$$ExternalSyntheticLambda5.f$1 = i;
                VarHandle.storeStoreFence();
                anonymousClass3.postDelayed(flashViewsWindowManager$$ExternalSyntheticLambda5, 500L);
                AnonymousClass3 anonymousClass32 = this.mHandler;
                FlashViewsWindowManager$$ExternalSyntheticLambda6 flashViewsWindowManager$$ExternalSyntheticLambda6 = new FlashViewsWindowManager$$ExternalSyntheticLambda6();
                flashViewsWindowManager$$ExternalSyntheticLambda6.f$0 = this;
                VarHandle.storeStoreFence();
                anonymousClass32.postDelayed(flashViewsWindowManager$$ExternalSyntheticLambda6, 1500L);
                AnonymousClass3 anonymousClass33 = this.mHandler;
                FlashViewsWindowManager$$ExternalSyntheticLambda5 flashViewsWindowManager$$ExternalSyntheticLambda52 = new FlashViewsWindowManager$$ExternalSyntheticLambda5(1);
                flashViewsWindowManager$$ExternalSyntheticLambda52.f$0 = this;
                flashViewsWindowManager$$ExternalSyntheticLambda52.f$1 = i;
                VarHandle.storeStoreFence();
                anonymousClass33.postDelayed(flashViewsWindowManager$$ExternalSyntheticLambda52, 2500L);
                return;
            }
            return;
        }
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("FlashViewsWindowManager:", " focus mode=", printWriter);
        sbM.append(this.mOplusModeObserver.getFocusModeEnable());
        printWriter.println(sbM.toString());
        printWriter.println(" children mode=" + this.mOplusModeObserver.getChildrenModeOn());
        printWriter.println(" game mode=" + this.mOplusModeObserver.getGameModeEnable());
        printWriter.println(" zen mode=" + this.mOplusModeObserver.getZenModeEnable());
        printWriter.println(" can add panel=" + this.mOplusModeObserver.checkIfCanAddPanelView());
        printWriter.println(" disturb switch=" + this.mOplusModeObserver.getGamesNotDisturb());
        printWriter.println(" hide flash views=" + this.mOplusModeObserver.checkIfNeedHideFlashViews());
        printWriter.println(" current resolution=" + this.mOplusModeObserver.getCurrentResolution());
        printWriter.println(" recyclerViewList.size=" + this.mRecyclerViewList.size());
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" mWindowEnterAnimationRunning="), this.mWindowEnterAnimationRunning, printWriter, " mWindowExitAnimationRunning="), this.mWindowExitAnimationRunning, printWriter, " mViewAnimationRunning="), this.mViewAnimationRunning, printWriter, " mPendingAnimationMessages.size=");
        sbM2.append(this.mPendingAnimationMessages.size());
        printWriter.println(sbM2.toString());
        printWriter.println(" mPendingRemoveViewList.size=" + this.mPendingRemoveViewList.size());
        for (int i2 = 0; i2 < this.mRecyclerViewList.size(); i2++) {
            StringBuilder sbM3 = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "   ", IssueRecordingState.TAG_TITLE_DELIMITER);
            sbM3.append(((ViewState) this.mRecyclerViewList.get(i2)).toDetailString());
            sbM3.append(" vis=");
            sbM3.append(((ViewState) this.mRecyclerViewList.get(i2)).view.getVisibility());
            sbM3.append(" alpha=");
            sbM3.append(((ViewState) this.mRecyclerViewList.get(i2)).view.getAlpha());
            printWriter.println(sbM3.toString());
        }
        printWriter.println(" bounds=" + FlashViewUtil.getDisplayBounds(this.mWindowManager));
        if (!isResourceReleased()) {
            printWriter.println(" panel vis=" + this.mPanelLayout.getVisibility() + " panel alpha=" + this.mPanelLayout.getAlpha());
            if (getPanelArrowLayout() != null) {
                printWriter.println(" arrow vis=" + getPanelArrowLayout().getVisibility());
                printWriter.println(" arrow alpha=" + getPanelArrowLayout().getAlpha());
            }
            printWriter.println(" recycler vis=" + this.mRecyclerView.getVisibility() + " alpha=" + this.mRecyclerView.getAlpha());
            StringBuilder sbM4 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" panel expand="), this.mIsExpand, printWriter, " panel state=");
            sbM4.append(getPanelState());
            printWriter.println(sbM4.toString());
            StringBuilder sbM5 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder(" panel isDragging="), this.mDragViewHelper.isDragging, printWriter, " panel size  =");
            sbM5.append(this.mPanelLayout.getMeasuredWidth());
            sbM5.append(", ");
            sbM5.append(this.mPanelLayout.getMeasuredHeight());
            printWriter.println(sbM5.toString());
            printWriter.println(" panel pos   =" + this.mPanelLayout.getTranslationX() + ", " + this.mPanelLayout.getTranslationY() + OplusKeyguardSimInputViewController.LINE_BREAKS);
            this.mFlashPhysicalAnimator.dump(printWriter);
        }
        HashMap map = FlashViewHelper.mAppKeepAliveMap;
        synchronized (map) {
            try {
                if (!map.isEmpty()) {
                    printWriter.println("AppKeepAliveMap:");
                    for (Map.Entry entry : map.entrySet()) {
                        printWriter.println(" packageName: " + ((String) entry.getKey()) + " count: " + entry.getValue());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void executeNextPendingAnimation() {
        this.mViewAnimationRunning = false;
        if (this.mDragViewHelper.isDragging || this.mPendingAnimationMessages.isEmpty()) {
            return;
        }
        sendMessageDelayed((Message) this.mPendingAnimationMessages.remove(0), 200L);
    }

    public final void expandPanelView() {
        if (this.mIsExpand || isResourceReleased()) {
            LogUtils.i("FlashViewsWindowManager", "PanelView has already expand or resource released.");
            return;
        }
        LogUtils.d("FlashViewsWindowManager", "expandPanelView " + this.mRecyclerViewList);
        if (this.mRecyclerView.isAnimating()) {
            LogUtils.d("FlashViewsWindowManager", "expandPanelView isAnimating");
            return;
        }
        FlashBackViewAdapter.mFakeSize = 1;
        FlashBackViewAdapter.mUseFake = false;
        notifyDataSetChanged();
        ViewHolderAnimator viewHolderAnimator = this.mViewHolderAnimator;
        FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda9 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(7);
        flashViewsWindowManager$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        viewHolderAnimator.expandPanelViewAnimator(flashViewsWindowManager$$ExternalSyntheticLambda9);
    }

    public final float getCurrentRotation(int i) {
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
        if (i == 0) {
            return this.mIsExpand ? 90.0f : 270.0f;
        }
        if (i == 10000) {
            return this.mIsExpand ? ((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice) ? 90.0f : 180.0f : ((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice) ? 270.0f : 0.0f;
        }
        if (i != 10001) {
            return 0.0f;
        }
        return this.mIsExpand ? ((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice) ? 90.0f : 0.0f : ((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice) ? 270.0f : 180.0f;
    }

    public FlashMoveTopPopup getFlashMoveTopPopup() {
        return this.mFlashMoveTopPopup;
    }

    public WindowManager.LayoutParams getLayoutParams() {
        if (this.mLayoutParams == null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.mLayoutParams = layoutParams;
            layoutParams.setTitle("FlashBackView");
            WindowManager.LayoutParams layoutParams2 = this.mLayoutParams;
            layoutParams2.type = 2038;
            layoutParams2.flags = android.R.string.config_defaultFieldClassificationService;
            layoutParams2.privateFlags |= 536870912;
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            layoutParams2.gravity = 51;
            layoutParams2.setTrustedOverlay();
            this.mLayoutParams.setFitInsetsTypes(0);
            WindowManager.LayoutParams layoutParams3 = this.mLayoutParams;
            layoutParams3.layoutInDisplayCutoutMode = 3;
            layoutParams3.format = -3;
            layoutParams3.screenOrientation = 3;
        }
        return this.mLayoutParams;
    }

    public final ImageView getPanelArrowBtn(int i) {
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
        if (DisplayConfigurationManager.isPortrait() || (DisplayConfigurationManager.isLandscape$3() && ((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice))) {
            return this.mPanelArrowBtnPort;
        }
        if (i == 0) {
            LogUtils.d("FlashViewsWindowManager", " return left because current state is null");
        } else {
            if (i == 10000) {
                return this.mPanelArrowBtnLandLeft;
            }
            if (i == 10001) {
                return this.mPanelArrowBtnLand;
            }
        }
        return this.mPanelArrowBtnLand;
    }

    public final int getPanelArrowLandDirection(float f) {
        if ((calculatePanelSize(2).x / 2.0f) + f < FlashViewUtil.getRealSize(this.mContext).x / 2.0f) {
            return 10001;
        }
        return StageCoordinatorExt.MIRAGE_ID_BASE;
    }

    public View getPanelArrowLayout() {
        if (isResourceReleased()) {
            return null;
        }
        return DisplayConfigurationManager.isPortrait() ? this.mPanelArrowLayoutPort : ((SettingsUtils.isFoldDevice() && SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext())) || SettingsUtils.isTabletDevice()) ? this.mPanelArrowLayoutPort : this.mLandManager.getPanelArrowLayoutLand();
    }

    public int getPanelState() {
        FlashBackPanelLandLayoutManager flashBackPanelLandLayoutManager = this.mLandManager;
        if (flashBackPanelLandLayoutManager != null) {
            return flashBackPanelLandLayoutManager.getPanelState();
        }
        return 0;
    }

    public View getPanelView() {
        return this.mPanelView;
    }

    public ArrayList<ViewState> getRecyclerViewList() {
        return this.mRecyclerViewList;
    }

    public StackContainerLayout getStackContainerLayout() {
        return this.mStackContainerLayout;
    }

    public View getTopHolderLayoutView() {
        if (!isResourceReleased() && this.mAdapter.holderList.size() > 0) {
            return ((FlashBackViewAdapter.FlashViewHolder) this.mAdapter.holderList.get(0)).mHolderLayout;
        }
        return null;
    }

    public ViewHolderAnimator getViewHolderAnimator() {
        return this.mViewHolderAnimator;
    }

    @Override // com.oplus.flashback.manager.IFlashViewsWindow
    public final int getViewsState(ViewState viewState) {
        return 0;
    }

    public WindowManager getWindowManager() {
        return this.mWindowManager;
    }

    @Override // com.oplus.flashback.utils.IDumper
    public final void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "FlashViewsWindowManager:", "1. adb shell dumpsys activity service FlashViewsService wm", "2. adb shell dumpsys activity service FlashViewsService wm remove", "3. adb shell dumpsys activity service FlashViewsService wm setTop 0/1/2...");
    }

    public final void hideArrowLayout(boolean z) {
        View panelArrowLayout;
        if (isResourceReleased() || (panelArrowLayout = getPanelArrowLayout()) == null) {
            return;
        }
        if (!z) {
            changeArrowDirection();
            panelArrowLayout.setVisibility(0);
        }
        ViewHolderAnimator viewHolderAnimator = this.mViewHolderAnimator;
        FlashViewsWindowManager$$ExternalSyntheticLambda20 flashViewsWindowManager$$ExternalSyntheticLambda20 = new FlashViewsWindowManager$$ExternalSyntheticLambda20();
        flashViewsWindowManager$$ExternalSyntheticLambda20.f$0 = this;
        flashViewsWindowManager$$ExternalSyntheticLambda20.f$1 = z;
        flashViewsWindowManager$$ExternalSyntheticLambda20.f$2 = panelArrowLayout;
        VarHandle.storeStoreFence();
        viewHolderAnimator.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(panelArrowLayout, "alpha", z ? 0.8f : 0.0f, z ? 0.0f : 0.8f);
        COUISlideDeleteAnimation$$ExternalSyntheticOutline0.m(0.33f, 0.0f, 0.67f, 1.0f, objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(233L);
        ViewHolderAnimator.AnonymousClass17 anonymousClass17 = new ViewHolderAnimator.AnonymousClass17(4);
        anonymousClass17.val$v = panelArrowLayout;
        anonymousClass17.this$0 = flashViewsWindowManager$$ExternalSyntheticLambda20;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat.addListener(anonymousClass17);
        objectAnimatorOfFloat.start();
    }

    @Override // com.oplus.flashback.manager.IFlashViewsWindow
    public final void hideViews(ViewState viewState, String str) {
        LogUtils.d("FlashViewsWindowManager", "hideViews " + viewState + ", " + str);
        Message messageObtain = Message.obtain();
        messageObtain.what = 10004;
        messageObtain.obj = viewState;
        Bundle bundle = new Bundle();
        bundle.putString("reason", str);
        messageObtain.setData(bundle);
        sendMessage(messageObtain);
    }

    public final void initResource$3() {
        int panelArrowLandDirection;
        if (isResourceReleased()) {
            LogUtils.i("FlashViewsWindowManager", "initResource.");
            displayMetrics = this.mContext.getResources().getDisplayMetrics();
            int i = 0;
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.flashback_recycler_layout, (ViewGroup) null, false);
            this.mPanelView = viewInflate;
            viewInflate.setAlpha(0.0f);
            this.mRecyclerView = (FlashBackRecyclerView) this.mPanelView.findViewById(R.id.recyclerview_layout);
            this.mPanelLayout = (FlashViewPanelLayout) this.mPanelView.findViewById(R.id.panel_layout);
            this.mPanelArrowLayoutPort = (LinearLayout) this.mPanelView.findViewById(R.id.panel_arrow_layout_port);
            this.mPanelArrowLayoutLand = (LinearLayout) this.mPanelView.findViewById(R.id.panel_arrow_layout_land);
            this.mPanelArrowBtnPort = (ImageView) this.mPanelView.findViewById(R.id.panel_arrow_btn_port);
            this.mPanelArrowBtnLand = (ImageView) this.mPanelView.findViewById(R.id.panel_arrow_btn_land);
            this.mPanelArrowBtnLandLeft = (ImageView) this.mPanelView.findViewById(R.id.panel_arrow_btn_land_left);
            this.mPanelArrowLayoutLandLeft = (LinearLayout) this.mPanelView.findViewById(R.id.panel_arrow_layout_land_left);
            changeArrowBackground();
            this.mPanelArrowLayoutPort.setVisibility(8);
            this.mPanelArrowLayoutLand.setVisibility(4);
            this.mPanelArrowLayoutLandLeft.setVisibility(4);
            if (DisplayConfigurationManager.isLandscape$3()) {
                panelArrowLandDirection = this.mLastPanelViewPosition != null ? getPanelArrowLandDirection(r0.x) : getPanelArrowLandDirection(DisplayConfigurationManager.getPanelDefaultPosition().x);
            } else {
                panelArrowLandDirection = 0;
            }
            View view = this.mPanelView;
            FlashBackPanelLandLayoutManager flashBackPanelLandLayoutManager = new FlashBackPanelLandLayoutManager();
            flashBackPanelLandLayoutManager.mPanelState = 0;
            flashBackPanelLandLayoutManager.mPanelArrowLayoutLand = (LinearLayout) view.findViewById(R.id.panel_arrow_layout_land);
            flashBackPanelLandLayoutManager.mPanelArrowLayoutLandLeft = (LinearLayout) view.findViewById(R.id.panel_arrow_layout_land_left);
            flashBackPanelLandLayoutManager.mPanelState = panelArrowLandDirection;
            this.mLandManager = flashBackPanelLandLayoutManager;
            int i2 = 1;
            int i3 = !DisplayConfigurationManager.isLandscape$3() ? 1 : 0;
            this.mPanelLayout.setViewManager(this);
            this.mLinearLayoutManager = new AnonymousClass1(i3);
            ArrayList arrayList = this.mRecyclerViewList;
            FlashBackViewAdapter flashBackViewAdapter = new FlashBackViewAdapter();
            flashBackViewAdapter.holderList = new ArrayMap();
            flashBackViewAdapter.mFlashViewList = arrayList;
            VarHandle.storeStoreFence();
            this.mAdapter = flashBackViewAdapter;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            flashBackViewAdapter.setOnItemClickListener(anonymousClass2);
            this.mRecyclerView.setLayoutManager(this.mLinearLayoutManager);
            this.mRecyclerView.setAdapter(this.mAdapter);
            int flashViewsMargin = DisplayConfigurationManager.getFlashViewsMargin();
            FlashViewItemDecoration flashViewItemDecoration = new FlashViewItemDecoration();
            flashViewItemDecoration.mSpace = flashViewsMargin;
            flashViewItemDecoration.mManager = this;
            VarHandle.storeStoreFence();
            this.mItemDecoration = flashViewItemDecoration;
            this.mRecyclerView.addItemDecoration(flashViewItemDecoration);
            this.mRecyclerView.setWindowManager(this);
            if (!DisplayConfigurationManager.isLandscape$3() || getPanelState() == 10001) {
                updatePanelState(0);
            } else {
                updatePanelState(StageCoordinatorExt.MIRAGE_ID_BASE);
            }
            LinearLayout linearLayout = this.mPanelArrowLayoutPort;
            FlashViewsWindowManager$$ExternalSyntheticLambda25 flashViewsWindowManager$$ExternalSyntheticLambda25 = new FlashViewsWindowManager$$ExternalSyntheticLambda25(i);
            flashViewsWindowManager$$ExternalSyntheticLambda25.f$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(flashViewsWindowManager$$ExternalSyntheticLambda25);
            LinearLayout linearLayout2 = this.mPanelArrowLayoutLand;
            FlashViewsWindowManager$$ExternalSyntheticLambda25 flashViewsWindowManager$$ExternalSyntheticLambda252 = new FlashViewsWindowManager$$ExternalSyntheticLambda25(i2);
            flashViewsWindowManager$$ExternalSyntheticLambda252.f$0 = this;
            VarHandle.storeStoreFence();
            linearLayout2.setOnClickListener(flashViewsWindowManager$$ExternalSyntheticLambda252);
            LinearLayout linearLayout3 = this.mPanelArrowLayoutLandLeft;
            FlashViewsWindowManager$$ExternalSyntheticLambda25 flashViewsWindowManager$$ExternalSyntheticLambda253 = new FlashViewsWindowManager$$ExternalSyntheticLambda25(2);
            flashViewsWindowManager$$ExternalSyntheticLambda253.f$0 = this;
            VarHandle.storeStoreFence();
            linearLayout3.setOnClickListener(flashViewsWindowManager$$ExternalSyntheticLambda253);
            FlashBackViewAdapter flashBackViewAdapter2 = this.mAdapter;
            Context context = this.mContext;
            ViewHolderAnimator viewHolderAnimator = new ViewHolderAnimator();
            viewHolderAnimator.mAdapter = flashBackViewAdapter2;
            viewHolderAnimator.mManager = this;
            viewHolderAnimator.mRecyclerViewList = getRecyclerViewList();
            viewHolderAnimator.mContext = context;
            ArrayMap arrayMap = new ArrayMap();
            viewHolderAnimator.mBlackLayerForCard = arrayMap;
            arrayMap.put(1, Integer.valueOf(R.color.second_card_black_layer));
            arrayMap.put(2, Integer.valueOf(R.color.third_card_black_layer));
            arrayMap.put(3, Integer.valueOf(R.color.fourth_card_black_layer));
            arrayMap.put(4, Integer.valueOf(R.color.fifth_card_black_layer));
            viewHolderAnimator.mAnimatorSet = new AnimatorSet();
            viewHolderAnimator.mScreenSize = FlashViewUtil.getDisplayBounds(getWindowManager());
            viewHolderAnimator.mDelayedAnimatorList = new ArrayList();
            this.mViewHolderAnimator = viewHolderAnimator;
            FlashViewAnimatorHelper flashViewAnimatorHelper = new FlashViewAnimatorHelper();
            flashViewAnimatorHelper.mManager = this;
            flashViewAnimatorHelper.mPanelView = getPanelView();
            this.mAnimationHelper = flashViewAnimatorHelper;
            Context context2 = this.mContext;
            View view2 = this.mPanelView;
            StackContainerLayout stackContainerLayout = new StackContainerLayout(context2);
            stackContainerLayout.mTempRect = new Rect();
            stackContainerLayout.mContext = context2;
            stackContainerLayout.setLayoutDirection(0);
            stackContainerLayout.mPanelView = view2;
            FadeImageLayout fadeImageLayout = new FadeImageLayout(context2);
            stackContainerLayout.mFadeImageLayout = fadeImageLayout;
            stackContainerLayout.addView(fadeImageLayout, new FrameLayout.LayoutParams(-2, -2));
            stackContainerLayout.addView(view2, new FrameLayout.LayoutParams(-2, -2));
            stackContainerLayout.setClipChildren(false);
            stackContainerLayout.setFocusable(true);
            stackContainerLayout.setForceDarkAllowed(false);
            VarHandle.storeStoreFence();
            this.mStackContainerLayout = stackContainerLayout;
            FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda9 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(6);
            flashViewsWindowManager$$ExternalSyntheticLambda9.f$0 = this;
            VarHandle.storeStoreFence();
            stackContainerLayout.setOutSideTouchListener(flashViewsWindowManager$$ExternalSyntheticLambda9);
            this.mIsExpand = false;
            this.mIsSteady = true;
            FlashPhysicalAnimator flashPhysicalAnimator = new FlashPhysicalAnimator(this.mContext, this.mPanelView);
            this.mFlashPhysicalAnimator = flashPhysicalAnimator;
            flashPhysicalAnimator.registerAnimationListener(this);
            this.mFlashPhysicalAnimator.registerAnimationUpdateListener(this);
            this.mShowAnimation = true;
            this.mViewAnimationRunning = false;
            DisplayConfigurationManager.registerConfigurationListener(this);
        }
    }

    public final boolean isResourceReleased() {
        return this.mPanelView == null || this.mPanelLayout == null || this.mLayoutParams == null;
    }

    public final void moveViewToTop(int i, boolean z) {
        if (isResourceReleased()) {
            return;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "moveViewToTop--position=", ", isExpand=");
        sbM.append(this.mIsExpand);
        LogUtils.d("FlashViewsWindowManager", sbM.toString());
        if (this.mRecyclerView.isAnimating() || this.mRecyclerViewList.size() <= i) {
            return;
        }
        ViewState viewState = (ViewState) this.mRecyclerViewList.get(0);
        if (viewState != null && viewState.isTop()) {
            ViewHolderAnimator viewHolderAnimator = this.mViewHolderAnimator;
            View topIcon = viewState.getTopIcon();
            viewHolderAnimator.getClass();
            ViewHolderAnimator.topIconStateChangeAnimation(topIcon, false);
            viewState.setTop(false);
        }
        if (this.mIsExpand) {
            ViewHolderAnimator viewHolderAnimator2 = this.mViewHolderAnimator;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            anonymousClass5.this$0 = this;
            anonymousClass5.val$needSetTop = z;
            anonymousClass5.val$position = i;
            VarHandle.storeStoreFence();
            viewHolderAnimator2.moveViewAnimator(i, 0, anonymousClass5);
        }
    }

    public final void notifyDataSetChanged() {
        if (isResourceReleased()) {
            return;
        }
        this.mAdapter.notifyDataSetChanged();
        FlashBackRecyclerView flashBackRecyclerView = this.mRecyclerView;
        if (flashBackRecyclerView != null) {
            flashBackRecyclerView.invalidate();
        }
        MonitorManager.getInstance().notifyAll(10);
    }

    @Override // com.oplus.physicsengine.engine.AnimationListener
    public final void onAnimationEnd(BaseBehavior baseBehavior) {
        View panelArrowLayout;
        if (isResourceReleased() || (baseBehavior instanceof DragBehavior)) {
            return;
        }
        Transform transform = baseBehavior.getTransform();
        float f = transform.x;
        float f2 = transform.y;
        DragViewHelper dragViewHelper = this.mDragViewHelper;
        FlashViewsWindowManager flashViewsWindowManager = dragViewHelper.mFlashViewsWindowManager;
        if (dragViewHelper.isDragging) {
            dragViewHelper.hideDragView();
            dragViewHelper.updateDragViewPositionIfVisible(f, true, false, f2);
            if (DisplayConfigurationManager.isLandscape$3()) {
                flashViewsWindowManager.updatePanelState(flashViewsWindowManager.getPanelArrowLandDirection(f));
                flashViewsWindowManager.changeArrowLinearLandVisibility(flashViewsWindowManager.getPanelState());
            }
            flashViewsWindowManager.hideArrowLayout(false);
            dragViewHelper.isDragging = false;
            dragViewHelper.listener.stateChanged(false);
            flashViewsWindowManager.setIsSteady(true);
        }
        if (this.mShowAnimation && getPanelState() == 10001) {
            startPanelArrowAnim();
            this.mShowAnimation = false;
        }
        if (isResourceReleased() || (panelArrowLayout = getPanelArrowLayout()) == null) {
            return;
        }
        panelArrowLayout.setTranslationX(0.0f);
        panelArrowLayout.setTranslationY(0.0f);
    }

    @Override // com.oplus.physicsengine.engine.AnimationUpdateListener
    public final void onAnimationUpdate(BaseBehavior baseBehavior) {
        boolean z;
        Transform transform = baseBehavior.getTransform();
        if (isResourceReleased()) {
            return;
        }
        synchronized (this.mResourceListeners) {
            try {
                int i = 1;
                if (!this.mResourceListeners.isEmpty()) {
                    this.mResourceListeners.forEach(new FlashViewsWindowManager$$ExternalSyntheticLambda2(i));
                }
            } finally {
            }
        }
        updatePanelViewPosition(transform.x, transform.y);
        DragViewHelper dragViewHelper = this.mDragViewHelper;
        float f = transform.x;
        float f2 = transform.y;
        FlashViewsWindowManager flashViewsWindowManager = dragViewHelper.mFlashViewsWindowManager;
        FlashPhysicalAnimator flashPhysicalAnimator = flashViewsWindowManager.mFlashPhysicalAnimator;
        if (flashPhysicalAnimator != null) {
            DragBehavior dragBehavior = flashPhysicalAnimator.mDragBehavior;
            if (dragBehavior == null) {
                dragBehavior = null;
            }
            z = dragBehavior.mIsDragging;
        } else {
            z = false;
        }
        if (!z || flashViewsWindowManager.getRecyclerViewList().size() < 2) {
            dragViewHelper.hideDragView();
            return;
        }
        if (flashViewsWindowManager.mIsExpand) {
            dragViewHelper.hideDragView();
            if (dragViewHelper.isDragging) {
                return;
            }
            dragViewHelper.isDragging = true;
            flashViewsWindowManager.setIsSteady(false);
            flashViewsWindowManager.hideArrowLayout(true);
            return;
        }
        if (dragViewHelper.isDragging) {
            dragViewHelper.updateDragViewPositionIfVisible(f, false, true, f2);
            return;
        }
        dragViewHelper.isDragging = true;
        dragViewHelper.listener.stateChanged(true);
        View view = flashViewsWindowManager.getRecyclerViewList().get(0).view;
        StackContainerLayout stackContainerLayout = flashViewsWindowManager.getStackContainerLayout();
        if (stackContainerLayout != null) {
            for (FlashViewsImageView flashViewsImageView : stackContainerLayout.getFadeImageLayout().getFadeViewList()) {
                ViewGroup.LayoutParams layoutParams = flashViewsImageView.getLayoutParams();
                layoutParams.width = view.getWidth();
                layoutParams.height = view.getHeight();
                flashViewsImageView.setLayoutParams(layoutParams);
            }
        }
        dragViewHelper.updateDragViewPositionIfVisible(f, true, false, f2);
        DragViewHelper$$ExternalSyntheticLambda1 dragViewHelper$$ExternalSyntheticLambda1 = new DragViewHelper$$ExternalSyntheticLambda1();
        dragViewHelper$$ExternalSyntheticLambda1.f$0 = dragViewHelper;
        VarHandle.storeStoreFence();
        Choreographer choreographer = Choreographer.getInstance();
        if (choreographer != null) {
            choreographer.postFrameCallbackDelayed(dragViewHelper$$ExternalSyntheticLambda1, 0L);
        }
        flashViewsWindowManager.hideArrowLayout(true);
        FlashMoveTopPopup flashMoveTopPopup = flashViewsWindowManager.getFlashMoveTopPopup();
        if (flashMoveTopPopup != null && flashMoveTopPopup.isShowing()) {
            flashMoveTopPopup.dismiss();
        }
        flashViewsWindowManager.setIsSteady(false);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        FlashBackManager flashBackManager = FlashBackManager.INSTANCE;
        if (flashBackManager.isClearingAllData) {
            LogUtils.d("FlashViewsWindowManager", "all data will be cleared no need to update !");
            return;
        }
        if (!isResourceReleased()) {
            changeArrowBackground();
        }
        if (!isResourceReleased() || flashBackManager.getSize() <= 0) {
            return;
        }
        FlashViewsWindowManager$$ExternalSyntheticLambda0 flashViewsWindowManager$$ExternalSyntheticLambda0 = new FlashViewsWindowManager$$ExternalSyntheticLambda0(0);
        flashViewsWindowManager$$ExternalSyntheticLambda0.f$0 = configuration;
        VarHandle.storeStoreFence();
        flashBackManager.forAllElements(flashViewsWindowManager$$ExternalSyntheticLambda0);
    }

    public final void onPanelViewSizeChanged() {
        if (!this.mIsPanelAdding || isResourceReleased()) {
            return;
        }
        this.mDragViewHelper.hideDragView();
        this.mPanelLayout.getLayoutParams().width = -2;
        this.mPanelLayout.getLayoutParams().height = -2;
        this.mPanelLayout.measure(-2, -2);
        Point pointCalculatePanelSize = calculatePanelSize(DisplayConfigurationManager.getDisplayOrientation());
        if (DisplayConfigurationManager.isLandscape$3()) {
            boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
            boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
            boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
            if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
                this.mFlashPhysicalAnimator.setViewPosition((int) this.mPanelLayout.getTranslationX(), (int) this.mPanelLayout.getTranslationY(), (int) (this.mPanelLayout.getTranslationX() + this.mPanelLayout.getMeasuredWidth()), (int) (this.mPanelLayout.getTranslationY() + pointCalculatePanelSize.y));
            } else {
                boolean z = this.mIsExpand;
                FlashBackViewAdapter flashBackViewAdapter = this.mAdapter;
                if (z) {
                    int showingViewSize = flashBackViewAdapter.getShowingViewSize();
                    this.mPanelLayout.getLayoutParams().width = (DisplayConfigurationManager.getFlashViewsMargin() * (showingViewSize - 1)) + (DisplayConfigurationManager.getFlashViewsWidth() * showingViewSize);
                } else {
                    this.mPanelLayout.getLayoutParams().width = DisplayConfigurationManager.getFlashViewsWidth() * flashBackViewAdapter.getItemCount();
                }
                ViewGroup.LayoutParams layoutParams = this.mPanelLayout.getLayoutParams();
                layoutParams.width = (DisplayConfigurationManager.getArrowWidth() * 2) + layoutParams.width;
                this.mFlashPhysicalAnimator.setViewPosition((int) this.mPanelLayout.getTranslationX(), (int) this.mPanelLayout.getTranslationY(), (int) (this.mPanelLayout.getTranslationX() + this.mPanelLayout.getLayoutParams().width), (int) (this.mPanelLayout.getTranslationY() + pointCalculatePanelSize.y));
            }
        } else {
            this.mFlashPhysicalAnimator.setViewPosition((int) this.mPanelLayout.getTranslationX(), (int) this.mPanelLayout.getTranslationY(), (int) (this.mPanelLayout.getTranslationX() + this.mPanelLayout.getMeasuredWidth()), (int) (this.mPanelLayout.getTranslationY() + pointCalculatePanelSize.y));
        }
        this.mFlashPhysicalAnimator.updateUIItem(this.mPanelView);
    }

    public final void performLongClick(int i) {
        if (isResourceReleased() || this.mRecyclerViewList.size() <= i) {
            return;
        }
        FlashMoveTopPopup flashMoveTopPopup = this.mFlashMoveTopPopup;
        if (flashMoveTopPopup == null || !flashMoveTopPopup.showing) {
            Context context = this.mContext;
            FlashMoveTopView flashMoveTopView = new FlashMoveTopView(context);
            flashMoveTopView.mIsTopView = false;
            View viewInflate = FrameLayout.inflate(context, R.layout.flashback_move_top_view_layout, flashMoveTopView);
            flashMoveTopView.mMoveTopView = viewInflate;
            flashMoveTopView.mMoveTopImage = (ImageView) viewInflate.findViewById(R.id.move_top_image);
            flashMoveTopView.mMoveTopText = (MarqueeTextView) flashMoveTopView.mMoveTopView.findViewById(R.id.move_top_text);
            flashMoveTopView.mLeftArrow = (ImageView) flashMoveTopView.mMoveTopView.findViewById(R.id.move_top_arrow_left);
            flashMoveTopView.mRightArrow = (ImageView) flashMoveTopView.mMoveTopView.findViewById(R.id.move_top_arrow_right);
            flashMoveTopView.mTopArrow = (ImageView) flashMoveTopView.mMoveTopView.findViewById(R.id.move_top_arrow_top);
            flashMoveTopView.mBottomArrow = (ImageView) flashMoveTopView.mMoveTopView.findViewById(R.id.move_top_arrow_bottom);
            boolean z = flashMoveTopView.mIsTopView;
            ImageView imageView = flashMoveTopView.mMoveTopImage;
            if (z) {
                imageView.setImageResource(R.drawable.cancel_move_top_drawable);
                flashMoveTopView.mMoveTopText.setText(R.string.cancel_move_top_str);
            } else {
                imageView.setImageResource(R.drawable.move_top_drawable);
                flashMoveTopView.mMoveTopText.setText(R.string.move_top_str);
            }
            flashMoveTopView.setOnClickListener(this.mFlashMoveTopViewClickListener);
            FlashMoveTopPopup flashMoveTopPopup2 = new FlashMoveTopPopup(flashMoveTopView, -2, -2, false);
            flashMoveTopPopup2.showing = false;
            flashMoveTopPopup2.mPopupView = flashMoveTopView;
            flashMoveTopPopup2.setClippingEnabled(false);
            this.mFlashMoveTopPopup = flashMoveTopPopup2;
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.flash_move_top_popup_width);
            int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.flash_move_top_popup_height);
            this.mFlashMoveTopPopup.setWidth(dimensionPixelSize);
            this.mFlashMoveTopPopup.setHeight(dimensionPixelSize2);
            this.mFlashMoveTopPopup.setAnimationStyle(R.style.moveTopButtonAnimRight);
            this.mFlashMoveTopPopup.setTouchable(true);
            this.mFlashMoveTopPopup.setOutsideTouchable(true);
            ViewState viewState = (ViewState) this.mRecyclerViewList.get(i);
            this.mFlashMoveTopPopup.setTop(viewState.isTop());
            this.mFlashMoveTopPopup.setVisibility(0);
            FlashMoveTopPopup flashMoveTopPopup3 = this.mFlashMoveTopPopup;
            Context context2 = this.mContext;
            LinearLayout linearLayout = (LinearLayout) viewState.view.getParent();
            int translationX = (int) this.mPanelLayout.getTranslationX();
            int translationY = (int) this.mPanelLayout.getTranslationY();
            int displayOrientation = DisplayConfigurationManager.getDisplayOrientation();
            flashMoveTopPopup3.getClass();
            if (linearLayout != null) {
                if (linearLayout.getApplicationWindowToken() == null) {
                    LogUtils.e("FlashMoveTopPopup", "showPopup null window token, no need to show !");
                } else {
                    StringBuilder sb = new StringBuilder("showPopup ");
                    sb.append(linearLayout.getLeft());
                    sb.append(", ");
                    sb.append(linearLayout.getTop());
                    sb.append(", ");
                    sb.append(linearLayout.getRight());
                    sb.append(", ");
                    sb.append(linearLayout.getBottom());
                    DisplayShapeCompat$$ExternalSyntheticOutline0.m(translationX, translationY, ", ", ", ", sb);
                    sb.append(", ");
                    sb.append(displayOrientation);
                    LogUtils.d("FlashMoveTopPopup", sb.toString());
                    flashMoveTopPopup3.showing = true;
                    Point realSize = FlashViewUtil.getRealSize(context2);
                    if (displayOrientation == 1) {
                        int right = linearLayout.getRight() - linearLayout.getLeft();
                        int bottom = ((linearLayout.getBottom() - linearLayout.getTop()) / 2) + (flashMoveTopPopup3.getHeight() / 2);
                        if (translationX > realSize.x / 3) {
                            flashMoveTopPopup3.setAnimationStyle(R.style.moveTopButtonAnimRight);
                            flashMoveTopPopup3.mPopupView.setDirection(1);
                            flashMoveTopPopup3.showAsDropDown(linearLayout, -right, -bottom, 5);
                        } else {
                            flashMoveTopPopup3.setAnimationStyle(R.style.moveTopButtonAnimLeft);
                            flashMoveTopPopup3.mPopupView.setDirection(0);
                            flashMoveTopPopup3.showAsDropDown(linearLayout, right, -bottom, 3);
                        }
                    } else if (displayOrientation == 2) {
                        int right2 = ((linearLayout.getRight() - linearLayout.getLeft()) / 2) - (flashMoveTopPopup3.getWidth() / 2);
                        int height = flashMoveTopPopup3.getHeight() + (linearLayout.getBottom() - linearLayout.getTop());
                        if (translationY > realSize.y / 3) {
                            flashMoveTopPopup3.setAnimationStyle(R.style.moveTopButtonAnimBottom);
                            flashMoveTopPopup3.mPopupView.setDirection(3);
                            flashMoveTopPopup3.showAsDropDown(linearLayout, right2, -height, 3);
                        } else {
                            flashMoveTopPopup3.setAnimationStyle(R.style.moveTopButtonAnimTop);
                            flashMoveTopPopup3.mPopupView.setDirection(2);
                            flashMoveTopPopup3.showAsDropDown(linearLayout, right2, 10, 3);
                        }
                    }
                }
            }
            this.mCurrentViewPosition = i;
        }
    }

    public final void recalculatePanelPosition() {
        View panelArrowLayout;
        int iDipToPixel;
        int arrowWidth;
        this.mLastPanelViewPosition = null;
        if (isResourceReleased()) {
            return;
        }
        boolean z = !this.mIsExpand;
        FlashBackViewAdapter.mFakeSize = 1;
        FlashBackViewAdapter.mUseFake = z;
        sendEmptyMessage(10005);
        if (DisplayConfigurationManager.isLandscape$3()) {
            updatePanelState(StageCoordinatorExt.MIRAGE_ID_BASE);
        } else {
            updatePanelState(0);
        }
        Point pointCalculatePanelSize = calculatePanelSize(DisplayConfigurationManager.getDisplayOrientation());
        LogUtils.d("FlashViewsWindowManager", "recalculatePanelPosition , size=" + pointCalculatePanelSize.x + ", " + pointCalculatePanelSize.y);
        FlashMoveTopPopup flashMoveTopPopup = this.mFlashMoveTopPopup;
        if (flashMoveTopPopup != null) {
            flashMoveTopPopup.setVisibility(8);
        }
        if (!isResourceReleased()) {
            Rect displayBounds = FlashViewUtil.getDisplayBounds(this.mWindowManager);
            if (displayBounds == null) {
                LogUtils.e("FlashViewsWindowManager", "updatePanelPositionWithOrientation exception cause bounds is null!");
            } else {
                boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
                boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
                boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
                if (DisplayConfigurationManager.isPortrait()) {
                    iDipToPixel = (displayBounds.right - FlashViewUtil.dipToPixel(12)) - pointCalculatePanelSize.x;
                    arrowWidth = DisplayConfigurationManager.getArrowWidth();
                } else {
                    iDipToPixel = (displayBounds.right - FlashViewUtil.dipToPixel(12)) - pointCalculatePanelSize.x;
                    arrowWidth = DisplayConfigurationManager.getArrowWidth();
                }
                int i = arrowWidth + iDipToPixel;
                int iDipToPixel2 = DisplayConfigurationManager.isPortrait() ? FlashViewUtil.dipToPixel(100) : ((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice) ? FlashViewUtil.dipToPixel(100) : FlashViewUtil.dipToPixel(42);
                LogUtils.d("FlashViewsWindowManager", "onOrientationChanged display=" + displayBounds + ", panel=" + i + ", " + iDipToPixel2);
                this.mFlashPhysicalAnimator.onOrientationChanged(i, iDipToPixel2, pointCalculatePanelSize.x + i, pointCalculatePanelSize.y + iDipToPixel2);
                this.mPanelLayout.setTranslationX((float) i);
                this.mPanelLayout.setTranslationY((float) iDipToPixel2);
            }
        }
        onPanelViewSizeChanged();
        if (this.mRecyclerViewList.size() <= 1 || isResourceReleased()) {
            return;
        }
        changeArrowBackground();
        if (DisplayConfigurationManager.isPortrait()) {
            this.mPanelArrowLayoutPort.setVisibility(0);
            changeArrowLinearLandVisibility(getPanelState());
        } else if (DisplayConfigurationManager.isLandscape$3()) {
            boolean zIsFoldDevice2 = SettingsUtils.isFoldDevice();
            boolean zIsTabletDevice2 = SettingsUtils.isTabletDevice();
            boolean zIsFoldExpandMode2 = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
            if ((zIsFoldDevice2 || zIsTabletDevice2) && (!zIsFoldDevice2 || zIsFoldExpandMode2)) {
                this.mPanelArrowLayoutPort.setVisibility(0);
                changeArrowLinearLandVisibility(getPanelState());
            } else {
                changeArrowLinearLandVisibility(getPanelState());
                this.mPanelArrowLayoutPort.setVisibility(8);
            }
        }
        if (isResourceReleased() || (panelArrowLayout = getPanelArrowLayout()) == null) {
            return;
        }
        panelArrowLayout.setTranslationX(0.0f);
        panelArrowLayout.setTranslationY(0.0f);
    }

    public final void recordPanelViewPosition() {
        if (isResourceReleased()) {
            return;
        }
        this.mLastPanelViewPosition = new Point((int) this.mPanelView.getTranslationX(), (int) this.mPanelView.getTranslationY());
    }

    public final void releaseResource() {
        if (isResourceReleased()) {
            return;
        }
        LogUtils.i("FlashViewsWindowManager", "releaseResource.");
        this.mPanelView = null;
        this.mRecyclerView = null;
        this.mPanelLayout = null;
        this.mStackContainerLayout = null;
        this.mPanelArrowLayoutPort = null;
        this.mPanelArrowLayoutLand = null;
        this.mPanelArrowLayoutLandLeft = null;
        this.mPanelArrowBtnPort = null;
        this.mPanelArrowBtnLand = null;
        this.mPanelArrowBtnLandLeft = null;
        this.mViewHolderAnimator = null;
        this.mAnimationHelper = null;
        this.mAdapter = null;
        FlashBackViewAdapter.mFakeSize = 1;
        FlashBackViewAdapter.mUseFake = false;
        this.mItemDecoration = null;
        DragViewHelper dragViewHelper = this.mDragViewHelper;
        dragViewHelper.isDragging = false;
        dragViewHelper.listener.stateChanged(false);
        synchronized (this.mResourceListeners) {
            this.mResourceListeners.forEach(new FlashViewsWindowManager$$ExternalSyntheticLambda2(3));
        }
        this.mShowAnimation = false;
        this.mIsExpand = false;
        FlashPhysicalAnimator flashPhysicalAnimator = this.mFlashPhysicalAnimator;
        if (flashPhysicalAnimator != null) {
            flashPhysicalAnimator.releasePhysicalAnimator();
            this.mFlashPhysicalAnimator = null;
        }
        FlashMoveTopPopup flashMoveTopPopup = this.mFlashMoveTopPopup;
        if (flashMoveTopPopup != null && flashMoveTopPopup.isShowing()) {
            this.mFlashMoveTopPopup.dismiss();
        }
        DisplayConfigurationManager.unregisterConfigurationListener(this);
    }

    @Override // com.oplus.flashback.manager.IFlashViewsWindow
    public final boolean requestFocus(ViewState viewState, String str) {
        LogUtils.d("FlashViewsWindowManager", "requestFocus view : " + viewState + ", reason : " + str);
        FlashViewsWindowManager$$ExternalSyntheticLambda3 flashViewsWindowManager$$ExternalSyntheticLambda3 = new FlashViewsWindowManager$$ExternalSyntheticLambda3(1);
        flashViewsWindowManager$$ExternalSyntheticLambda3.f$0 = this;
        flashViewsWindowManager$$ExternalSyntheticLambda3.f$1 = viewState;
        flashViewsWindowManager$$ExternalSyntheticLambda3.f$2 = str;
        VarHandle.storeStoreFence();
        post(flashViewsWindowManager$$ExternalSyntheticLambda3);
        return true;
    }

    public final void resetTopItemDecoration(int i) {
        if (isResourceReleased()) {
            return;
        }
        FlashBackRecyclerView flashBackRecyclerView = this.mRecyclerView;
        boolean z = flashBackRecyclerView.mEnable;
        flashBackRecyclerView.mEnable = z;
        if (!z || flashBackRecyclerView.getItemDecorationCount() <= 0) {
            return;
        }
        FlashViewItemDecoration flashViewItemDecoration = (FlashViewItemDecoration) flashBackRecyclerView.getItemDecorationAt(0);
        flashBackRecyclerView.removeItemDecorationAt(0);
        flashViewItemDecoration.setSpace(i);
        flashBackRecyclerView.addItemDecoration(flashViewItemDecoration, 0);
        flashBackRecyclerView.mEnable = false;
    }

    public void setExpanded(boolean z) {
        LogUtils.d("FlashViewsWindowManager", "setExpanded lastExpand = " + this.mIsExpand + ", newExpanded = " + z);
        this.mIsExpand = z;
    }

    public void setIsSteady(boolean z) {
        this.mIsSteady = z;
    }

    public final void showPanelArrowIfNeed() {
        LinearLayout linearLayout;
        if (this.mRecyclerViewList.size() <= 1 || isResourceReleased()) {
            return;
        }
        changeArrowDirection();
        if (DisplayConfigurationManager.isPortrait()) {
            this.mPanelArrowLayoutPort.setVisibility(0);
            this.mPanelArrowLayoutLand.setVisibility(4);
            this.mPanelArrowLayoutLandLeft.setVisibility(4);
            return;
        }
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
        if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
            this.mPanelArrowLayoutPort.setVisibility(0);
            this.mPanelArrowLayoutLand.setVisibility(4);
            this.mPanelArrowLayoutLandLeft.setVisibility(4);
            return;
        }
        int panelState = getPanelState();
        if (panelState != 0) {
            if (panelState == 10000) {
                linearLayout = this.mPanelArrowLayoutLandLeft;
            } else if (panelState == 10001) {
                linearLayout = this.mPanelArrowLayoutLand;
            }
            linearLayout.setVisibility(0);
            this.mPanelArrowLayoutPort.setVisibility(8);
        }
        LogUtils.d("FlashViewsWindowManager", " return left because current state is null");
        linearLayout = this.mPanelArrowLayoutLand;
        linearLayout.setVisibility(0);
        this.mPanelArrowLayoutPort.setVisibility(8);
    }

    @Override // com.oplus.flashback.manager.IFlashViewsWindow
    public final void showViews(ViewState viewState, String str) {
        LogUtils.d("FlashViewsWindowManager", "showViews " + viewState + ", " + this.mIsExpand + ", " + str);
        boolean z = this.mIsPanelAdding;
        AnonymousClass3 anonymousClass3 = this.mHandler;
        if ((!z || this.mWindowExitAnimationRunning) && this.mOplusModeObserver.checkIfCanAddPanelView()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 10001;
            messageObtain.arg1 = ZoomWindowObserver.isShowZoomWindow(viewState.packageName) ? 1 : 0;
            anonymousClass3.sendMessage(messageObtain);
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 10003;
        messageObtain2.obj = viewState;
        Bundle bundle = new Bundle();
        bundle.putString("reason", str);
        messageObtain2.setData(bundle);
        anonymousClass3.sendMessage(messageObtain2);
    }

    public final void startPanelArrowAnim() {
        if (isResourceReleased()) {
            return;
        }
        changeArrowDirection();
        if (DisplayConfigurationManager.isPortrait()) {
            this.mPanelArrowLayoutPort.setVisibility(0);
            this.mPanelArrowLayoutLand.setVisibility(4);
            this.mPanelArrowLayoutLandLeft.setVisibility(4);
            return;
        }
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
        if ((!zIsFoldDevice && !zIsTabletDevice) || (zIsFoldDevice && !zIsFoldExpandMode)) {
            changeArrowLinearLandVisibility(getPanelState());
            this.mPanelArrowLayoutPort.setVisibility(8);
        } else {
            this.mPanelArrowLayoutPort.setVisibility(0);
            this.mPanelArrowLayoutLand.setVisibility(4);
            this.mPanelArrowLayoutLandLeft.setVisibility(4);
        }
    }

    public final void updatePanelState(int i) {
        int panelState = getPanelState();
        FlashBackPanelLandLayoutManager flashBackPanelLandLayoutManager = this.mLandManager;
        if (flashBackPanelLandLayoutManager.mPanelState != i) {
            flashBackPanelLandLayoutManager.mPanelState = i;
        }
        if (panelState != i || (i == 10000 && !this.mLinearLayoutManager.getReverseLayout())) {
            this.mRecyclerView.removeItemDecoration(this.mItemDecoration);
            boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
            boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
            boolean zIsFoldExpandMode = SettingsUtils.isFoldExpandMode(this.mPanelLayout.getContext());
            int i2 = 1;
            z = true;
            boolean z = true;
            i2 = 1;
            if (i == 10000) {
                this.mLinearLayoutManager.setOrientation(((zIsFoldDevice && zIsFoldExpandMode) || zIsTabletDevice) ? 1 : 0);
                AnonymousClass1 anonymousClass1 = this.mLinearLayoutManager;
                if ((zIsFoldDevice || zIsTabletDevice) && (!zIsFoldDevice || zIsFoldExpandMode)) {
                    z = false;
                }
                anonymousClass1.setReverseLayout(z);
            } else if (i == 10001) {
                AnonymousClass1 anonymousClass12 = this.mLinearLayoutManager;
                if ((!zIsFoldDevice || !zIsFoldExpandMode) && !zIsTabletDevice) {
                    i2 = 0;
                }
                anonymousClass12.setOrientation(i2);
                this.mLinearLayoutManager.setReverseLayout(false);
            } else if (i == 0) {
                this.mLinearLayoutManager.setOrientation(1);
                this.mLinearLayoutManager.setReverseLayout(false);
            }
            this.mRecyclerView.addItemDecoration(this.mItemDecoration);
        }
    }

    public final void updatePanelViewPosition(float f, float f2) {
        if (!this.mIsPanelAdding || isResourceReleased()) {
            return;
        }
        this.mPanelView.setTranslationX(f);
        this.mPanelView.setTranslationY(f2);
        this.mFlashPhysicalAnimator.offsetViewPosition((int) f, (int) f2);
    }
}
