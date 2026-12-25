package com.android.systemui.statusbar.notification.stack;

import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.MathUtils;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.OplusSpringOverScroller;
import android.widget.ScrollView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.animation.ObjectAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TrackGroupUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.LogWindowBase;
import com.android.systemui.OplusExpandHelperEx;
import com.android.systemui.R;
import com.android.systemui.SwipeHelper;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.notification.stackednotification.NotificationGroupSplitEx;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.notifications.ui.YSpace;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.panelanimation.notification.NotificationRowShowAnimationEx;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticLambda3;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.QSHeaderBoundsProvider;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.QuickSettingsControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.shade.QuickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeStateTraceLogger;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.EntryWithDismissStats;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategy;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeIconView;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimationEvent;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator.AnonymousClass2;
import com.android.systemui.statusbar.notification.stack.shared.model.AccessibilityScrollEvent;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ScrollAdapter;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.Assert;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.SeparateModeHelper;
import com.android.systemui.util.state.DownstreamObservableState;
import com.android.systemui.util.state.ObservableState;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.base.RowAnimatorExt;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import com.oplus.systemui.statusbar.notification.stack.NotificationRoundnessManagerExtImp;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationStackScrollLayout extends ViewGroup implements Dumpable, NotificationScrollView {
    public static final /* synthetic */ int $r8$clinit = 0;

    @VisibleForTesting
    static final float RUBBER_BAND_FACTOR_NORMAL = 0.1f;
    public final AnonymousClass4 collectVisibleLocationsCallable;
    public int mActivePointerId;
    public final ArrayList mAddedHeadsUpChildren;
    public final AmbientState mAmbientState;
    public boolean mAnimExpandBecauseOfUserSlid;
    public boolean mAnimateNextTopPaddingChange;
    public boolean mAnimateStackYForContentHeightChange;
    public final ArrayList mAnimationEvents;
    public final HashSet mAnimationFinishedRunnables;
    public boolean mAnimationRunning;
    public boolean mAnimationsEnabled;
    public final Rect mBackgroundAnimationRect;
    public float mBackgroundXFactor;
    public boolean mBackwardScrollable;
    public RenderEffect mBlurEffect;
    public final RenderNode mBlurNode;
    public float mBlurRadius;
    public int mBottomPadding;
    public boolean mChangePositionInProgress;
    public boolean mCheckForLeavebehind;
    public boolean mChildTransferInProgress;
    public final ArrayList mChildrenChangingPositions;
    public final HashSet mChildrenToAddAnimated;
    public final ArrayList mChildrenToRemoveAnimated;
    public boolean mChildrenUpdateRequested;
    public final AnonymousClass1 mChildrenUpdater;
    public ClearAllAnimationListener mClearAllAnimationListener;
    public Runnable mClearAllFinishedWhilePanelExpandedRunnable;
    public boolean mClearAllInProgress;
    public ClearAllListener mClearAllListener;
    public final HashSet mClearTransientViewsWhenFinished;
    public final Rect mClipRect;
    public int mContentHeight;
    public boolean mContinuousShadowUpdate;
    public NotificationStackScrollLayoutController mController;
    public int mCornerRadius;
    public int mCurrentStackHeight;
    public boolean mDisallowDismissInThisMotion;
    public boolean mDisallowScrollingInThisMotion;
    public boolean mDisallowTableScrollingInThisMotion;
    public boolean mDismissUsingRowTranslationX;
    public boolean mDontReportNextOverScroll;
    public int mDownX;
    public StackScrollerDecorView mEmptyShadeView;
    public boolean mEverythingNeedsAnimation;
    public final ExpandHelper mExpandHelper;
    public final AnonymousClass11 mExpandHelperCallback;
    public ExpandableNotificationRow mExpandedGroupView;
    public float mExpandedHeight;
    public final ArrayList mExpandedHeightListeners;
    public boolean mExpandedInThisMotion;
    public boolean mExpandingNotification;
    public ExpandableNotificationRow mExpandingNotificationRow;
    public final NotificationStackScrollLayoutExt mExt;
    public Runnable mFinishScrollingCallback;
    public boolean mFlingAfterUpEvent;
    public FooterView mFooterView;
    public boolean mForceNoOverlappingRendering;
    public View mForcedScroll;
    public boolean mForwardScrollable;
    public final HashSet mFromMoreCardAdditions;
    public int mGapHeight;
    public long mGoToFullShadeDelay;
    public boolean mGoToFullShadeNeedsAnimation;
    public final GroupExpansionManager mGroupExpansionManager;
    public final GroupMembershipManager mGroupMembershipManager;

    @VisibleForTesting
    boolean mHeadsUpAnimatingAway;
    public Consumer mHeadsUpAnimatingAwayListener;
    public final HeadsUpAnimator mHeadsUpAnimator;
    public final AnonymousClass10 mHeadsUpCallback;
    public final Map mHeadsUpChangeAnimations;
    public boolean mHeadsUpGoingAwayAnimationsAllowed;
    public final ListenerSet mHeadsUpHeightChangedListeners;
    public int mHeadsUpInset;
    public boolean mHideSensitiveNeedsAnimation;
    public Interpolator mHideXInterpolator;
    public boolean mHighPriorityBeforeSpeedBump;

    @VisibleForTesting
    int mImeInset;
    public boolean mInHeadsUpPinnedMode;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public final AnonymousClass5 mInsetsCallback;
    public float mInterpolatedHideAmount;
    public float mIntrinsicContentHeight;
    public int mIntrinsicPadding;
    public boolean mIsBeingDragged;
    public boolean mIsClipped;
    public boolean mIsExpanded;
    public boolean mIsExpansionChanging;
    public boolean mIsInsetAnimationRunning;
    public boolean mKeyguardBypassEnabled;
    public int mLastMotionY;
    public float mLastSentAppear;
    public float mLastSentExpandedHeight;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda0 mLastUpdateSidePaddingDumpStringSupplier;
    public LaunchAnimationParameters mLaunchAnimationParams;
    public final Path mLaunchedNotificationClipPath;
    public final float[] mLaunchedNotificationRadii;
    public boolean mLaunchingNotification;
    public boolean mLaunchingNotificationNeedsToBeClipped;
    public float mLinearHideAmount;
    public OnNotificationLocationsChangedListener mLocationsChangedListener;
    public NotificationStackScrollLogger mLogger;
    public int mMaxDisplayedNotifications;
    public int mMaxLayoutHeight;
    public float mMaxOverScroll;
    public int mMaxScrollAfterExpand;
    public int mMaxTopPadding;
    public int mMaximumVelocity;
    public int mMinInteractionHeight;
    public float mMinTopOverScrollToEscape;
    public int mMinimumPaddings;
    public int mMinimumSpacingBetweenChildren;
    public int mMinimumVelocity;
    public boolean mNeedViewResizeAnimation;
    public boolean mNeedsAnimation;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda2 mNotGoneIndexComparator;
    public NotificationPanelViewController mNotificationPanelController;
    public final NotificationRowShowAnimationEx mNotificationRowShowAnimationEx;
    public NotificationStackSizeCalculator mNotificationStackSizeCalculator;
    public final AnonymousClass9 mObservableLeft;
    public final AnonymousClass6 mOnChildHeightChangedListener;
    public final AnonymousClass7 mOnChildSensitivityChangedListener;
    public OnEmptySpaceClickListener mOnEmptySpaceClickListener;
    public ExpandableView.OnHeightChangedListener mOnHeightChangedListener;
    public Runnable mOnHeightChangedRunnable;
    public Runnable mOnKeyguardTopLevelNotificationRemovedRunnable;
    public boolean mOnScrollToTop;
    public Consumer mOnStackYChanged;
    public boolean mOnlyScrollingInThisMotion;
    public OplusDispatchDrawHook mOplusDispatchDrawHook;
    public final AnonymousClass3 mOutlineProvider;
    public float mOverScrolledBottomPixels;
    public float mOverScrolledTopPixels;
    public int mOverflingDistance;
    public OnOverscrollTopChangedListener mOverscrollTopChangedListener;
    public int mOwnScrollY;
    public int mPaddingBetweenElements;
    public boolean mPanelTracking;
    public boolean mPulsing;
    public QSHeaderBoundsProvider mQSHeaderBoundsProvider;
    public float mQsExpansionFraction;
    public boolean mQsFullScreen;
    public final Rect mQsHeaderBound;
    public int mQsScrollBoundaryPosition;
    public int mQsTilePadding;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda4 mReflingAndAnimateScroll;
    public Rect mRequestedClipBounds;
    public Runnable mResetUserExpandedStatesRunnable;
    public final float[] mRoundedClipCornerRadii;
    public final Path mRoundedClipPath;
    public int mRoundedRectClippingBottom;
    public int mRoundedRectClippingLeft;
    public int mRoundedRectClippingRight;
    public int mRoundedRectClippingTop;
    public int mRoundedRectClippingYTranslation;
    public final AnonymousClass1 mRunningAnimationUpdater;
    public final AnonymousClass8 mScrollAdapter;
    public Consumer mScrollListener;
    public final ScrollViewFields mScrollViewFields;
    public boolean mScrollable;
    public boolean mScrolledToTopOnFirstDown;
    public OplusSpringOverScroller mScroller;
    public boolean mScrollingEnabled;
    public final NotificationSectionsManager mSectionsManager;
    public ShadeController mShadeController;
    public boolean mShadeNeedsToClose;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda1 mShadowUpdater;
    public NotificationShelf mShelf;
    public boolean mShouldShowShelfOnly;
    public boolean mShouldSkipTopPaddingAnimationAfterFold;
    public boolean mShouldUseRoundedRectClipping;
    public boolean mShouldUseSplitNotificationShade;
    public int mSidePaddings;
    public float mSlopMultiplier;
    public int mSpeedBumpIndex;
    public boolean mSpeedBumpIndexDirty;
    public final int mSplitShadeMinContentHeight;
    public SplitShadeStateController mSplitShadeStateController;
    public final StackScrollAlgorithm mStackScrollAlgorithm;
    public final StackStateAnimator mStateAnimator;

    @VisibleForTesting
    int mStatusBarHeight;
    public int mStatusBarState;
    public boolean mSuppressChildrenMeasureAndLayout;
    public NotificationSwipeHelper mSwipeHelper;
    public final ArrayList mSwipedOutViews;
    public final float[] mTempFloat2;
    public final int[] mTempInt2;
    public final ArrayList mTmpHeadsUpChangeAnimations;
    public final ArrayList mTmpNonOverlapChildren;
    public final Rect mTmpRect;
    public final ArrayList mTmpSortedChildren;
    public final ArrayDeque mTmpStack;
    public ExpandableNotificationRow mTopHeadsUpRow;
    public boolean mTopPaddingNeedsAnimation;
    public float mTopPaddingOverflow;
    public NotificationStackScrollLayoutController.TouchHandler mTouchHandler;
    public boolean mTouchIsClick;
    public int mTouchSlop;
    public float mTranslationY;
    public float mTranslationYForLightOSCapsule;
    public float mTranslationYForPanelAnim;
    public VelocityTracker mVelocityTracker;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda2 mViewPositionComparator;
    public int mWaterfallTopInset;
    public boolean mWillExpand;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationStackScrollLayout this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            switch (this.$r8$classId) {
                case 0:
                    NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
                    int i = NotificationStackScrollLayout.$r8$clinit;
                    notificationStackScrollLayout.updateForcedScroll();
                    this.this$0.updateChildren$1();
                    NotificationStackScrollLayout notificationStackScrollLayout2 = this.this$0;
                    notificationStackScrollLayout2.mChildrenUpdateRequested = false;
                    notificationStackScrollLayout2.getViewTreeObserver().removeOnPreDrawListener(this);
                    break;
                default:
                    NotificationStackScrollLayout notificationStackScrollLayout3 = this.this$0;
                    notificationStackScrollLayout3.mShelf.updateAppearance();
                    notificationStackScrollLayout3.avoidNotificationOverlaps();
                    break;
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$10, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass10 implements HeadsUpTouchHelper.Callback {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.Callback
        public final ExpandableView getChildAtRawPosition(float f, float f2) {
            return this.this$0.getChildAtRawPosition(f, f2);
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.Callback
        public Context getContext() {
            return ((ViewGroup) this.this$0).mContext;
        }

        @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper.Callback
        public final boolean isExpanded() {
            return this.this$0.mIsExpanded;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$11, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass11 implements ExpandHelper.Callback {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // com.android.systemui.notifications.ui.composable.SwipeToExpandCallback
        public final boolean canChildBeExpanded(View view) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            if (!(view instanceof ExpandableNotificationRow)) {
                return false;
            }
            NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = notificationStackScrollLayout.mExt;
            if (notificationStackScrollLayoutExt != null && !notificationStackScrollLayoutExt.canChildBeExpandedByDragGesture(view)) {
                return false;
            }
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            if (!expandableNotificationRow.isExpandable() || expandableNotificationRow.areGutsExposed()) {
                return false;
            }
            return notificationStackScrollLayout.mIsExpanded || !expandableNotificationRow.mPinnedStatus.isPinned();
        }

        @Override // com.android.systemui.notifications.ui.composable.SwipeToExpandCallback
        public final ExpandableView getChildAtRawPosition(float f, float f2) {
            return this.this$0.getChildAtRawPosition(f, f2);
        }

        public final void onFinishExpandFlingFollow(float f) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            SeparateModeHelper separateModeHelper = SeparateModeHelper.INSTANCE;
            if (separateModeHelper.getSeparateMode() && notificationStackScrollLayout.mDisallowScrollingInThisMotion) {
                if (((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayout.mExt).isOverBorder(notificationStackScrollLayout.mOwnScrollY)) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NOTIFICATION, "StackScroller", "SeparateMode -> mDisallowScrollingInThisMotion = true ~ try startRebound");
                    }
                    ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayout.mExt).startRebound();
                }
            }
            float topPadding = notificationStackScrollLayout.getTopPadding() - notificationStackScrollLayout.mExt.getQuickQsOffsetHeight();
            if (separateModeHelper.getSeparateMode() || notificationStackScrollLayout.mQsFullScreen || notificationStackScrollLayout.mQsExpansionFraction != 0.0f || notificationStackScrollLayout.mShouldUseSplitNotificationShade) {
                return;
            }
            if (!(notificationStackScrollLayout.mIsBeingDragged && !notificationStackScrollLayout.mDisallowScrollingInThisMotion && notificationStackScrollLayout.mScrollingEnabled) && notificationStackScrollLayout.mOwnScrollY < topPadding) {
                notificationStackScrollLayout.tryFlingScrollClamp((int) (-f));
                notificationStackScrollLayout.endDrag$1();
            }
        }

        @Override // com.android.systemui.ExpandHelper.Callback, com.android.systemui.notifications.ui.composable.SwipeToExpandCallback
        public void setExpansionCancelled(View view) {
            if (view instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) view).setGroupExpansionChanging(false);
            }
        }

        @Override // com.android.systemui.notifications.ui.composable.SwipeToExpandCallback
        public final void setUserExpandedChild(View view, boolean z) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (z && notificationStackScrollLayout.onKeyguard()) {
                    expandableNotificationRow.setUserSwipingToExpandRow(false);
                    notificationStackScrollLayout.updateContentHeight();
                    notificationStackScrollLayout.notifyHeightChangeListener(expandableNotificationRow, false);
                } else {
                    expandableNotificationRow.setUserExpanded(z, true);
                    expandableNotificationRow.onExpandedByGesture(z);
                    if (z) {
                        notificationStackScrollLayout.mAnimExpandBecauseOfUserSlid = true;
                    }
                }
            }
        }

        @Override // com.android.systemui.notifications.ui.composable.SwipeToExpandCallback
        public final void setUserSwipingToExpand(View view, boolean z) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                boolean z2 = expandableNotificationRow.mUserExpanded;
                expandableNotificationRow.setUserSwipingToExpandRow(z);
                if (z2 != z) {
                    expandableNotificationRow.notifyHeightChanged("NSSL.setUserSwipingToExpand", false);
                }
            }
            notificationStackScrollLayout.cancelLongPress();
            notificationStackScrollLayout.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$4, reason: invalid class name */
    public final class AnonymousClass4 implements Callable {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            int i = NotificationStackScrollLayout.$r8$clinit;
            HashMap map = new HashMap();
            int childCount = notificationStackScrollLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i2);
                if (expandableView instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) expandableView).collectVisibleLocations(map);
                }
            }
            return map;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$6, reason: invalid class name */
    public final class AnonymousClass6 implements ExpandableView.OnHeightChangedListener {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
        public final void onHeightChanged(ExpandableView expandableView, boolean z, String str) {
            this.this$0.onChildHeightChanged(expandableView, z);
        }

        @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
        public final void onReset(ExpandableView expandableView) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            ((ExpandableNotificationRow) expandableView).setAnimationRunning((notificationStackScrollLayout.mAnimationsEnabled || notificationStackScrollLayout.mPulsing) && (notificationStackScrollLayout.mIsExpanded || NotificationStackScrollLayout.isPinnedHeadsUp(expandableView)));
            ((ExpandableNotificationRow) expandableView).setChronometerRunning(notificationStackScrollLayout.mIsExpanded);
            if (notificationStackScrollLayout.mTopHeadsUpRow == expandableView) {
                Iterator<Object> it = notificationStackScrollLayout.mHeadsUpHeightChangedListeners.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$7, reason: invalid class name */
    public final class AnonymousClass7 implements PipelineEntry.OnSensitivityChangedListener {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry.OnSensitivityChangedListener
        public final void onSensitivityChanged(NotificationEntry notificationEntry) {
            ExpandableNotificationRow row;
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayout.mExt).notifyUpdateAodState();
            if (notificationStackScrollLayout.mAnimationsEnabled) {
                notificationStackScrollLayout.mHideSensitiveNeedsAnimation = true;
                notificationStackScrollLayout.requestChildrenUpdate$1();
            }
            if (((Boolean) notificationEntry.mSensitive.getValue()).booleanValue() || (row = notificationEntry.getRow()) == null) {
                return;
            }
            NotificationMenuRowPlugin provider = row.getProvider();
            if (provider instanceof NotificationMenuRow) {
                ((NotificationMenuRow) provider).onNotificationUpdated();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$8, reason: invalid class name */
    public final class AnonymousClass8 implements ScrollAdapter {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // com.android.systemui.statusbar.policy.ScrollAdapter
        public View getHostView() {
            return this.this$0;
        }

        public final boolean isScrolledToTop() {
            return this.this$0.getOwnScrollY() == 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$9, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass9 extends DownstreamObservableState {
        public AnonymousClass9() {
        }

        @Override // com.android.systemui.util.state.DownstreamObservableState
        public final Object pollValue() {
            return Integer.valueOf(NotificationStackScrollLayout.this.getLeft());
        }

        @Override // com.android.systemui.util.state.DownstreamObservableState
        public final DisposableHandle subscribeUpstream(Function1 function1) {
            NotificationStackScrollLayout$9$$ExternalSyntheticLambda0 notificationStackScrollLayout$9$$ExternalSyntheticLambda0 = new NotificationStackScrollLayout$9$$ExternalSyntheticLambda0();
            notificationStackScrollLayout$9$$ExternalSyntheticLambda0.f$0 = this;
            notificationStackScrollLayout$9$$ExternalSyntheticLambda0.f$1 = function1;
            VarHandle.storeStoreFence();
            NotificationStackScrollLayout.this.addOnLayoutChangeListener(notificationStackScrollLayout$9$$ExternalSyntheticLambda0);
            NotificationStackScrollLayout$9$$ExternalSyntheticLambda1 notificationStackScrollLayout$9$$ExternalSyntheticLambda1 = new NotificationStackScrollLayout$9$$ExternalSyntheticLambda1();
            notificationStackScrollLayout$9$$ExternalSyntheticLambda1.f$0 = this;
            notificationStackScrollLayout$9$$ExternalSyntheticLambda1.f$1 = notificationStackScrollLayout$9$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            return notificationStackScrollLayout$9$$ExternalSyntheticLambda1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ClearAllAnimationListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ClearAllListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnEmptySpaceClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnNotificationLocationsChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnOverscrollTopChangedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OplusDispatchDrawHook {
    }

    public static void $r8$lambda$XQDp92GG8GX3tn1c7yn7RHDHouY(NotificationStackScrollLayout notificationStackScrollLayout, IndentingPrintWriter indentingPrintWriter, long j, String[] strArr) {
        DumpUtilsKt.println(indentingPrintWriter, "pulsing", Boolean.valueOf(notificationStackScrollLayout.mPulsing));
        DumpUtilsKt.println(indentingPrintWriter, "expanded", Boolean.valueOf(notificationStackScrollLayout.mIsExpanded));
        DumpUtilsKt.println(indentingPrintWriter, "headsUpPinned", Boolean.valueOf(notificationStackScrollLayout.mInHeadsUpPinnedMode));
        DumpUtilsKt.println(indentingPrintWriter, "roundedRectClipping", Boolean.valueOf(notificationStackScrollLayout.mShouldUseRoundedRectClipping));
        DumpUtilsKt.println(indentingPrintWriter, "negativeRoundedRectClipping", Boolean.FALSE);
        DumpUtilsKt.println(indentingPrintWriter, "qsClipDismiss", Boolean.valueOf(notificationStackScrollLayout.mDismissUsingRowTranslationX));
        DumpUtilsKt.println(indentingPrintWriter, "visibility", DumpUtilsKt.visibilityString(notificationStackScrollLayout.getVisibility()));
        DumpUtilsKt.println(indentingPrintWriter, "alpha", Float.valueOf(notificationStackScrollLayout.getAlpha()));
        DumpUtilsKt.println(indentingPrintWriter, "suppressChildrenMeasureLayout", Boolean.valueOf(notificationStackScrollLayout.mSuppressChildrenMeasureAndLayout));
        DumpUtilsKt.println(indentingPrintWriter, "hideAmount", Float.valueOf(notificationStackScrollLayout.mAmbientState.getHideAmount()));
        DumpUtilsKt.println(indentingPrintWriter, "maxDisplayedNotifications", Integer.valueOf(notificationStackScrollLayout.mMaxDisplayedNotifications));
        DumpUtilsKt.println(indentingPrintWriter, "bottomPadding", Integer.valueOf(notificationStackScrollLayout.mBottomPadding));
        indentingPrintWriter.append("roundedRectClipping{l=").print(notificationStackScrollLayout.mRoundedRectClippingLeft);
        indentingPrintWriter.append(" t=").print(notificationStackScrollLayout.mRoundedRectClippingTop);
        indentingPrintWriter.append(" r=").print(notificationStackScrollLayout.mRoundedRectClippingRight);
        indentingPrintWriter.append(" b=").print(notificationStackScrollLayout.mRoundedRectClippingBottom);
        indentingPrintWriter.append(" +y=").print(notificationStackScrollLayout.mRoundedRectClippingYTranslation);
        indentingPrintWriter.append("} topRadius=").print(notificationStackScrollLayout.mRoundedClipCornerRadii[0]);
        indentingPrintWriter.append(" bottomRadius=").println(notificationStackScrollLayout.mRoundedClipCornerRadii[4]);
        DumpUtilsKt.println(indentingPrintWriter, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, Float.valueOf(notificationStackScrollLayout.getTranslationX()));
        DumpUtilsKt.println(indentingPrintWriter, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, Float.valueOf(notificationStackScrollLayout.getTranslationY()));
        DumpUtilsKt.println(indentingPrintWriter, "translationZ", Float.valueOf(notificationStackScrollLayout.getTranslationZ()));
        DumpUtilsKt.println(indentingPrintWriter, "minimumPaddings", Integer.valueOf(notificationStackScrollLayout.mMinimumPaddings));
        DumpUtilsKt.println(indentingPrintWriter, "qsTilePadding", Integer.valueOf(notificationStackScrollLayout.mQsTilePadding));
        DumpUtilsKt.println(indentingPrintWriter, "sidePaddings", Integer.valueOf(notificationStackScrollLayout.mSidePaddings));
        notificationStackScrollLayout.mLastUpdateSidePaddingDumpStringSupplier.getClass();
        DumpUtilsKt.println(indentingPrintWriter, "lastUpdateSidePadding", "(Not yet measured)");
        DumpUtilsKt.println(indentingPrintWriter, "elapsedRealtime", Long.valueOf(j));
        DumpUtilsKt.println(indentingPrintWriter, "shouldUseSplitNotificationShade", Boolean.valueOf(notificationStackScrollLayout.mShouldUseSplitNotificationShade));
        DumpUtilsKt.println(indentingPrintWriter, "ownScrollY", Integer.valueOf(notificationStackScrollLayout.mOwnScrollY));
        DumpUtilsKt.println(indentingPrintWriter, "isAnimating", Boolean.valueOf(notificationStackScrollLayout.mStateAnimator.isRunning()));
        if (notificationStackScrollLayout.mStateAnimator.isRunning()) {
            StackStateAnimator stackStateAnimator = notificationStackScrollLayout.mStateAnimator;
            if (!stackStateAnimator.mAnimatorSet.isEmpty()) {
                ArrayList<String> animatorDumpString = ((RowAnimatorExt) DependencyEx.sDependency.getDependency(RowAnimatorExt.class)).formatAnimatorDumpString(stackStateAnimator.mAnimatorSet, stackStateAnimator.mHostLayout);
                IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(indentingPrintWriter);
                indentingPrintWriterAsIndenting.append("runningAnimations").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(stackStateAnimator.mAnimatorSet.size());
                StackStateAnimator$$ExternalSyntheticLambda11 stackStateAnimator$$ExternalSyntheticLambda11 = new StackStateAnimator$$ExternalSyntheticLambda11(1);
                stackStateAnimator$$ExternalSyntheticLambda11.f$0 = animatorDumpString;
                stackStateAnimator$$ExternalSyntheticLambda11.f$1 = indentingPrintWriterAsIndenting;
                VarHandle.storeStoreFence();
                DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, stackStateAnimator$$ExternalSyntheticLambda11);
            }
        }
        notificationStackScrollLayout.mNotificationStackSizeCalculator.dump(indentingPrintWriter, strArr);
        DumpUtilsKt.println(indentingPrintWriter, "intrinsicContentHeight", Float.valueOf(notificationStackScrollLayout.getIntrinsicContentHeight()));
        DumpUtilsKt.println(indentingPrintWriter, "contentHeight", Integer.valueOf(notificationStackScrollLayout.getContentHeight()));
        DumpUtilsKt.println(indentingPrintWriter, "topPadding", Integer.valueOf(notificationStackScrollLayout.getTopPadding()));
        DumpUtilsKt.println(indentingPrintWriter, "maxTopPadding", Integer.valueOf(notificationStackScrollLayout.getMaxTopPadding()));
        DumpUtilsKt.println(indentingPrintWriter, "qsExpandFraction", Float.valueOf(notificationStackScrollLayout.getQsExpansionFraction()));
        DumpUtilsKt.println(indentingPrintWriter, "scrollY", Integer.valueOf(notificationStackScrollLayout.mAmbientState.getScrollY()));
        DumpUtilsKt.println(indentingPrintWriter, "showShelfOnly", Boolean.valueOf(notificationStackScrollLayout.mShouldShowShelfOnly));
        DumpUtilsKt.println(indentingPrintWriter, "ambientStateSwipingUp", Boolean.valueOf(notificationStackScrollLayout.mAmbientState.mIsSwipingUp));
        DumpUtilsKt.println(indentingPrintWriter, "intrinsicPadding", Integer.valueOf(notificationStackScrollLayout.mIntrinsicPadding));
        DumpUtilsKt.println(indentingPrintWriter, "requestedClipBounds", notificationStackScrollLayout.mRequestedClipBounds);
        DumpUtilsKt.println(indentingPrintWriter, "isClipped", Boolean.valueOf(notificationStackScrollLayout.mIsClipped));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.android.systemui.ExpandHelper$2] */
    /* JADX WARN: Type inference failed for: r1v24, types: [com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda2] */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda2] */
    public NotificationStackScrollLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        NotificationStackScrollLayout view;
        super(context, attributeSet, 0, 0);
        final int i = 0;
        this.mShadeNeedsToClose = false;
        this.mCurrentStackHeight = Integer.MAX_VALUE;
        this.mActivePointerId = -1;
        this.mImeInset = 0;
        this.mLastUpdateSidePaddingDumpStringSupplier = new NotificationStackScrollLayout$$ExternalSyntheticLambda0();
        this.mOnScrollToTop = false;
        ScrollViewFields scrollViewFields = new ScrollViewFields();
        scrollViewFields.scrollState = new ShadeScrollState();
        final int i2 = 1;
        scrollViewFields.interactive = true;
        this.mScrollViewFields = scrollViewFields;
        this.mChildrenToAddAnimated = new HashSet();
        this.mAddedHeadsUpChildren = new ArrayList();
        this.mChildrenToRemoveAnimated = new ArrayList();
        this.mChildrenChangingPositions = new ArrayList();
        this.mFromMoreCardAdditions = new HashSet();
        this.mAnimationEvents = new ArrayList();
        this.mSwipedOutViews = new ArrayList();
        this.mSpeedBumpIndex = -1;
        this.mSpeedBumpIndexDirty = true;
        new ListenerSet();
        this.mHeadsUpHeightChangedListeners = new ListenerSet();
        this.mAnimExpandBecauseOfUserSlid = false;
        this.mIsExpanded = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mChildrenUpdater = anonymousClass1;
        this.mTempInt2 = new int[2];
        this.mTempFloat2 = new float[2];
        this.mAnimationFinishedRunnables = new HashSet();
        this.mClearTransientViewsWhenFinished = new HashSet();
        this.mHeadsUpChangeAnimations = new HashMap();
        this.mTmpHeadsUpChangeAnimations = new ArrayList();
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRunningAnimationUpdater = anonymousClass12;
        this.mTmpSortedChildren = new ArrayList();
        this.mTmpNonOverlapChildren = new ArrayList();
        this.mTmpStack = new ArrayDeque();
        this.mQsHeaderBound = new Rect();
        NotificationStackScrollLayout$$ExternalSyntheticLambda1 notificationStackScrollLayout$$ExternalSyntheticLambda1 = new NotificationStackScrollLayout$$ExternalSyntheticLambda1();
        notificationStackScrollLayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShadowUpdater = notificationStackScrollLayout$$ExternalSyntheticLambda1;
        this.mViewPositionComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ExpandableView expandableView = (ExpandableView) obj;
                ExpandableView expandableView2 = (ExpandableView) obj2;
                switch (i) {
                    case 0:
                        int i3 = NotificationStackScrollLayout.$r8$clinit;
                        return Float.compare(expandableView.getTranslationY() + expandableView.getActualHeight(), expandableView2.getTranslationY() + expandableView2.getActualHeight());
                    default:
                        int i4 = NotificationStackScrollLayout.$r8$clinit;
                        int iCompare = Integer.compare(expandableView.getViewState().notGoneIndex, expandableView2.getViewState().notGoneIndex);
                        if (iCompare != 0) {
                            return iCompare;
                        }
                        return Boolean.compare(expandableView.getTransientContainer() != null, expandableView2.getTransientContainer() != null) * (-1);
                }
            }
        };
        this.mNotGoneIndexComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ExpandableView expandableView = (ExpandableView) obj;
                ExpandableView expandableView2 = (ExpandableView) obj2;
                switch (i2) {
                    case 0:
                        int i3 = NotificationStackScrollLayout.$r8$clinit;
                        return Float.compare(expandableView.getTranslationY() + expandableView.getActualHeight(), expandableView2.getTranslationY() + expandableView2.getActualHeight());
                    default:
                        int i4 = NotificationStackScrollLayout.$r8$clinit;
                        int iCompare = Integer.compare(expandableView.getViewState().notGoneIndex, expandableView2.getViewState().notGoneIndex);
                        if (iCompare != 0) {
                            return iCompare;
                        }
                        return Boolean.compare(expandableView.getTransientContainer() != null, expandableView2.getTransientContainer() != null) * (-1);
                }
            }
        };
        ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.3
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                if (!NotificationStackScrollLayout.this.mAmbientState.isHiddenAtAll()) {
                    ViewOutlineProvider.BACKGROUND.getOutline(view2, outline);
                    return;
                }
                NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayout.this;
                float interpolation = notificationStackScrollLayout.mHideXInterpolator.getInterpolation((1.0f - notificationStackScrollLayout.mLinearHideAmount) * notificationStackScrollLayout.mBackgroundXFactor);
                NotificationStackScrollLayout notificationStackScrollLayout2 = NotificationStackScrollLayout.this;
                Rect rect = notificationStackScrollLayout2.mBackgroundAnimationRect;
                float f = notificationStackScrollLayout2.mCornerRadius;
                outline.setRoundRect(rect, MathUtils.lerp(f / 2.0f, f, interpolation));
                outline.setAlpha(1.0f - NotificationStackScrollLayout.this.mAmbientState.getHideAmount());
            }
        };
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.collectVisibleLocationsCallable = anonymousClass4;
        WindowInsetsAnimation.Callback callback = new WindowInsetsAnimation.Callback() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.5
            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsets rootWindowInsets = NotificationStackScrollLayout.this.getRootWindowInsets();
                if (rootWindowInsets != null) {
                    NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayout.this;
                    int i3 = NotificationStackScrollLayout.$r8$clinit;
                    notificationStackScrollLayout.updateImeInset$1(rootWindowInsets);
                }
                NotificationStackScrollLayout.this.mIsInsetAnimationRunning = false;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                NotificationStackScrollLayout.this.mIsInsetAnimationRunning = true;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayout.this;
                int i3 = NotificationStackScrollLayout.$r8$clinit;
                notificationStackScrollLayout.updateImeInset$1(windowInsets);
                return windowInsets;
            }
        };
        this.mInterpolatedHideAmount = 0.0f;
        this.mLinearHideAmount = 0.0f;
        this.mBackgroundXFactor = 1.0f;
        this.mMaxDisplayedNotifications = -1;
        this.mClipRect = new Rect();
        this.mHeadsUpGoingAwayAnimationsAllowed = true;
        NotificationStackScrollLayout$$ExternalSyntheticLambda4 notificationStackScrollLayout$$ExternalSyntheticLambda4 = new NotificationStackScrollLayout$$ExternalSyntheticLambda4(i);
        notificationStackScrollLayout$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReflingAndAnimateScroll = notificationStackScrollLayout$$ExternalSyntheticLambda4;
        this.mBackgroundAnimationRect = new Rect();
        this.mExpandedHeightListeners = new ArrayList();
        this.mTmpRect = new Rect();
        this.mHideXInterpolator = Interpolators.FAST_OUT_SLOW_IN;
        this.mRoundedClipPath = new Path();
        new Path();
        this.mBlurNode = new RenderNode("BlurNode");
        this.mBlurRadius = 0.0f;
        this.mBlurEffect = null;
        this.mLaunchedNotificationClipPath = new Path();
        this.mShouldUseRoundedRectClipping = false;
        this.mRoundedClipCornerRadii = new float[8];
        this.mAnimateStackYForContentHeightChange = false;
        this.mLaunchedNotificationRadii = new float[8];
        this.mDismissUsingRowTranslationX = true;
        this.mShouldSkipTopPaddingAnimationAfterFold = false;
        this.mSplitShadeStateController = null;
        NotificationScrollViewModel.HeightSuppressionState heightSuppressionState = NotificationScrollViewModel.HeightSuppressionState.None;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnChildHeightChangedListener = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnChildSensitivityChangedListener = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScrollAdapter = anonymousClass8;
        this.mSuppressChildrenMeasureAndLayout = false;
        this.mObservableLeft = new AnonymousClass9();
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHeadsUpCallback = anonymousClass10;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExpandHelperCallback = anonymousClass11;
        this.mTranslationY = 0.0f;
        this.mTranslationYForPanelAnim = 0.0f;
        this.mTranslationYForLightOSCapsule = 0.0f;
        Resources resources = getResources();
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = (NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class);
        this.mExt = notificationStackScrollLayoutExt;
        this.mNotificationRowShowAnimationEx = (NotificationRowShowAnimationEx) DependencyEx.sDependency.getDependency(NotificationRowShowAnimationEx.class);
        NotificationSectionsManager notificationSectionsManager = (NotificationSectionsManager) Dependency.sDependency.getDependencyInner(NotificationSectionsManager.class);
        this.mSectionsManager = notificationSectionsManager;
        notificationSectionsManager.initialize(this);
        this.mAmbientState = (AmbientState) Dependency.sDependency.getDependencyInner(AmbientState.class);
        resources.getDimensionPixelSize(R.dimen.notification_min_height);
        resources.getDimensionPixelSize(R.dimen.notification_max_height);
        this.mSplitShadeMinContentHeight = resources.getDimensionPixelSize(R.dimen.nssl_split_shade_min_content_height);
        Context context2 = getContext();
        final ExpandHelper expandHelper = new ExpandHelper();
        expandHelper.mExpansionStyle = 0;
        expandHelper.mEnabled = true;
        expandHelper.mScaleGestureListener = new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.android.systemui.ExpandHelper.2
            public AnonymousClass2() {
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                ExpandHelper expandHelper2 = ExpandHelper.this;
                if (!expandHelper2.mOnlyMovements) {
                    expandHelper2.startExpanding(expandHelper2.mResizedView, 4);
                }
                return ExpandHelper.this.mExpanding;
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        };
        expandHelper.mContext = context2;
        expandHelper.mCallback = anonymousClass11;
        ExpandHelper.ViewScaler viewScaler = new ExpandHelper.ViewScaler();
        viewScaler.this$0 = expandHelper;
        VarHandle.storeStoreFence();
        expandHelper.mScaler = viewScaler;
        expandHelper.mGravity = 48;
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.mAutoCancel = false;
        objectAnimator.setTarget(viewScaler);
        objectAnimator.setPropertyName("height");
        objectAnimator.setFloatValues(0.0f);
        expandHelper.mScaleAnimation = objectAnimator;
        OplusExpandHelperEx oplusExpandHelperEx = (OplusExpandHelperEx) DependencyEx.sDependency.getDependency(OplusExpandHelperEx.class);
        expandHelper.mExt = oplusExpandHelperEx;
        oplusExpandHelperEx.init(context2);
        this.mExpandHelper = expandHelper;
        expandHelper.setEventSource(this);
        expandHelper.setScrollAdapter(anonymousClass8);
        HeadsUpAnimator headsUpAnimator = new HeadsUpAnimator(context, null);
        this.mHeadsUpAnimator = headsUpAnimator;
        StackScrollAlgorithm stackScrollAlgorithm = new StackScrollAlgorithm();
        StackScrollAlgorithm.StackScrollAlgorithmState stackScrollAlgorithmState = new StackScrollAlgorithm.StackScrollAlgorithmState();
        stackScrollAlgorithmState.visibleChildren = new ArrayList();
        VarHandle.storeStoreFence();
        stackScrollAlgorithm.mTempAlgorithmState = stackScrollAlgorithmState;
        stackScrollAlgorithm.mHostView = this;
        stackScrollAlgorithm.mExt = (OplusStackScrollAlgorithmEx) DependencyEx.sDependency.getDependency(OplusStackScrollAlgorithmEx.class);
        stackScrollAlgorithm.mNotificationRowShowAnimationEx = (NotificationRowShowAnimationEx) DependencyEx.sDependency.getDependency(NotificationRowShowAnimationEx.class);
        stackScrollAlgorithm.mStackedNotificationEx = (StackedNotificationEx) DependencyEx.sDependency.getDependency(StackedNotificationEx.class);
        stackScrollAlgorithm.mLevelPositionAlgorithm = (LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class);
        stackScrollAlgorithm.mHeadsUpAnimator = headsUpAnimator;
        stackScrollAlgorithm.initView(context);
        VarHandle.storeStoreFence();
        this.mStackScrollAlgorithm = stackScrollAlgorithm;
        StackStateAnimator stackStateAnimator = new StackStateAnimator();
        stackStateAnimator.mTmpState = new ExpandableViewState();
        stackStateAnimator.mNewEvents = new ArrayList();
        stackStateAnimator.mNewAddChildren = new ArrayList();
        stackStateAnimator.mHeadsUpAppearChildren = new HashSet();
        stackStateAnimator.mHeadsUpDisappearChildren = new HashSet();
        HashSet hashSet = new HashSet();
        stackStateAnimator.mAnimatorSet = hashSet;
        stackStateAnimator.mAnimationListenerPool = new Stack();
        stackStateAnimator.mAnimationEndPool = new Stack();
        stackStateAnimator.mCouiAnimationEndPool = new Stack();
        stackStateAnimator.mAnimationFilter = new AnimationFilter();
        stackStateAnimator.mTransientViewsToRemove = new ArrayList();
        stackStateAnimator.mHostLayout = this;
        stackStateAnimator.mHeadsUpAnimator = headsUpAnimator;
        stackStateAnimator.initView(context);
        StackStateAnimator.AnonymousClass1 anonymousClass13 = new StackStateAnimator.AnonymousClass1();
        anonymousClass13.this$0 = stackStateAnimator;
        Objects.requireNonNull(hashSet);
        StackStateAnimator$1$$ExternalSyntheticLambda0 stackStateAnimator$1$$ExternalSyntheticLambda0 = new StackStateAnimator$1$$ExternalSyntheticLambda0(i);
        stackStateAnimator$1$$ExternalSyntheticLambda0.f$0 = hashSet;
        VarHandle.storeStoreFence();
        anonymousClass13.mDynamicAnimationConsumer = stackStateAnimator$1$$ExternalSyntheticLambda0;
        Objects.requireNonNull(hashSet);
        StackStateAnimator$1$$ExternalSyntheticLambda0 stackStateAnimator$1$$ExternalSyntheticLambda02 = new StackStateAnimator$1$$ExternalSyntheticLambda0(i2);
        stackStateAnimator$1$$ExternalSyntheticLambda02.f$0 = hashSet;
        VarHandle.storeStoreFence();
        anonymousClass13.mCouiDynamicAnimationConsumer = stackStateAnimator$1$$ExternalSyntheticLambda02;
        VarHandle.storeStoreFence();
        stackStateAnimator.mAnimationProperties = anonymousClass13;
        stackStateAnimator.mExt = (OplusStackStateAnimatorEx) DependencyEx.sDependency.getDependency(OplusStackStateAnimatorEx.class);
        VarHandle.storeStoreFence();
        this.mStateAnimator = stackStateAnimator;
        ((NotificationGroupSplitEx) DependencyEx.sDependency.getDependency(NotificationGroupSplitEx.class)).bind(stackStateAnimator, this);
        setOutlineProvider(viewOutlineProvider);
        setWillNotDraw(true);
        this.mGroupMembershipManager = (GroupMembershipManager) Dependency.sDependency.getDependencyInner(GroupMembershipManager.class);
        this.mGroupExpansionManager = (GroupExpansionManager) Dependency.sDependency.getDependencyInner(GroupExpansionManager.class);
        setImportantForAccessibility(1);
        setWindowInsetsAnimationCallback(callback);
        notificationStackScrollLayoutExt.bind(this);
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = (NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion() || (view = notificationStackScrollLayoutExtImpl.getView()) == null) {
            return;
        }
        view.setExpandingEnabled(false);
    }

    public static boolean canClipChildRow(ExpandableNotificationRow expandableNotificationRow) {
        ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
        if (!notificationParent.isGroupExpanded() || notificationParent.isGroupExpansionChanging()) {
            return false;
        }
        return !notificationParent.isChildInGroup() || canClipChildRow(notificationParent);
    }

    private float getAppearEndPosition() {
        int positionInLinearLayout$1;
        int stackTopMargin = this.mAmbientState.getStackTopMargin();
        if (this.mEmptyShadeView.getVisibility() != 8) {
            stackTopMargin = this.mExt.getAppearPositionWhenHasNoVisibleNotification(this.mEmptyShadeView, onKeyguard(), this.mStackScrollAlgorithm.getVisibleChildrenCount(), this.mShouldUseSplitNotificationShade);
        } else if (isHeadsUpTransition() || (this.mInHeadsUpPinnedMode && !this.mAmbientState.mDozing)) {
            stackTopMargin += getTopHeadsUpPinnedHeight();
            if (this.mAmbientState.getTrackedHeadsUpRow() != null) {
                positionInLinearLayout$1 = getPositionInLinearLayout$1(this.mAmbientState.getTrackedHeadsUpRow());
            } else if (!onKeyguard()) {
                positionInLinearLayout$1 = this.mExt.getMinimumPaddingsScrimTop();
            }
            stackTopMargin += positionInLinearLayout$1;
        } else if (this.mShelf.getVisibility() != 8) {
            positionInLinearLayout$1 = this.mShelf.getIntrinsicHeight();
            stackTopMargin += positionInLinearLayout$1;
        }
        return stackTopMargin + (onKeyguard() ? getTopPadding() : getIntrinsicPadding());
    }

    private float getAppearStartPosition() {
        int minExpansionHeight;
        if (isHeadsUpTransition()) {
            NotificationSection firstVisibleSection = this.mSectionsManager.getFirstVisibleSection();
            minExpansionHeight = this.mHeadsUpInset + (firstVisibleSection != null ? firstVisibleSection.getFirstVisibleChild().getPinnedHeadsUpHeight() : 0);
        } else {
            minExpansionHeight = getMinExpansionHeight();
        }
        return minExpansionHeight;
    }

    private List<ExpandableView> getChildrenWithBackground() {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() != 8 && !(expandableView instanceof StackScrollerDecorView) && expandableView != this.mShelf) {
                arrayList.add(expandableView);
            }
        }
        return arrayList;
    }

    private int getContentHeight() {
        return this.mContentHeight;
    }

    private int getEmptyBottomMarginInternal() {
        return Math.max(this.mMaxLayoutHeight - (this.mShouldUseSplitNotificationShade ? Math.max(this.mSplitShadeMinContentHeight, getContentHeight()) : getContentHeight()), 0);
    }

    private float getExpandTranslationStart() {
        return (getMinExpansionHeight() + (-getTopPadding())) - this.mShelf.getIntrinsicHeight();
    }

    private ExpandableView getFirstChildNotGoneInternal() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8 && childAt != this.mShelf) {
                return (ExpandableView) childAt;
            }
        }
        return null;
    }

    private ExpandableView getFirstChildWithBackground() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() != 8 && !(expandableView instanceof StackScrollerDecorView) && expandableView != this.mShelf) {
                return expandableView;
            }
        }
        return null;
    }

    private int getHeadsUpHeaderTranslation() {
        return 0;
    }

    private ExpandableView getLastChildWithBackground() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            ExpandableView expandableView = (ExpandableView) getChildAt(childCount);
            if (expandableView.getVisibility() != 8 && !(expandableView instanceof StackScrollerDecorView) && expandableView != this.mShelf) {
                return expandableView;
            }
        }
        return null;
    }

    private int getLayoutHeight() {
        return Math.min(this.mMaxLayoutHeight, this.mCurrentStackHeight);
    }

    private int getLayoutMinHeightInternal() {
        if (isHeadsUpTransition()) {
            this.mAmbientState.getTrackedHeadsUpRow().getClass();
            return getTopHeadsUpPinnedHeight();
        }
        if (this.mShelf.getVisibility() == 8) {
            return 0;
        }
        return this.mShelf.getIntrinsicHeight();
    }

    private int getMaxTopPadding() {
        return this.mMaxTopPadding;
    }

    private int getScrimTopPaddingOrZero() {
        if (this.mAmbientState.isOnKeyguard()) {
            return 0;
        }
        return this.mExt.getMinimumPaddingsScrimTop();
    }

    private int getScrollAmountToScrollBoundary() {
        return this.mShouldUseSplitNotificationShade ? this.mSidePaddings : getTopPadding() - this.mQsScrollBoundaryPosition;
    }

    private int getTopHeadsUpIntrinsicHeight() {
        if (this.mTopHeadsUpRow == null) {
            return 0;
        }
        return getTopHeadsUpRow().getIntrinsicHeight();
    }

    private int getTopHeadsUpPinnedHeight() {
        if (this.mTopHeadsUpRow == null) {
            return 0;
        }
        ExpandableNotificationRow topHeadsUpRow = getTopHeadsUpRow();
        NotificationPanelViewControllerEx ext = this.mNotificationPanelController.getExt();
        ext.getClass();
        return ext instanceof NotificationPanelViewControllerExImp ? topHeadsUpRow.getIntrinsicHeight() : topHeadsUpRow.getPinnedHeadsUpHeight();
    }

    private ExpandableNotificationRow getTopHeadsUpRow() {
        ExpandableNotificationRow expandableNotificationRow = this.mTopHeadsUpRow;
        return (((GroupMembershipManagerImpl) this.mGroupMembershipManager).isChildInGroup(expandableNotificationRow.getEntryAdapter()) && expandableNotificationRow.isChildInGroup()) ? expandableNotificationRow.getNotificationParent() : expandableNotificationRow;
    }

    public static boolean includeChildInClearAll(ExpandableNotificationRow expandableNotificationRow, int i) {
        if (!expandableNotificationRow.areGutsExposed() && expandableNotificationRow.hasFinishedInitialization() && expandableNotificationRow.mEntryAdapter.isClearable() && (!expandableNotificationRow.shouldShowPublic() || !expandableNotificationRow.mSensitiveHiddenInGeneral)) {
            int sectionBucket = expandableNotificationRow.getEntryAdapter().getSectionBucket();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown selection: "));
                        return false;
                    }
                    if (sectionBucket == 6 || sectionBucket == 13 || sectionBucket == 12 || sectionBucket == 11 || sectionBucket == 10) {
                    }
                } else if (sectionBucket < 6) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean isPinnedHeadsUp(View view) {
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            if (expandableNotificationRow.mIsHeadsUp && expandableNotificationRow.mPinnedStatus.isPinned()) {
                return true;
            }
        }
        return false;
    }

    private void setContentHeight(int i) {
        this.mContentHeight = i;
    }

    private void setIntrinsicContentHeight(float f) {
        this.mIntrinsicContentHeight = f;
    }

    private void setLaunchingNotification(boolean z) {
        if (z == this.mLaunchingNotification) {
            return;
        }
        this.mLaunchingNotification = z;
        LaunchAnimationParameters launchAnimationParameters = this.mLaunchAnimationParams;
        boolean z2 = launchAnimationParameters != null && (launchAnimationParameters.getStartRoundedTopClipping() > 0 || this.mLaunchAnimationParams.getParentStartRoundedTopClipping() > 0);
        this.mLaunchingNotificationNeedsToBeClipped = z2;
        if (!z2 || !this.mLaunchingNotification) {
            this.mLaunchedNotificationClipPath.reset();
        }
        invalidate();
    }

    private void setMaxLayoutHeight(int i) {
        this.mMaxLayoutHeight = i;
        updateAlgorithmHeightAndPadding();
    }

    private void setRequestedClipBounds(Rect rect) {
        this.mRequestedClipBounds = rect;
        updateClipping$1();
    }

    private void setRoundingClippingYTranslation(int i) {
        if (this.mRoundedRectClippingYTranslation == i) {
            return;
        }
        this.mRoundedRectClippingYTranslation = i;
        updateRoundedClipPath();
    }

    private void setStackTranslation(float f) {
        if (f != getStackTranslation()) {
            this.mAmbientState.setStackTranslation(f);
            requestChildrenUpdate$1();
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public final void addHeadsUpHeightChangedListener(Runnable runnable) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public final void addStackHeightChangedListener(Runnable runnable) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final void addTransientView(View view, int i) {
        NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
        if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
            notificationStackScrollLogger.addTransientRow(((ExpandableNotificationRow) view).getLoggingKey(), i);
        }
        super.addTransientView(view, i);
    }

    public final void animateScroll() {
        if (!this.mScroller.computeScrollOffset()) {
            this.mOnScrollToTop = false;
            Runnable runnable = this.mFinishScrollingCallback;
            if (runnable != null) {
                runnable.run();
            }
            if (((NotificationStackScrollLayoutExtImpl) this.mExt).isOverBorder(getOwnScrollY())) {
                LogUtil.i(LogUtil.TAG_NOTIFICATION, "StackScroller", "animateScroll end startRebound");
                ((NotificationStackScrollLayoutExtImpl) this.mExt).startRebound();
            }
            this.mExt.setFlingState(false);
            this.mExt.setScrollToDefaultOrTopPositionState(false);
            return;
        }
        int ownScrollY = getOwnScrollY();
        int currY = this.mScroller.getCurrY();
        if (((NotificationStackScrollLayoutExtImpl) this.mExt).useLayeredAnimation(this.mShouldUseSplitNotificationShade)) {
            currY = this.mExt.doLayeredOverScroll(this, currY, this.mScroller);
        }
        if (ownScrollY != currY) {
            int scrollRange = getScrollRange();
            if ((currY < 0 && ownScrollY >= 0) || (currY > scrollRange && ownScrollY <= scrollRange)) {
                float currVelocity = this.mScroller.getCurrVelocity();
                if (currVelocity >= this.mMinimumVelocity) {
                    this.mMaxOverScroll = (Math.abs(currVelocity) / 1000.0f) * this.mOverflingDistance;
                }
            }
            customOverScrollBy(currY - ownScrollY, ownScrollY, scrollRange, ((NotificationStackScrollLayoutExtImpl) this.mExt).isScrollToDefaultOrTopPosition ? 0 : (int) this.mMaxOverScroll);
        }
        postOnAnimation(this.mReflingAndAnimateScroll);
    }

    public final void applyCurrentState$2() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((ExpandableView) getChildAt(i)).applyViewState();
        }
        OnNotificationLocationsChangedListener onNotificationLocationsChangedListener = this.mLocationsChangedListener;
        if (onNotificationLocationsChangedListener != null) {
            ((NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1) onNotificationLocationsChangedListener).$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.collectVisibleLocationsCallable);
        }
        ((NotificationStackScrollLayoutExtImpl) this.mExt).shouldExposeCustomRow(this.mStatusBarState != 0);
        runAnimationFinishedRunnables$1();
        setAnimationRunning(false);
        updateViewShadows();
    }

    public final void applyLaunchAnimationParams(LaunchAnimationParameters launchAnimationParameters) {
        this.mLaunchAnimationParams = launchAnimationParameters;
        setLaunchingNotification(launchAnimationParameters != null);
        if (this.mLaunchingNotificationNeedsToBeClipped && this.mLaunchingNotification && this.mExpandingNotificationRow != null) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            int iMin = Math.min(this.mLaunchAnimationParams.getLeft() - iArr[0], this.mRoundedRectClippingLeft);
            int iMax = Math.max(this.mLaunchAnimationParams.getRight() - iArr[0], this.mRoundedRectClippingRight);
            int iMax2 = Math.max(this.mLaunchAnimationParams.getBottom() - iArr[1], this.mRoundedRectClippingBottom);
            int iMin2 = (int) Math.min(MathUtils.lerp(this.mRoundedRectClippingTop, this.mLaunchAnimationParams.getTop() - iArr[1], ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN).getInterpolation(this.mLaunchAnimationParams.getProgress(100L))), this.mRoundedRectClippingTop);
            float topCornerRadius = this.mLaunchAnimationParams.getTopCornerRadius();
            float bottomCornerRadius = this.mLaunchAnimationParams.getBottomCornerRadius();
            float[] fArr = this.mLaunchedNotificationRadii;
            fArr[0] = topCornerRadius;
            fArr[1] = topCornerRadius;
            fArr[2] = topCornerRadius;
            fArr[3] = topCornerRadius;
            fArr[4] = bottomCornerRadius;
            fArr[5] = bottomCornerRadius;
            fArr[6] = bottomCornerRadius;
            fArr[7] = bottomCornerRadius;
            this.mLaunchedNotificationClipPath.reset();
            this.mLaunchedNotificationClipPath.addRoundRect(iMin, iMin2, iMax, iMax2, this.mLaunchedNotificationRadii, Path.Direction.CW);
            ExpandableNotificationRow notificationParent = this.mExpandingNotificationRow;
            if (notificationParent.getNotificationParent() != null) {
                notificationParent = notificationParent.getNotificationParent();
            }
            this.mLaunchedNotificationClipPath.offset((-notificationParent.getLeft()) - notificationParent.getTranslationX(), (-notificationParent.getTop()) - notificationParent.getTranslationY());
            notificationParent.setExpandingClipPath(this.mLaunchedNotificationClipPath);
            if (this.mShouldUseRoundedRectClipping) {
                invalidate();
            }
        }
        requestChildrenUpdate$1();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public final View asView() {
        return this;
    }

    @VisibleForTesting
    public void avoidNotificationOverlaps() {
        float f;
        createSortedNotificationLists(this.mTmpSortedChildren, this.mTmpNonOverlapChildren);
        this.mTmpNonOverlapChildren.forEach(new NotificationStackScrollLayout$$ExternalSyntheticLambda13());
        float fMax = -1.0737418E9f;
        float f2 = -1.0737418E9f;
        float fMax2 = -1.0737418E9f;
        ExpandableView expandableView = null;
        for (int i = 0; i < this.mTmpSortedChildren.size(); i++) {
            ExpandableView expandableView2 = (ExpandableView) this.mTmpSortedChildren.get(i);
            float[] fArr = this.mTempFloat2;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            if (!expandableView2.hasIdentityMatrix()) {
                expandableView2.getMatrix().mapPoints(this.mTempFloat2);
            }
            float[] fArr2 = this.mTempFloat2;
            fArr2[1] = fArr2[1] + expandableView2.getTop();
            Object parent = expandableView2.getParent();
            while ((parent instanceof View) && parent != this) {
                View view = (View) parent;
                float[] fArr3 = this.mTempFloat2;
                fArr3[1] = fArr3[1] - view.getScrollY();
                if (!view.hasIdentityMatrix()) {
                    view.getMatrix().mapPoints(this.mTempFloat2);
                }
                float[] fArr4 = this.mTempFloat2;
                fArr4[1] = fArr4[1] + view.getTop();
                parent = view.getParent();
                if (parent == this) {
                    f = this.mTempFloat2[1];
                    break;
                }
            }
            f = this.mTempFloat2[1];
            boolean z = expandableView2.getTransientContainer() != null;
            if (!(((expandableView2 instanceof ExpandableNotificationRow) && (expandableView2.getTransientContainer() instanceof NotificationChildrenContainer)) ? true : expandableView2.isChildInGroup())) {
                fMax = Math.max(fMax, f2);
            }
            expandableView2.setTopOverlap(Math.round(Math.max(fMax - f, 0.0f)));
            if (expandableView != null) {
                expandableView.setBottomOverlap(Math.round(Math.max(fMax2 - f, 0.0f)));
            }
            if (expandableView2 instanceof ActivatableNotificationView) {
                ActivatableNotificationView activatableNotificationView = (ActivatableNotificationView) expandableView2;
                if (z) {
                    fMax2 = Math.max(fMax, f + expandableView2.getActualHeight() + this.mMinimumSpacingBetweenChildren);
                    expandableView = expandableView2;
                } else {
                    float fMax3 = Math.max(fMax, activatableNotificationView.getBackgroundBottom() + f + this.mMinimumSpacingBetweenChildren);
                    if (expandableView2.isSummaryWithChildren() && expandableView2.isGroupExpanded()) {
                        fMax = Math.max(fMax, ((ExpandableNotificationRow) expandableView2).getChildRenderingStartPosition() + f);
                        f2 = fMax3;
                    } else {
                        fMax = fMax3;
                    }
                    expandableView = null;
                }
            }
            if (!z) {
                expandableView2.setBottomOverlap(0);
            }
        }
        if (expandableView != null) {
            expandableView.setBottomOverlap(0);
        }
        this.mTmpSortedChildren.clear();
        this.mTmpNonOverlapChildren.clear();
    }

    public final float calculateAppearFraction() {
        if (!isHeadsUpTransition()) {
            return this.mAmbientState.getExpansionFraction();
        }
        ((NotificationStackScrollLayoutExtImpl) this.mExt).getClass();
        return 0.0f;
    }

    public final float calculateAppearFractionBypassInternal() {
        return MathUtils.smoothStep(0.0f, getIntrinsicPadding(), getPulseHeight());
    }

    @VisibleForTesting
    public float calculateInterpolatedStackHeight(float f, float f2) {
        return MathUtils.lerp(0.3f * f, f, f2);
    }

    public final float calculateStackAppearFraction(float f) {
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = this.mExt;
        boolean zIsHeadsUpTransition = isHeadsUpTransition();
        ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt).getClass();
        if (!zIsHeadsUpTransition) {
            float height = getHeight() - getEmptyBottomMargin();
            NotificationPanelViewController notificationPanelViewController = this.mNotificationPanelController;
            if (notificationPanelViewController != null) {
                height = notificationPanelViewController.getExt().ensurePanelMaxHeight((int) height, this.mShouldUseSplitNotificationShade);
            }
            float f2 = height + this.mTopPaddingOverflow;
            float headsUpHeaderTranslation = f + getHeadsUpHeaderTranslation();
            float appearStartPosition = getAppearStartPosition();
            float fSaturate = MathUtils.saturate((headsUpHeaderTranslation - appearStartPosition) / (f2 - appearStartPosition));
            if (!Float.isNaN(fSaturate)) {
                return fSaturate;
            }
        }
        return 0.0f;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        this.mSwipeHelper.cancelLongPress();
    }

    public final void changeViewPosition(ExpandableView expandableView, int i) {
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt;
        Assert.isMainThread();
        if (this.mChangePositionInProgress) {
            Path$$ExternalSyntheticBUOutline0.m$1("Reentrant call to changeViewPosition");
            return;
        }
        int iIndexOfChild = indexOfChild(expandableView);
        boolean z = false;
        if (iIndexOfChild == -1 || ((notificationStackScrollLayoutExt = this.mExt) != null && notificationStackScrollLayoutExt.isEmptyShadeViewOnKeyguard(this.mStatusBarState, expandableView))) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iIndexOfChild, "changeViewPosition index = ", " mStatusBarState = ");
            sbM.append(this.mStatusBarState);
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "StackScroller", sbM.toString());
            if ((expandableView instanceof ExpandableNotificationRow) && expandableView.getTransientContainer() != null) {
                z = true;
            }
            StringBuilder sb = new StringBuilder("Attempting to re-position ");
            sb.append(z ? "transient " : "");
            sb.append("view {");
            sb.append(expandableView);
            sb.append("}");
            Log.e("StackScroller", sb.toString());
            return;
        }
        if (expandableView == null || expandableView.getParent() != this || iIndexOfChild == i) {
            return;
        }
        this.mChangePositionInProgress = true;
        expandableView.setChangingPosition(true);
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt2 = this.mExt;
        if (notificationStackScrollLayoutExt2 != null) {
            notificationStackScrollLayoutExt2.setPositionChangingView(expandableView);
        }
        try {
            removeView(expandableView);
            addView(expandableView, i);
            expandableView.setChangingPosition(false);
            this.mChangePositionInProgress = false;
            if (this.mIsExpanded && this.mAnimationsEnabled && expandableView.getVisibility() != 8) {
                this.mChildrenChangingPositions.add(expandableView);
                this.mNeedsAnimation = true;
            }
        } finally {
            NotificationStackScrollLayoutExt notificationStackScrollLayoutExt3 = this.mExt;
            if (notificationStackScrollLayoutExt3 != null) {
                notificationStackScrollLayoutExt3.clearPositionChangingView(expandableView);
            }
        }
    }

    public final void clampScrollPosition() {
        int scrollRange = getScrollRange();
        if (scrollRange >= getOwnScrollY() || this.mAmbientState.mClearAllInProgress) {
            return;
        }
        setOwnScrollY(scrollRange, scrollRange < getScrollAmountToScrollBoundary() && this.mAnimateStackYForContentHeightChange);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void clearChildFocus(View view) {
        super.clearChildFocus(view);
        if (this.mForcedScroll == view) {
            this.mForcedScroll = null;
        }
    }

    public final void clearHeadsUpDisappearRunning() {
        if (NotificationExtFlag.OPLUS_HEADSUP) {
            LogUtil.i(LogUtil.TAG_NOTIFICATION, "StackScroller", "skip clearHeadsUpDisappearRunning");
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                expandableNotificationRow.setHeadsUpAnimatingAway(false);
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    Iterator<ExpandableNotificationRow> it = expandableNotificationRow.getAttachedChildren().iterator();
                    while (it.hasNext()) {
                        it.next().setHeadsUpAnimatingAway(false);
                    }
                }
            }
        }
    }

    public final void clearNotifications(int i, boolean z, boolean z2) {
        NotificationStackScrollLayoutController.NotificationPanelEvent notificationPanelEvent;
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList(childCount);
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((childAt instanceof SectionHeaderView) && z2) {
                arrayList.add(childAt);
            }
            if (childAt instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                if (isVisible(expandableNotificationRow) && includeChildInClearAll(expandableNotificationRow, i)) {
                    arrayList.add(expandableNotificationRow);
                }
                List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
                if (isVisible(expandableNotificationRow) && attachedChildren != null && expandableNotificationRow.mChildrenExpanded) {
                    for (ExpandableNotificationRow expandableNotificationRow2 : expandableNotificationRow.getAttachedChildren()) {
                        if (isVisible(expandableNotificationRow2) && includeChildInClearAll(expandableNotificationRow, i)) {
                            arrayList.add(expandableNotificationRow2);
                        }
                    }
                }
            }
        }
        int childCount2 = getChildCount();
        ArrayList arrayList2 = new ArrayList(childCount2);
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = getChildAt(i3);
            if (childAt2 instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow3 = (ExpandableNotificationRow) childAt2;
                if (includeChildInClearAll(expandableNotificationRow3, i)) {
                    arrayList2.add(expandableNotificationRow3);
                }
                List<ExpandableNotificationRow> attachedChildren2 = expandableNotificationRow3.getAttachedChildren();
                if ((isVisible(expandableNotificationRow3) || (this.mShelf.getVisibility() != 8 && expandableNotificationRow3.mInShelf)) && attachedChildren2 != null) {
                    for (ExpandableNotificationRow expandableNotificationRow4 : attachedChildren2) {
                        if (includeChildInClearAll(expandableNotificationRow3, i)) {
                            arrayList2.add(expandableNotificationRow4);
                        }
                    }
                }
            }
        }
        ClearAllListener clearAllListener = this.mClearAllListener;
        if (clearAllListener != null) {
            UiEventLogger uiEventLogger = ((NotificationStackScrollLayoutController) ((NotificationStackScrollLayoutController$$ExternalSyntheticLambda6) clearAllListener).f$0).mUiEventLogger;
            if (i == 0) {
                notificationPanelEvent = NotificationStackScrollLayoutController.NotificationPanelEvent.DISMISS_ALL_NOTIFICATIONS_PANEL;
            } else if (i == 2) {
                notificationPanelEvent = NotificationStackScrollLayoutController.NotificationPanelEvent.DISMISS_SILENT_NOTIFICATIONS_PANEL;
            } else {
                if (NotificationStackScrollLayoutController.DEBUG) {
                    NotificationStackScrollLayoutController.NotificationPanelEvent notificationPanelEvent2 = NotificationStackScrollLayoutController.NotificationPanelEvent.INVALID;
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unexpected selection"));
                    return;
                }
                notificationPanelEvent = NotificationStackScrollLayoutController.NotificationPanelEvent.INVALID;
            }
            uiEventLogger.log(notificationPanelEvent);
        }
        NotificationStackScrollLayout$$ExternalSyntheticLambda5 notificationStackScrollLayout$$ExternalSyntheticLambda5 = new NotificationStackScrollLayout$$ExternalSyntheticLambda5();
        notificationStackScrollLayout$$ExternalSyntheticLambda5.f$0 = this;
        notificationStackScrollLayout$$ExternalSyntheticLambda5.f$1 = arrayList2;
        notificationStackScrollLayout$$ExternalSyntheticLambda5.f$2 = i;
        VarHandle.storeStoreFence();
        setClearAllInProgress(true);
        this.mShadeNeedsToClose = z;
        ((NotificationStackScrollLayoutExtImpl) this.mExt).playClearAllSound();
        InteractionJankMonitor.getInstance().begin(this, 62);
        if (z) {
            ShadeController shadeController = this.mShadeController;
            NotificationStackScrollLayout$$ExternalSyntheticLambda6 notificationStackScrollLayout$$ExternalSyntheticLambda6 = new NotificationStackScrollLayout$$ExternalSyntheticLambda6();
            notificationStackScrollLayout$$ExternalSyntheticLambda6.f$0 = this;
            notificationStackScrollLayout$$ExternalSyntheticLambda6.f$1 = notificationStackScrollLayout$$ExternalSyntheticLambda5;
            VarHandle.storeStoreFence();
            shadeController.addPostCollapseAction(notificationStackScrollLayout$$ExternalSyntheticLambda6);
        }
        NotificationStackScrollLayout$$ExternalSyntheticLambda7 notificationStackScrollLayout$$ExternalSyntheticLambda7 = new NotificationStackScrollLayout$$ExternalSyntheticLambda7();
        notificationStackScrollLayout$$ExternalSyntheticLambda7.f$0 = this;
        notificationStackScrollLayout$$ExternalSyntheticLambda7.f$1 = z;
        notificationStackScrollLayout$$ExternalSyntheticLambda7.f$2 = notificationStackScrollLayout$$ExternalSyntheticLambda5;
        VarHandle.storeStoreFence();
        if (arrayList.isEmpty()) {
            notificationStackScrollLayout$$ExternalSyntheticLambda7.accept(Boolean.TRUE);
            return;
        }
        this.mExt.setClearAll(true);
        int size = arrayList.size() - 1;
        int iMax = 60;
        int i4 = size;
        int i5 = 0;
        while (i4 >= 0) {
            View view = (View) arrayList.get(i4);
            NotificationStackScrollLayout$$ExternalSyntheticLambda7 notificationStackScrollLayout$$ExternalSyntheticLambda72 = i4 == size ? notificationStackScrollLayout$$ExternalSyntheticLambda7 : null;
            if (view instanceof SectionHeaderView) {
                ((StackScrollerDecorView) view).setContentVisible(false, notificationStackScrollLayout$$ExternalSyntheticLambda72, true);
            } else {
                this.mSwipeHelper.dismissChild(view, 0.0f, notificationStackScrollLayout$$ExternalSyntheticLambda72, i5, true, 200L, true);
            }
            iMax = Math.max(30, iMax - 5);
            i5 += iMax;
            i4--;
        }
    }

    public final void clearTemporaryViews() {
        clearTemporaryViewsInGroup(this, "clearTemporaryViews");
        for (int i = 0; i < getChildCount(); i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView instanceof ExpandableNotificationRow) {
                clearTemporaryViewsInGroup(((ExpandableNotificationRow) expandableView).getChildrenContainer(), "clearTemporaryViewsInGroup(row.getChildrenContainer())");
            }
        }
    }

    public final void clearTemporaryViewsInGroup(ViewGroup viewGroup, String str) {
        while (viewGroup != null && viewGroup.getTransientViewCount() != 0) {
            View transientView = viewGroup.getTransientView(0);
            viewGroup.removeTransientView(transientView);
            if (transientView instanceof ExpandableView) {
                ((ExpandableView) transientView).setTransientContainer(null);
                if (transientView instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) transientView;
                    NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
                    if (notificationStackScrollLogger != null) {
                        notificationStackScrollLogger.transientNotificationRowTraversalCleaned(expandableNotificationRow.getLoggingKey(), str);
                    }
                }
            }
        }
    }

    @VisibleForTesting
    public void createSortedNotificationLists(List<ExpandableView> list, List<ExpandableView> list2) {
        for (int i = 0; i < getChildCount(); i++) {
            this.mTmpStack.add((ExpandableView) getChildAt(i));
        }
        for (int i2 = 0; i2 < getTransientViewCount(); i2++) {
            this.mTmpStack.add((ExpandableView) getTransientView(i2));
        }
        while (!this.mTmpStack.isEmpty()) {
            ExpandableView expandableView = (ExpandableView) this.mTmpStack.pop();
            if (!(expandableView instanceof NotificationShelf)) {
                boolean zIsBackgroundOpaque = expandableView.isBackgroundOpaque();
                boolean zCanClipChildRow = !zIsBackgroundOpaque;
                if (expandableView instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                    if (!zIsBackgroundOpaque && expandableNotificationRow.isChildInGroup()) {
                        zCanClipChildRow = canClipChildRow(expandableNotificationRow);
                    }
                    List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
                    if (expandableNotificationRow.mIsSummaryWithChildren && attachedChildren != null) {
                        this.mTmpStack.addAll(attachedChildren);
                        NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
                        for (int i3 = 0; i3 < childrenContainer.getTransientViewCount(); i3++) {
                            this.mTmpStack.add((ExpandableView) childrenContainer.getTransientView(i3));
                        }
                    }
                }
                if (zCanClipChildRow && expandableView.getVisibility() == 0 && expandableView.getAlpha() != 0.0f) {
                    list.add(expandableView);
                } else {
                    list2.add(expandableView);
                }
            }
        }
        Collections.sort(list, this.mNotGoneIndexComparator);
    }

    public final void customOverScrollBy(int i, int i2, int i3, int i4) {
        boolean z;
        float f;
        boolean z2;
        int i5 = i2 + i;
        int i6 = -i4;
        int i7 = i4 + i3;
        if (i5 > i7) {
            z = true;
            i5 = i7;
        } else if (i5 < i6) {
            i5 = i6;
            z = true;
        } else {
            z = false;
        }
        if (this.mScroller.isFinished()) {
            setOwnScrollY(i5);
            return;
        }
        setOwnScrollY(i5);
        if (!z) {
            float currentOverScrollAmount = getCurrentOverScrollAmount(true);
            if (getOwnScrollY() < 0) {
                notifyOverscrollTopListener(-getOwnScrollY(), isRubberbanded(true));
                return;
            } else {
                notifyOverscrollTopListener(currentOverScrollAmount, isRubberbanded(true));
                return;
            }
        }
        int scrollRange = getScrollRange();
        boolean z3 = getOwnScrollY() <= 0;
        boolean z4 = getOwnScrollY() >= scrollRange;
        if (z3 || z4) {
            if (z3) {
                f = -getOwnScrollY();
                setOwnScrollY(0);
                this.mDontReportNextOverScroll = true;
                z2 = true;
            } else {
                float ownScrollY = getOwnScrollY() - scrollRange;
                setOwnScrollY(scrollRange);
                f = ownScrollY;
                z2 = false;
            }
            setOverScrollAmount(f, z2, false, true);
            setOverScrollAmount(0.0f, z2, true, true);
            this.mScroller.forceFinished(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.mBlurEffect == null) {
            this.mExt.drawBoundaryIfDebug(LogWindowBase.TestPaintBoundary.NsslDispatchDraw, canvas, this.mRoundedClipPath);
            OplusDispatchDrawHook oplusDispatchDrawHook = this.mOplusDispatchDrawHook;
            if (oplusDispatchDrawHook == null || !((NotificationStackScrollLayoutControllerExtImpl.TopFadeDrawer) oplusDispatchDrawHook).onDispatchDraw(canvas)) {
                super.dispatchDraw(canvas);
                return;
            }
            return;
        }
        this.mBlurNode.setPosition(0, 0, canvas.getWidth(), canvas.getHeight());
        this.mBlurNode.setRenderEffect(this.mBlurEffect);
        super.dispatchDraw(this.mBlurNode.beginRecording());
        this.mBlurNode.endRecording();
        int iSave = canvas.save();
        if (this.mShouldUseRoundedRectClipping) {
            canvas.clipPath(this.mRoundedClipPath);
        }
        canvas.drawRenderNode(this.mBlurNode);
        canvas.restoreToCount(iSave);
        for (int i = 0; i < getChildCount(); i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView != null ? expandableView.isHeadsUpState() : false) {
                super.drawChild(canvas, expandableView, getDrawingTime());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.mExt.dispatchTouchEvent(this.mController, onKeyguard(), motionEvent, this.mOwnScrollY)) {
            return TouchLogger.logDispatchTouch("StackScroller", motionEvent, super.dispatchTouchEvent(motionEvent));
        }
        super.requestDisallowInterceptTouchEvent(false);
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.mShouldUseRoundedRectClipping;
        if (this.mBlurEffect != null) {
            if (view instanceof ExpandableView ? ((ExpandableView) view).isHeadsUpState() : false) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        if (!this.mLaunchingNotification || !z) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ExpandableView expandableView = (ExpandableView) view;
        Path path = (expandableView.isExpandAnimationRunning() || expandableView.hasExpandingChild()) ? null : this.mRoundedClipPath;
        if (this.mShouldUseRoundedRectClipping && path != null) {
            canvas.clipPath(path);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return zDrawChild;
    }

    public final void drawDispatchedChildren(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        indentingPrintWriterAsIndenting.println("Internal state:");
        NotificationStackScrollLayout$$ExternalSyntheticLambda10 notificationStackScrollLayout$$ExternalSyntheticLambda10 = new NotificationStackScrollLayout$$ExternalSyntheticLambda10();
        notificationStackScrollLayout$$ExternalSyntheticLambda10.f$0 = this;
        notificationStackScrollLayout$$ExternalSyntheticLambda10.f$1 = indentingPrintWriterAsIndenting;
        notificationStackScrollLayout$$ExternalSyntheticLambda10.f$2 = jElapsedRealtime;
        notificationStackScrollLayout$$ExternalSyntheticLambda10.f$3 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, notificationStackScrollLayout$$ExternalSyntheticLambda10);
        indentingPrintWriterAsIndenting.println();
        indentingPrintWriterAsIndenting.println("Contents:");
        NotificationStackScrollLayout$$ExternalSyntheticLambda11 notificationStackScrollLayout$$ExternalSyntheticLambda11 = new NotificationStackScrollLayout$$ExternalSyntheticLambda11();
        notificationStackScrollLayout$$ExternalSyntheticLambda11.f$0 = this;
        notificationStackScrollLayout$$ExternalSyntheticLambda11.f$1 = indentingPrintWriterAsIndenting;
        notificationStackScrollLayout$$ExternalSyntheticLambda11.f$2 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, notificationStackScrollLayout$$ExternalSyntheticLambda11);
    }

    public final void endDrag$1() {
        setIsBeingDragged(false);
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        if (getCurrentOverScrollAmount(true) > 0.0f) {
            setOverScrollAmount(0.0f, true, true, true);
        }
        if (getCurrentOverScrollAmount(false) > 0.0f) {
            setOverScrollAmount(0.0f, false, true, true);
        }
    }

    public final void generateAddAnimation(ExpandableView expandableView) {
        if (this.mExt.shouldSuppressPromotionAnimations(expandableView, "generateAddAnimation")) {
            return;
        }
        if (this.mIsExpanded && this.mAnimationsEnabled && !this.mChangePositionInProgress && !this.mAmbientState.isFullyHidden()) {
            this.mChildrenToAddAnimated.add(expandableView);
            this.mNeedsAnimation = true;
        }
        if (!(expandableView instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) expandableView).mIsHeadsUp : false) || !this.mAnimationsEnabled || this.mChangePositionInProgress || this.mAmbientState.isFullyHidden()) {
            return;
        }
        this.mAddedHeadsUpChildren.add(expandableView);
        this.mChildrenToAddAnimated.remove(expandableView);
    }

    public final void generateHeadsUpAnimation(ExpandableNotificationRow expandableNotificationRow, boolean z, RectF rectF) {
        boolean z2 = false;
        boolean z3 = rectF != null;
        boolean z4 = this.mAnimationsEnabled && (z || this.mHeadsUpGoingAwayAnimationsAllowed);
        boolean z5 = !this.mIsExpanded && (expandableNotificationRow.getEntryAdapter() != null ? expandableNotificationRow.getEntryAdapter().isSeenInShade() : false);
        if (!z4 || z5) {
            return;
        }
        if (this.mHeadsUpChangeAnimations.containsKey(expandableNotificationRow) && ((HeadsUpAnimationEvent) this.mHeadsUpChangeAnimations.get(expandableNotificationRow)).isHeadsUpAppearance) {
            z2 = true;
        }
        if (!z && z2) {
            this.mHeadsUpChangeAnimations.remove(expandableNotificationRow);
            NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
            if (notificationStackScrollLogger == null) {
                return;
            }
            notificationStackScrollLogger.hunAnimationSkipped(expandableNotificationRow.getLoggingKey(), "previous hun appear animation cancelled");
            return;
        }
        if (z) {
            ((NotifInflateDelayStrategy) DependencyEx.sDependency.getDependency(NotifInflateDelayStrategy.class)).startWaitAction(1);
        }
        this.mHeadsUpChangeAnimations.put(expandableNotificationRow, new HeadsUpAnimationEvent(expandableNotificationRow, z, z3));
        this.mNeedsAnimation = true;
        if (!this.mIsExpanded && !this.mWillExpand && !z) {
            expandableNotificationRow.setHeadsUpAnimatingAway(true);
        }
        expandableNotificationRow.setHasStatusBarChipDuringHeadsUpAnimation(z3);
        requestChildrenUpdate$1();
    }

    public final boolean generateRemoveAnimation(ExpandableView expandableView) {
        if (expandableView instanceof EmptyShadeView) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "StackScroller", "generateRemoveAnimation false for EmptyShadeView:" + expandableView);
                return false;
            }
        } else if (!this.mExt.shouldSuppressPromotionAnimations(expandableView, "generateRemoveAnimation")) {
            boolean z = false;
            for (HeadsUpAnimationEvent headsUpAnimationEvent : this.mHeadsUpChangeAnimations.values()) {
                ExpandableNotificationRow row = headsUpAnimationEvent.getRow();
                boolean z2 = headsUpAnimationEvent.isHeadsUpAppearance;
                if (expandableView == row) {
                    this.mTmpHeadsUpChangeAnimations.add(headsUpAnimationEvent.getRow());
                    z |= z2;
                }
            }
            int i = 1;
            if (z) {
                ArrayList arrayList = this.mTmpHeadsUpChangeAnimations;
                NotificationStackScrollLayout$$ExternalSyntheticLambda9 notificationStackScrollLayout$$ExternalSyntheticLambda9 = new NotificationStackScrollLayout$$ExternalSyntheticLambda9(i);
                notificationStackScrollLayout$$ExternalSyntheticLambda9.f$0 = this;
                VarHandle.storeStoreFence();
                arrayList.forEach(notificationStackScrollLayout$$ExternalSyntheticLambda9);
                ((ExpandableNotificationRow) expandableView).setHeadsUpAnimatingAway(false);
            }
            this.mTmpHeadsUpChangeAnimations.clear();
            if (z && this.mAddedHeadsUpChildren.contains(expandableView)) {
                this.mAddedHeadsUpChildren.remove(expandableView);
                return false;
            }
            if (!this.mIsExpanded) {
                Boolean bool = (Boolean) expandableView.getTag(R.id.is_clicked_heads_up_tag);
                if (bool != null && bool.booleanValue()) {
                    if (!NotificationExtFlag.OPLUS_HEADSUP) {
                        this.mClearTransientViewsWhenFinished.add(expandableView);
                    }
                    return expandableView.mInRemovalAnimation;
                }
            }
            if (this.mIsExpanded && this.mAnimationsEnabled) {
                if (!this.mChildrenToAddAnimated.contains(expandableView)) {
                    this.mChildrenToRemoveAnimated.add(expandableView);
                    this.mNeedsAnimation = true;
                    return true;
                }
                this.mChildrenToAddAnimated.remove(expandableView);
                this.mFromMoreCardAdditions.remove(expandableView);
            }
        }
        return false;
    }

    public boolean getAnimExpandBecauseOfUserSlide() {
        return this.mAnimExpandBecauseOfUserSlid;
    }

    public float getAppearFraction() {
        return this.mLastSentAppear;
    }

    public float getBottomMostNotificationBottom() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() != 8) {
                float translationY = (expandableView.getTranslationY() + expandableView.getActualHeight()) - Math.max(expandableView.getClipBottomAmount(), expandableView.getBottomOverlap());
                if (translationY > f) {
                    f = translationY;
                }
            }
        }
        return getStackTranslation() + f;
    }

    public boolean getCheckSnoozeLeaveBehind() {
        return this.mCheckForLeavebehind;
    }

    public final ExpandableView getChildAtPosition(float f, boolean z, boolean z2, float f2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() == 0 && (!z2 || !(expandableView instanceof StackScrollerDecorView))) {
                float translationY = expandableView.getTranslationY();
                float fMax = Math.max(Math.max(0, expandableView.getClipTopAmount()), expandableView.getTopOverlap()) + translationY;
                float actualHeight = (expandableView.getActualHeight() + translationY) - Math.max(expandableView.getClipBottomAmount(), expandableView.getBottomOverlap());
                int width = getWidth();
                if ((actualHeight - fMax >= this.mMinInteractionHeight || !z) && f2 >= fMax && f2 <= actualHeight && f >= 0.0f && f <= width) {
                    if (!(expandableView instanceof ExpandableNotificationRow)) {
                        return expandableView;
                    }
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                    boolean zEquals = Objects.equals(expandableNotificationRow.getNotificationParent(), this.mTopHeadsUpRow);
                    if (this.mIsExpanded || !expandableNotificationRow.mIsHeadsUp || !expandableNotificationRow.mPinnedStatus.isPinned() || this.mTopHeadsUpRow == expandableNotificationRow || zEquals) {
                        return expandableNotificationRow.getViewAtPosition(f2 - translationY);
                    }
                }
            }
        }
        return null;
    }

    public final ExpandableView getChildAtRawPosition(float f, float f2) {
        getLocationOnScreen(this.mTempInt2);
        int[] iArr = this.mTempInt2;
        return getChildAtPosition(f - iArr[0], true, true, f2 - iArr[1]);
    }

    public boolean getClearAllInProgress() {
        return this.mClearAllInProgress;
    }

    public int getContainerChildCount() {
        return getChildCount();
    }

    public final float getCurrentOverScrollAmount(boolean z) {
        AmbientState ambientState = this.mAmbientState;
        return z ? ambientState.mOverScrollTopAmount : ambientState.mOverScrollBottomAmount;
    }

    public boolean getDisallowDismissInThisMotion() {
        return this.mDisallowDismissInThisMotion;
    }

    public boolean getDisallowScrollingInThisMotion() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isTablet() ? this.mDisallowTableScrollingInThisMotion : this.mDisallowScrollingInThisMotion;
    }

    public int getEmptyBottomMargin() {
        return getEmptyBottomMarginInternal();
    }

    public int getEmptyShadeViewHeight() {
        return this.mEmptyShadeView.getHeight();
    }

    public ExpandHelper getExpandHelper() {
        return this.mExpandHelper;
    }

    public float getExpandedHeight() {
        return this.mLastSentExpandedHeight;
    }

    public boolean getExpandedInThisMotion() {
        return this.mExpandedInThisMotion;
    }

    public final View getFirstChildBelowTranlsationY(float f, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                float translationY = childAt.getTranslationY();
                if (translationY >= f) {
                    return childAt;
                }
                if (!z && (childAt instanceof ExpandableNotificationRow)) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                    if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.mChildrenExpanded) {
                        List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
                        int size = attachedChildren.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ExpandableNotificationRow expandableNotificationRow2 = attachedChildren.get(i2);
                            if (expandableNotificationRow2.getTranslationY() + translationY >= f) {
                                return expandableNotificationRow2;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public ExpandableView getFirstChildNotGone() {
        return getFirstChildNotGoneInternal();
    }

    public HeadsUpTouchHelper.Callback getHeadsUpCallback() {
        return this.mHeadsUpCallback;
    }

    public int getImeInset() {
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = this.mExt;
        int i = this.mImeInset;
        int height = getRootView().getHeight();
        int height2 = getHeight();
        ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt).getClass();
        int i2 = i - (height - height2);
        if (i2 > 0) {
            return i2;
        }
        return 0;
    }

    public float getIntrinsicContentHeight() {
        return this.mIntrinsicContentHeight;
    }

    public int getIntrinsicPadding() {
        return this.mIntrinsicPadding;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public int getIntrinsicStackHeight() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0;
    }

    @VisibleForTesting
    public boolean getIsBeingDragged() {
        return this.mIsBeingDragged;
    }

    public boolean getIsExpanded() {
        return this.mIsExpanded;
    }

    public ExpandableView getLastChildNotGone() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8 && childAt != this.mShelf) {
                return (ExpandableView) childAt;
            }
        }
        return null;
    }

    public int getLayoutMinHeight() {
        return getLayoutMinHeightInternal();
    }

    public int getMinExpansionHeight() {
        return (this.mShelf.getIntrinsicHeight() - Math.max(0, ((this.mShelf.getIntrinsicHeight() - this.mStatusBarHeight) + this.mWaterfallTopInset) / 2)) + this.mWaterfallTopInset;
    }

    public int getNotGoneChildCount() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i2);
            if (expandableView != null && expandableView.getVisibility() != 8 && !expandableView.mWillBeGone && expandableView != this.mShelf) {
                i++;
            }
        }
        return i;
    }

    public NotificationPanelViewController getNotificationPanelController() {
        return this.mNotificationPanelController;
    }

    public float getNotificationSquishinessFraction() {
        StackScrollAlgorithm stackScrollAlgorithm = this.mStackScrollAlgorithm;
        AmbientState ambientState = this.mAmbientState;
        float intrinsicHeight = (ambientState.getShelf() == null || stackScrollAlgorithm.mTempAlgorithmState.firstViewInShelf == null) ? 0.0f : ambientState.getShelf().getIntrinsicHeight();
        float scrimTopPaddingOrZero = stackScrollAlgorithm.getScrimTopPaddingOrZero(ambientState);
        float interpolatedStackHeight = (ambientState.getInterpolatedStackHeight() - intrinsicHeight) - scrimTopPaddingOrZero;
        float stackEndHeight = (ambientState.getStackEndHeight() - intrinsicHeight) - scrimTopPaddingOrZero;
        if (stackEndHeight == 0.0f) {
            return 0.0f;
        }
        return interpolatedStackHeight / stackEndHeight;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    @NonNull
    public ObservableState getObservableLeft() {
        return this.mObservableLeft;
    }

    public boolean getOnlyScrollingInThisMotion() {
        return this.mOnlyScrollingInThisMotion;
    }

    public float getOpeningHeight() {
        StackScrollerDecorView stackScrollerDecorView = this.mEmptyShadeView;
        return (stackScrollerDecorView == null || stackScrollerDecorView.getVisibility() == 8) ? getMinExpansionHeight() : getAppearEndPosition();
    }

    @VisibleForTesting
    public int getOwnScrollY() {
        return this.mOwnScrollY;
    }

    public int getPaddingAfterMedia() {
        return this.mGapHeight + this.mPaddingBetweenElements;
    }

    public final int getPositionInLinearLayout$1(View view) {
        ExpandableNotificationRow expandableNotificationRow;
        ExpandableNotificationRow notificationParent;
        View view2 = view;
        if (view2 != null) {
            if (view2 instanceof ExpandableNotificationRow ? ((GroupMembershipManagerImpl) this.mGroupMembershipManager).isChildInGroup(((ExpandableNotificationRow) view2).getEntryAdapter()) : false) {
                ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) view2;
                notificationParent = expandableNotificationRow2.getNotificationParent();
                expandableNotificationRow = expandableNotificationRow2;
                view2 = notificationParent;
            } else {
                expandableNotificationRow = null;
                notificationParent = null;
            }
            float scrimTopPaddingOrZero = getScrimTopPaddingOrZero();
            int intrinsicHeight = (int) scrimTopPaddingOrZero;
            int i = -1;
            ExpandableView expandableView = null;
            int i2 = 0;
            while (i2 < getChildCount()) {
                ExpandableView expandableView2 = (ExpandableView) getChildAt(i2);
                boolean z = expandableView2.getVisibility() != 8;
                if (z) {
                    i++;
                }
                int i3 = i;
                if (z && !(expandableView2 instanceof NotificationShelf)) {
                    float f = intrinsicHeight;
                    if (f != scrimTopPaddingOrZero) {
                        if (expandableView != null) {
                            intrinsicHeight = (int) (this.mStackScrollAlgorithm.getGapHeightForChild(this.mSectionsManager, i3, expandableView2, expandableView, this.mAmbientState.getFractionToShade(), this.mAmbientState.isOnKeyguard()) + f);
                        }
                        intrinsicHeight += this.mPaddingBetweenElements;
                    }
                }
                if (expandableView2 == view2) {
                    if (notificationParent != null) {
                        return intrinsicHeight + (notificationParent.mIsSummaryWithChildren ? notificationParent.mChildrenContainer.getPositionInLinearLayout(expandableNotificationRow) : 0);
                    }
                    return intrinsicHeight;
                }
                if (z) {
                    intrinsicHeight = expandableView2.getIntrinsicHeight() + intrinsicHeight;
                    expandableView = expandableView2;
                }
                i2++;
                i = i3;
            }
        }
        return 0;
    }

    public float getPulseHeight() {
        return this.mAmbientState.getPulseHeight();
    }

    public float getQsExpansionFraction() {
        return this.mQsExpansionFraction;
    }

    public final float getRubberBandFactor(boolean z) {
        if (!z) {
            return 0.1f;
        }
        if (this.mExpandedInThisMotion) {
            return 0.15f;
        }
        if (this.mIsExpansionChanging || this.mPanelTracking) {
            return 0.21f;
        }
        return (!this.mScrolledToTopOnFirstDown || this.mShouldUseSplitNotificationShade) ? 0.1f : 1.0f;
    }

    public int getScrollRange() {
        int contentHeight = getContentHeight();
        if (!this.mIsExpanded && this.mInHeadsUpPinnedMode) {
            contentHeight = this.mHeadsUpInset + getTopHeadsUpPinnedHeight();
            NotificationPanelViewControllerEx ext = this.mNotificationPanelController.getExt();
            ext.getClass();
            if ((ext instanceof NotificationPanelViewControllerExImp) && !isHeadsUpTransition()) {
                contentHeight = (int) (Math.max(0.0f, this.mAmbientState.getExt().getHeadTrackingHeight()) + contentHeight);
            }
        }
        int iMax = Math.max(0, contentHeight - this.mMaxLayoutHeight);
        int imeInset = getImeInset();
        int iMin = Math.min(imeInset, Math.max(0, contentHeight - (getHeight() - imeInset))) + iMax;
        return iMin > 0 ? Math.max(getScrollAmountToScrollBoundary(), iMin) : iMin;
    }

    @Nullable
    public ExpandableView getShelf() {
        return this.mShelf;
    }

    @VisibleForTesting
    public int getSidePaddings() {
        return this.mSidePaddings;
    }

    public int getSpeedBumpIndex() {
        if (this.mSpeedBumpIndexDirty) {
            this.mSpeedBumpIndexDirty = false;
            int childCount = getChildCount();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() != 8 && (childAt instanceof ExpandableNotificationRow)) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                    int sectionBucket = expandableNotificationRow.getEntryAdapter().getSectionBucket();
                    boolean zIsAmbient = expandableNotificationRow.getEntryAdapter().isAmbient();
                    i2++;
                    boolean z = true;
                    if (!this.mHighPriorityBeforeSpeedBump) {
                        z = true ^ zIsAmbient;
                    } else if (sectionBucket >= 6) {
                        z = false;
                    }
                    if (z) {
                        i = i2;
                    }
                }
            }
            this.mSpeedBumpIndex = i;
        }
        return this.mSpeedBumpIndex;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public int getStackBottomInset() {
        return this.mShelf.getIntrinsicHeight() + this.mPaddingBetweenElements;
    }

    public float getStackTranslation() {
        return this.mAmbientState.getStackTranslation();
    }

    public int getTopClippingStartLocation() {
        if (this.mIsExpanded) {
            return this.mQsScrollBoundaryPosition;
        }
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public int getTopHeadsUpHeight() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0;
    }

    public int getTopPadding() {
        return this.mAmbientState.getTopPadding();
    }

    public float getTopPaddingOverflow() {
        return this.mTopPaddingOverflow;
    }

    public ViewGroup getViewParentForNotification() {
        return this;
    }

    public List<ExpandableView> getVisibleChildren() {
        return this.mStackScrollAlgorithm.getVisibleChildren();
    }

    public int getVisibleChildrenCount() {
        return this.mStackScrollAlgorithm.getVisibleChildrenCount();
    }

    public float getWakeUpHeight() {
        if (getFirstChildWithBackground() != null) {
            return this.mKeyguardBypassEnabled ? r0.getHeadsUpHeightWithoutHeader() : r0.getCollapsedHeight();
        }
        return 0.0f;
    }

    public final void handleEmptySpaceClick$1(MotionEvent motionEvent) {
        boolean zIsBelowLastNotification = isBelowLastNotification(this.mInitialTouchX, this.mInitialTouchY);
        int i = this.mStatusBarState;
        boolean z = this.mTouchIsClick;
        NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
        if (notificationStackScrollLogger != null) {
            notificationStackScrollLogger.logEmptySpaceClick(zIsBelowLastNotification, i, z, MotionEvent.actionToString(motionEvent.getActionMasked()));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                NotificationStackScrollLogger notificationStackScrollLogger2 = this.mLogger;
                if (notificationStackScrollLogger2 == null) {
                    return;
                }
                notificationStackScrollLogger2.logShadeDebugEvent("handleEmptySpaceClick: MotionEvent ignored");
                return;
            }
            int classification = motionEvent.getClassification();
            int i2 = this.mTouchSlop;
            float f = classification == 1 ? i2 * this.mSlopMultiplier : i2;
            if (this.mTouchIsClick) {
                if (Math.abs(motionEvent.getY() - this.mInitialTouchY) > f || Math.abs(motionEvent.getX() - this.mInitialTouchX) > f) {
                    this.mTouchIsClick = false;
                    return;
                }
                return;
            }
            return;
        }
        if (this.mStatusBarState != 1 && this.mTouchIsClick && isBelowLastNotification(this.mInitialTouchX, this.mInitialTouchY)) {
            NotificationStackScrollLogger notificationStackScrollLogger3 = this.mLogger;
            if (notificationStackScrollLogger3 != null) {
                notificationStackScrollLogger3.logShadeDebugEvent("handleEmptySpaceClick: touch event propagated further");
            }
            OnEmptySpaceClickListener onEmptySpaceClickListener = this.mOnEmptySpaceClickListener;
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            NotificationPanelViewController notificationPanelViewController = ((NotificationPanelViewController$$ExternalSyntheticLambda3) onEmptySpaceClickListener).f$0;
            notificationPanelViewController.mExt.onEmptySpaceClick(rawX, rawY, notificationPanelViewController.mBarState, notificationPanelViewController.mQsController, notificationPanelViewController.mExpandedFraction);
        }
        if (((NotificationStackScrollLayoutExtImpl) this.mExt).isOnLockscreenNtfCenter() && this.mTouchIsClick && this.mInitialTouchY < getTopPadding()) {
            NotificationStackScrollLogger notificationStackScrollLogger4 = this.mLogger;
            if (notificationStackScrollLogger4 != null) {
                notificationStackScrollLogger4.logShadeDebugEvent("handleEmptySpaceClick: touch event in top empty area");
            }
            OnEmptySpaceClickListener onEmptySpaceClickListener2 = this.mOnEmptySpaceClickListener;
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            NotificationPanelViewController notificationPanelViewController2 = ((NotificationPanelViewController$$ExternalSyntheticLambda3) onEmptySpaceClickListener2).f$0;
            notificationPanelViewController2.mExt.onEmptySpaceClick(rawX2, rawY2, notificationPanelViewController2.mBarState, notificationPanelViewController2.mQsController, notificationPanelViewController2.mExpandedFraction);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return !this.mForceNoOverlappingRendering && super.hasOverlappingRendering();
    }

    public final void initView(Context context, NotificationSwipeHelper notificationSwipeHelper, NotificationStackSizeCalculator notificationStackSizeCalculator) throws Resources.NotFoundException {
        this.mScroller = this.mExt.createOplusSpringOverScroller(getContext());
        this.mSwipeHelper = notificationSwipeHelper;
        this.mNotificationStackSizeCalculator = notificationStackSizeCalculator;
        setDescendantFocusability(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION);
        setClipChildren(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mSlopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mOverflingDistance = viewConfiguration.getScaledOverflingDistance();
        Resources resources = context.getResources();
        NotificationSwipeHelper notificationSwipeHelper2 = this.mSwipeHelper;
        notificationSwipeHelper2.getClass();
        float f = resources.getDisplayMetrics().density;
        notificationSwipeHelper2.setDensityScale(f);
        ((SwipeHelper) notificationSwipeHelper2).mCallback.onDensityScaleChange(f);
        notificationSwipeHelper2.mFalsingThreshold = resources.getDimensionPixelSize(R.dimen.swipe_helper_falsing_threshold);
        this.mGapHeight = resources.getDimensionPixelSize(R.dimen.notification_section_divider_height);
        this.mStackScrollAlgorithm.initView(context);
        this.mStateAnimator.initView(context);
        AmbientState ambientState = this.mAmbientState;
        ambientState.getClass();
        ambientState.mZDistanceBetweenElements = Math.max(1, context.getResources().getDimensionPixelSize(R.dimen.z_distance_between_notifications));
        ambientState.mExt.reload();
        this.mPaddingBetweenElements = Math.max(1, resources.getDimensionPixelSize(R.dimen.notification_divider_height));
        this.mMinimumSpacingBetweenChildren = Math.max(1, resources.getDimensionPixelSize(R.dimen.notification_minimum_spacing_between_children));
        this.mMinTopOverScrollToEscape = resources.getDimensionPixelSize(R.dimen.min_top_overscroll_to_qs);
        this.mStatusBarHeight = SystemBarUtils.getStatusBarHeight(((ViewGroup) this).mContext);
        this.mBottomPadding = resources.getDimensionPixelSize(R.dimen.notification_panel_padding_bottom);
        this.mMinimumPaddings = resources.getDimensionPixelSize(R.dimen.notification_side_paddings_single);
        this.mQsTilePadding = resources.getDimensionPixelOffset(R.dimen.qs_tile_margin_horizontal);
        this.mSidePaddings = this.mMinimumPaddings;
        this.mMinInteractionHeight = resources.getDimensionPixelSize(R.dimen.notification_min_interaction_height);
        this.mCornerRadius = resources.getDimensionPixelSize(R.dimen.notification_corner_radius);
        this.mHeadsUpInset = resources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding) + this.mStatusBarHeight;
        this.mQsScrollBoundaryPosition = this.mExt.getQuickQsOffsetHeight();
        this.mExt.initView(context);
        ExpandHelper expandHelper = this.mExpandHelper;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_min_height);
        resources.getDimensionPixelSize(R.dimen.notification_max_height);
        expandHelper.mSmallSize = dimensionPixelSize;
        expandHelper.mPullGestureMinXSpan = expandHelper.mContext.getResources().getDimension(R.dimen.pull_span_min);
        OplusExpandHelperEx oplusExpandHelperEx = expandHelper.mExt;
        expandHelper.mPullDownKeepRowExpandDifferenceSize = oplusExpandHelperEx.getKeepRowExpandDifferenceSize();
        oplusExpandHelperEx.initDimens(expandHelper.mContext);
        expandHelper.mTouchSlop = ViewConfiguration.get(expandHelper.mContext).getScaledTouchSlop();
        expandHelper.mSlopMultiplier = ViewConfiguration.getAmbiguousGestureMultiplier();
        expandHelper.mMinimumVelocity = r3.getScaledMinimumFlingVelocity();
        expandHelper.mSGD = new ScaleGestureDetector(expandHelper.mContext, expandHelper.mScaleGestureListener);
        expandHelper.mFlingAnimationUtils = new FlingAnimationUtils(expandHelper.mContext.getResources().getDisplayMetrics(), 0.3f);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        this.mExt.requestScreenState(this, 3);
        return super.invalidateChildInParent(iArr, rect);
    }

    public final boolean isBelowLastNotification(float f, float f2) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            ExpandableView expandableView = (ExpandableView) getChildAt(childCount);
            if (expandableView.getVisibility() != 8 && expandableView.getVisibility() != 4 && expandableView != this.mShelf) {
                float y = expandableView.getY();
                if (y > f2) {
                    return false;
                }
                boolean z = f2 > (((float) expandableView.getActualHeight()) + y) - ((float) Math.max(expandableView.getClipBottomAmount(), expandableView.getBottomOverlap()));
                FooterView footerView = this.mFooterView;
                if (expandableView != footerView) {
                    if (expandableView == this.mEmptyShadeView) {
                        return true;
                    }
                    if (!z) {
                        return false;
                    }
                } else if (z) {
                    continue;
                } else {
                    float x = f - footerView.getX();
                    float f3 = f2 - y;
                    if (x >= footerView.mContent.getX() && x <= footerView.mContent.getX() + footerView.mContent.getWidth() && f3 >= footerView.mContent.getY() && f3 <= footerView.mContent.getY() + footerView.mContent.getHeight()) {
                        return false;
                    }
                }
            }
        }
        return f2 > getStackTranslation() + ((float) getTopPadding());
    }

    public final boolean isFullySwipedOut(ExpandableView expandableView) {
        float measuredWidth;
        float fAbs = Math.abs(expandableView.getTranslation());
        if (this.mDismissUsingRowTranslationX) {
            float measuredWidth2 = expandableView.getMeasuredWidth();
            float measuredWidth3 = getMeasuredWidth();
            measuredWidth = measuredWidth3 - ((measuredWidth3 - measuredWidth2) / 2.0f);
        } else {
            measuredWidth = expandableView.getMeasuredWidth();
        }
        return fAbs >= Math.abs(measuredWidth);
    }

    public final boolean isHeadsUpTransition() {
        return this.mAmbientState.getTrackedHeadsUpRow() != null;
    }

    @VisibleForTesting
    public boolean isInScrollableRegion(MotionEvent motionEvent) {
        return !isInsideQsHeader(motionEvent);
    }

    public final boolean isInsideQsHeader(MotionEvent motionEvent) {
        QSHeaderBoundsProvider qSHeaderBoundsProvider = this.mQSHeaderBoundsProvider;
        if (qSHeaderBoundsProvider == null) {
            return false;
        }
        qSHeaderBoundsProvider.getBoundsOnScreenProvider().invoke(this.mQsHeaderBound);
        this.mQsHeaderBound.offsetTo(Math.round((motionEvent.getRawX() - motionEvent.getX()) + ((Integer) this.mQSHeaderBoundsProvider.getLeftProvider().invoke()).intValue()), Math.round(motionEvent.getRawY() - motionEvent.getY()));
        return this.mQsHeaderBound.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public final boolean isRubberbanded(boolean z) {
        return !z || this.mExpandedInThisMotion || this.mIsExpansionChanging || this.mPanelTracking || !this.mScrolledToTopOnFirstDown;
    }

    @VisibleForTesting
    public boolean isVisible(View view) {
        boolean clipBounds = view.getClipBounds(this.mTmpRect);
        if (view.getVisibility() == 0) {
            return !clipBounds || this.mTmpRect.height() > 0;
        }
        return false;
    }

    public final void notifyAppearChangedListeners() {
        float fSaturate;
        float pulseHeight;
        if (this.mKeyguardBypassEnabled && onKeyguard()) {
            fSaturate = calculateAppearFractionBypassInternal();
            pulseHeight = getPulseHeight();
        } else {
            fSaturate = MathUtils.saturate(calculateAppearFraction());
            pulseHeight = this.mExpandedHeight;
        }
        if (fSaturate == this.mLastSentAppear && pulseHeight == this.mLastSentExpandedHeight) {
            return;
        }
        this.mLastSentAppear = fSaturate;
        this.mLastSentExpandedHeight = pulseHeight;
        for (int i = 0; i < this.mExpandedHeightListeners.size(); i++) {
            ((BiConsumer) this.mExpandedHeightListeners.get(i)).accept(Float.valueOf(pulseHeight), Float.valueOf(fSaturate));
        }
    }

    public final void notifyHeightChangeListener(ExpandableView expandableView, boolean z) {
        ExpandableView.OnHeightChangedListener onHeightChangedListener = this.mOnHeightChangedListener;
        if (onHeightChangedListener != null) {
            onHeightChangedListener.onHeightChanged(expandableView, z, "NSSL.notifyHeightChangeListener");
        }
        Runnable runnable = this.mOnHeightChangedRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void notifyOverscrollTopListener(float f, boolean z) {
        this.mExpandHelper.mOnlyMovements = f > 1.0f;
        if (this.mDontReportNextOverScroll) {
            this.mDontReportNextOverScroll = false;
            return;
        }
        OnOverscrollTopChangedListener onOverscrollTopChangedListener = this.mOverscrollTopChangedListener;
        if (onOverscrollTopChangedListener != null) {
            QuickSettingsControllerImpl.NsslOverscrollTopChangedListener nsslOverscrollTopChangedListener = (QuickSettingsControllerImpl.NsslOverscrollTopChangedListener) onOverscrollTopChangedListener;
            QuickSettingsControllerImpl quickSettingsControllerImpl = nsslOverscrollTopChangedListener.this$0;
            if (!quickSettingsControllerImpl.mSplitShadeEnabled) {
                if (!((OplusLockscreenShadeTransitionControllerEx) quickSettingsControllerImpl.mOplusLockscreenShadeTransitionControllerLazy.get()).isOnLockscreenNtfCenter()) {
                    ValueAnimator valueAnimator = quickSettingsControllerImpl.mExpansionAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (!quickSettingsControllerImpl.isExpansionEnabled()) {
                        if (LogUtil.getNormalDebug()) {
                            QuickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0 quickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0 = new QuickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0();
                            quickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0.f$0 = nsslOverscrollTopChangedListener;
                            quickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0.f$1 = f;
                            VarHandle.storeStoreFence();
                            LogUtil.d(LogUtil.TAG_NOTIFICATION, "QuickSettingsController", quickSettingsControllerImpl$NsslOverscrollTopChangedListener$$ExternalSyntheticLambda0);
                        }
                        f = 0.0f;
                    }
                    if (f < 1.0f) {
                        f = 0.0f;
                    }
                    quickSettingsControllerImpl.setOverScrolling(f != 0.0f && z);
                    quickSettingsControllerImpl.mExpansionFromOverscroll = f != 0.0f;
                    quickSettingsControllerImpl.mLastOverscroll = f;
                    quickSettingsControllerImpl.updateQsState();
                    quickSettingsControllerImpl.setExpansionHeight(quickSettingsControllerImpl.getMinExpansionHeight() + f);
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "QuickSettingsController", "onOverscrollTopChanged ignore as in SHADE_LOCKED");
                }
            }
        }
        ((OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class)).onOverscrollTopChanged();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.mWaterfallTopInset = 0;
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        if (displayCutout != null) {
            this.mWaterfallTopInset = displayCutout.getWaterfallInsets().top;
        }
        if (!this.mIsInsetAnimationRunning) {
            updateImeInset$1(windowInsets);
        }
        return windowInsets;
    }

    public final void onChildHeightChanged(ExpandableView expandableView, boolean z) {
        boolean z2 = this.mAnimateStackYForContentHeightChange;
        if (z) {
            this.mAnimateStackYForContentHeightChange = true;
        }
        updateContentHeight();
        boolean z3 = expandableView instanceof ExpandableNotificationRow;
        if (z3) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            if (!onKeyguard() && expandableNotificationRow.mIsUserSwipingToExpandRow && expandableNotificationRow != getFirstChildNotGoneInternal() && !expandableNotificationRow.mIsSummaryWithChildren) {
                float translationY = expandableNotificationRow.getTranslationY() + expandableNotificationRow.getActualHeight();
                if (expandableNotificationRow.isChildInGroup()) {
                    translationY += expandableNotificationRow.getNotificationParent().getTranslationY();
                }
                int stackTranslation = this.mMaxLayoutHeight + ((int) getStackTranslation());
                NotificationSection lastVisibleSection = this.mSectionsManager.getLastVisibleSection();
                if (expandableNotificationRow != (lastVisibleSection == null ? null : lastVisibleSection.getLastVisibleChild()) && this.mShelf.getVisibility() != 8) {
                    stackTranslation -= this.mShelf.getIntrinsicHeight() + this.mPaddingBetweenElements;
                }
                float f = stackTranslation;
                if (translationY > f) {
                    setOwnScrollY((int) ((getOwnScrollY() + translationY) - f));
                    this.mDisallowScrollingInThisMotion = true;
                    this.mDisallowTableScrollingInThisMotion = true;
                } else {
                    this.mDisallowTableScrollingInThisMotion = false;
                }
            }
        }
        clampScrollPosition();
        notifyHeightChangeListener(expandableView, z);
        ExpandableNotificationRow expandableNotificationRow2 = z3 ? (ExpandableNotificationRow) expandableView : null;
        NotificationSection firstVisibleSection = this.mSectionsManager.getFirstVisibleSection();
        ExpandableView firstVisibleChild = firstVisibleSection != null ? firstVisibleSection.getFirstVisibleChild() : null;
        if (expandableNotificationRow2 != null && (expandableNotificationRow2 == firstVisibleChild || expandableNotificationRow2.getNotificationParent() == firstVisibleChild)) {
            updateAlgorithmLayoutMinHeight();
        }
        if (z && this.mAnimationsEnabled && (this.mIsExpanded || (expandableNotificationRow2 != null && expandableNotificationRow2.mPinnedStatus.isPinned()))) {
            this.mNeedViewResizeAnimation = true;
            this.mNeedsAnimation = true;
        }
        requestChildrenUpdate$1();
        if (this.mTopHeadsUpRow == expandableView) {
            Iterator<Object> it = this.mHeadsUpHeightChangedListeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.mAnimateStackYForContentHeightChange = z2;
    }

    public final void onClearAllAnimationsEnd(int i, List list) {
        InteractionJankMonitor.getInstance().end(62);
        ClearAllAnimationListener clearAllAnimationListener = this.mClearAllAnimationListener;
        if (clearAllAnimationListener != null) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) ((NotificationStackScrollLayoutController$$ExternalSyntheticLambda6) clearAllAnimationListener).f$0;
            NotifCollection notifCollection = notificationStackScrollLayoutController.mNotifCollection;
            if (i != 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    EntryAdapter entryAdapter = ((ExpandableNotificationRow) it.next()).getEntryAdapter();
                    arrayList.add(new EntryWithDismissStats(new DismissedByUserStats(3, notificationStackScrollLayoutController.mVisibilityProvider.obtain(entryAdapter.getKey(), true)), entryAdapter.getKey(), entryAdapter.getBackingHashCode()));
                }
                notifCollection.dismissNotifications(arrayList, false);
                return;
            }
            int currentUserId = notificationStackScrollLayoutController.mLockscreenUserManager.getCurrentUserId();
            notifCollection.getClass();
            Assert.isMainThread();
            notifCollection.checkForReentrantCall();
            NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
            notifCollectionLogger.logDismissAll(currentUserId);
            try {
                notifCollection.mStatusBarService.onClearAllNotifications(currentUserId);
            } catch (RemoteException e) {
                notifCollectionLogger.logRemoteExceptionOnClearAllNotifications(e);
            }
            ArrayList arrayList2 = new ArrayList(notifCollection.getAllNotifs());
            int size = arrayList2.size();
            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                NotificationEntry notificationEntry = (NotificationEntry) arrayList2.get(size2);
                if (!(((currentUserId != -1 && notificationEntry.getSbn().getUser().getIdentifier() != -1 && notificationEntry.getSbn().getUser().getIdentifier() != currentUserId) || !notificationEntry.isClearable() || NotifCollection.hasFlag(notificationEntry, 4096) || notificationEntry.getDismissState() == NotificationEntry.DismissState.DISMISSED || notifCollection.mNotifCollectionEx.shouldKeepNotifcationWhenTopStyleNotShow(notificationEntry, notificationEntry.getSbn().getNotification().extras)) ? false : true)) {
                    notifCollection.updateDismissInterceptors(notificationEntry);
                    if (((ArrayList) notificationEntry.mDismissInterceptors).size() > 0) {
                        notifCollectionLogger.logNotifClearAllDismissalIntercepted(notificationEntry, size2, size);
                    }
                    arrayList2.remove(size2);
                }
            }
            notifCollection.locallyDismissNotifications(arrayList2, false);
            notifCollection.mHasSkipPostBuildList = false;
            notifCollection.dispatchEventsAndRebuildList("dismissAllNotifications", false);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        getResources();
        updateSplitNotificationShade();
        this.mStatusBarHeight = SystemBarUtils.getStatusBarHeight(((ViewGroup) this).mContext);
        this.mSwipeHelper.setPagingTouchSlop(ViewConfiguration.get(getContext()).getScaledPagingTouchSlop());
        initView(getContext(), this.mSwipeHelper, this.mNotificationStackSizeCalculator);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        this.mExt.requestScreenState(this, 3);
        super.onDescendantInvalidated(view, view2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (!this.mScrollingEnabled || !this.mIsExpanded || this.mSwipeHelper.mIsSwiping || this.mExpandingNotification || this.mDisallowScrollingInThisMotion) {
            return false;
        }
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.mIsBeingDragged) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactor = (int) (axisValue * getVerticalScrollFactor());
                int scrollRange = getScrollRange();
                int ownScrollY = getOwnScrollY();
                int i = ownScrollY - verticalScrollFactor;
                int i2 = i >= 0 ? i > scrollRange ? scrollRange : i : 0;
                if (i2 != ownScrollY) {
                    setOwnScrollY(i2);
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    public final void onInitializeAccessibilityEventInternal(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEventInternal(accessibilityEvent);
        accessibilityEvent.setScrollable(this.mScrollable);
        accessibilityEvent.setMaxScrollX(((ViewGroup) this).mScrollX);
        accessibilityEvent.setScrollY(getOwnScrollY());
        accessibilityEvent.setMaxScrollY(getScrollRange());
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        if (this.mScrollable) {
            accessibilityNodeInfo.setScrollable(true);
            if (this.mBackwardScrollable) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP);
            }
            if (this.mForwardScrollable) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN);
            }
        }
        accessibilityNodeInfo.setClassName(ScrollView.class.getName());
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        NotificationStackScrollLayoutController.TouchHandler touchHandler = this.mTouchHandler;
        if (touchHandler == null || !touchHandler.onInterceptTouchEvent(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEventScroll(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.onInterceptTouchEventScroll(android.view.MotionEvent):boolean");
    }

    public final boolean onKeyguard() {
        return this.mStatusBarState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.mSuppressChildrenMeasureAndLayout) {
            float width = getWidth() / 2.0f;
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                float measuredWidth = r8.getMeasuredWidth() / 2.0f;
                getChildAt(i5).layout((int) (width - measuredWidth), 0, (int) (measuredWidth + width), r8.getMeasuredHeight());
            }
        }
        setMaxLayoutHeight(getHeight());
        updateContentHeight();
        clampScrollPosition();
        if (this.mExpandingNotificationRow == null) {
            requestChildrenUpdate$1();
            updateFirstAndLastBackgroundViews();
        }
        updateAlgorithmLayoutMinHeight();
        updateOwnTranslationZ();
        QSHeaderBoundsProvider qSHeaderBoundsProvider = this.mQSHeaderBoundsProvider;
        if (qSHeaderBoundsProvider != null) {
            ((Integer) qSHeaderBoundsProvider.getHeightProvider().invoke()).intValue();
        }
        this.mStackScrollAlgorithm.getClass();
        this.mAnimateStackYForContentHeightChange = false;
        this.mExt.updatePanelHeight(this.mNotificationPanelController);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection("NotificationStackScrollLayout#onMeasure");
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        ((NotificationStackScrollLayoutExtImpl) this.mExt).updateClearAllPosition(size, this.mShouldUseSplitNotificationShade);
        if (this.mSuppressChildrenMeasureAndLayout) {
            Trace.endSection();
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - (this.mSidePaddings * 2), View.MeasureSpec.getMode(i));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            measureChild(getChildAt(i3), iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        Trace.endSection();
    }

    public final void onOverScrollFling(int i, boolean z) {
        OnOverscrollTopChangedListener onOverscrollTopChangedListener = this.mOverscrollTopChangedListener;
        if (onOverscrollTopChangedListener != null) {
            float f = i;
            QuickSettingsControllerImpl.NsslOverscrollTopChangedListener nsslOverscrollTopChangedListener = (QuickSettingsControllerImpl.NsslOverscrollTopChangedListener) onOverscrollTopChangedListener;
            QuickSettingsControllerImpl quickSettingsControllerImpl = nsslOverscrollTopChangedListener.this$0;
            if (!quickSettingsControllerImpl.isSplitShadeAndTouchXOutsideQs(quickSettingsControllerImpl.mInitialTouchX)) {
                if (!((OplusLockscreenShadeTransitionControllerEx) quickSettingsControllerImpl.mOplusLockscreenShadeTransitionControllerLazy.get()).isOnLockscreenNtfCenter()) {
                    quickSettingsControllerImpl.mLastOverscroll = 0.0f;
                    quickSettingsControllerImpl.mExpansionFromOverscroll = false;
                    if (z) {
                        quickSettingsControllerImpl.setOverScrolling(false);
                    }
                    quickSettingsControllerImpl.setExpansionHeight(quickSettingsControllerImpl.getExpansionHeight());
                    boolean zIsExpansionEnabled = quickSettingsControllerImpl.isExpansionEnabled();
                    if (!zIsExpansionEnabled && z) {
                        f = 0.0f;
                    }
                    int i2 = (z && zIsExpansionEnabled) ? 0 : 1;
                    QuickSettingsControllerImpl$$ExternalSyntheticLambda0 quickSettingsControllerImpl$$ExternalSyntheticLambda0 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda0(4);
                    quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$0 = nsslOverscrollTopChangedListener;
                    VarHandle.storeStoreFence();
                    quickSettingsControllerImpl.flingQs(f, i2, quickSettingsControllerImpl$$ExternalSyntheticLambda0, false);
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "QuickSettingsController", "flingTopOverscroll ignore as in SHADE_LOCKED");
                }
            }
        }
        this.mDontReportNextOverScroll = true;
        setOverScrollAmount(0.0f, true, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0356  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onScrollTouch(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 1190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.onScrollTouch(android.view.MotionEvent):boolean");
    }

    public final void onSecondaryPointerUp$3(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.mActivePointerId) {
            int i = action == 0 ? 1 : 0;
            this.mLastMotionY = (int) motionEvent.getY(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mController;
        if (notificationStackScrollLayoutController == null || notificationStackScrollLayoutController.getExt() == null) {
            return;
        }
        this.mController.getExt().notifySizeChanged(i, i2, i3, i4);
    }

    public final void onSwipeBegin(View view) {
        if (!(view instanceof ExpandableNotificationRow)) {
            requestDisallowInterceptTouchEvent(true);
            return;
        }
        this.mSectionsManager.updateFirstAndLastViewsForAllSections(getChildrenWithBackground());
        RoundableTargets roundableTargetsFindRoundableTargets = this.mController.getNotificationTargetsHelper().findRoundableTargets((ExpandableNotificationRow) view, this, this.mSectionsManager);
        NotificationRoundnessManager notificationRoundnessManager = this.mController.getNotificationRoundnessManager();
        Roundable before = roundableTargetsFindRoundableTargets.getBefore();
        ExpandableNotificationRow swiped = roundableTargetsFindRoundableTargets.getSwiped();
        Roundable after = roundableTargetsFindRoundableTargets.getAfter();
        NotificationRoundnessManagerExt notificationRoundnessManagerExt = notificationRoundnessManager.mExt;
        notificationRoundnessManagerExt.getClass();
        if (!(notificationRoundnessManagerExt instanceof NotificationRoundnessManagerExtImp)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(before);
            arrayList.add(swiped);
            arrayList.add(after);
            notificationRoundnessManager.setViewsAffectedBySwipe(arrayList);
        }
        this.mController.getNotificationRoundnessManager().setRoundnessForAffectedViews(1.0f);
        updateFirstAndLastBackgroundViews();
        requestDisallowInterceptTouchEvent(true);
        updateContinuousShadowDrawing();
        requestChildrenUpdate$1();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        NotificationStackScrollLayoutController.TouchHandler touchHandler = this.mTouchHandler;
        return (touchHandler == null || !(zOnTouchEvent = touchHandler.onTouchEvent(motionEvent))) ? super.onTouchEvent(motionEvent) : zOnTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof ExpandableView) {
            onViewAddedInternal((ExpandableView) view);
        }
    }

    public final void onViewAddedInternal(ExpandableView expandableView) {
        this.mExt.onViewAdded(expandableView);
        expandableView.setHideSensitiveForIntrinsicHeight(this.mAmbientState.mHideSensitive);
        expandableView.setOnHeightChangedListener(this.mOnChildHeightChangedListener);
        boolean z = expandableView instanceof ExpandableNotificationRow;
        if (z) {
            ((ExpandableNotificationRow) expandableView).getEntryAdapter().addOnSensitivityChangedListener(this.mOnChildSensitivityChangedListener);
        }
        generateAddAnimation(expandableView);
        boolean z2 = (this.mAnimationsEnabled || this.mPulsing) && (this.mIsExpanded || isPinnedHeadsUp(expandableView));
        if (z) {
            ((ExpandableNotificationRow) expandableView).setAnimationRunning(z2);
        }
        if (z) {
            ((ExpandableNotificationRow) expandableView).setChronometerRunning(this.mIsExpanded);
        }
        if (z) {
            ((ExpandableNotificationRow) expandableView).setDismissUsingRowTranslationX(this.mDismissUsingRowTranslationX, true);
        }
        this.mExt.setChildDismissUsingRowTranslationX(expandableView, this.mDismissUsingRowTranslationX, this.mSectionsManager);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        Runnable runnable;
        super.onViewRemoved(view);
        ExpandableView expandableView = (ExpandableView) view;
        if (!this.mChildTransferInProgress) {
            if (this.mAmbientState.isOnKeyguard() && (runnable = this.mOnKeyguardTopLevelNotificationRemovedRunnable) != null && (expandableView instanceof ExpandableNotificationRow)) {
                runnable.run();
            }
            onViewRemovedInternal(expandableView, this);
        }
        this.mShelf.getClass();
        expandableView.requestRoundnessReset(NotificationShelf.SHELF_SCROLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewRemovedInternal(com.android.systemui.statusbar.notification.row.ExpandableView r9, android.view.ViewGroup r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.onViewRemovedInternal(com.android.systemui.statusbar.notification.row.ExpandableView, android.view.ViewGroup):void");
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            return;
        }
        cancelLongPress();
    }

    @VisibleForTesting
    public boolean outsideScrimBounds(float f, float f2) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        if (r6 != 16908346) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean performAccessibilityActionInternal(int r6, android.os.Bundle r7) {
        /*
            r5 = this;
            boolean r7 = super.performAccessibilityActionInternal(r6, r7)
            r0 = 1
            if (r7 == 0) goto L8
            return r0
        L8:
            boolean r7 = r5.isEnabled()
            r1 = 0
            if (r7 != 0) goto L10
            return r1
        L10:
            r7 = 4096(0x1000, float:5.74E-42)
            if (r6 == r7) goto L25
            r7 = 8192(0x2000, float:1.148E-41)
            if (r6 == r7) goto L23
            r7 = 16908344(0x1020038, float:2.3877386E-38)
            if (r6 == r7) goto L23
            r7 = 16908346(0x102003a, float:2.3877392E-38)
            if (r6 == r7) goto L25
            goto L68
        L23:
            r6 = -1
            goto L26
        L25:
            r6 = r0
        L26:
            int r7 = r5.getHeight()
            int r2 = r5.mPaddingBottom
            int r7 = r7 - r2
            int r2 = r5.getTopPadding()
            int r7 = r7 - r2
            int r2 = r5.mPaddingTop
            int r7 = r7 - r2
            com.android.systemui.statusbar.NotificationShelf r2 = r5.mShelf
            int r2 = r2.getIntrinsicHeight()
            int r7 = r7 - r2
            int r2 = r5.getOwnScrollY()
            int r6 = r6 * r7
            int r6 = r6 + r2
            int r7 = r5.getScrollRange()
            int r6 = java.lang.Math.min(r6, r7)
            int r6 = java.lang.Math.max(r1, r6)
            int r7 = r5.getOwnScrollY()
            if (r6 == r7) goto L68
            android.widget.OplusSpringOverScroller r7 = r5.mScroller
            int r2 = r5.mScrollX
            int r3 = r5.getOwnScrollY()
            int r4 = r5.getOwnScrollY()
            int r6 = r6 - r4
            r7.startScroll(r2, r3, r1, r6)
            r5.animateScroll()
            return r0
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.performAccessibilityActionInternal(int, android.os.Bundle):boolean");
    }

    public final void realUpdateTranslationY() {
        float fMax = this.mTranslationY;
        float f = this.mTranslationYForPanelAnim;
        if (f != 0.0f) {
            fMax = MathUtils.max(fMax, f);
        }
        float f2 = this.mTranslationYForLightOSCapsule;
        if (f2 != 0.0f) {
            fMax = MathUtils.max(fMax, f2);
        }
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = (NotificationStackScrollLayoutExtImpl) this.mExt;
        if (Math.abs(fMax - notificationStackScrollLayoutExtImpl.currentTranslationY) > 10.0f) {
            NotificationStackScrollLayout view = notificationStackScrollLayoutExtImpl.getView();
            if (view != null) {
                int childCount = view.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = view.getChildAt(i);
                    if (childAt instanceof ExpandableNotificationRow) {
                        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                        expandableNotificationRow.mRowEx.setTranslationY(fMax, expandableNotificationRow);
                    }
                }
            }
            notificationStackScrollLayoutExtImpl.currentTranslationY = fMax;
        }
        super.setTranslationY(fMax);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public final void removeHeadsUpHeightChangedListener(Runnable runnable) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public final void removeStackHeightChangedListener(Runnable runnable) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final void removeTransientView(View view) {
        NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
        if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
            notificationStackScrollLogger.removeTransientRow(((ExpandableNotificationRow) view).getLoggingKey());
        }
        super.removeTransientView(view);
        this.mExt.onRemoveTransientView(view);
    }

    public final void requestChildUpdateWithAnimation(Runnable runnable) {
        StringBuilder sb = new StringBuilder("[requestCustomAnimate]: mIsExpanded=");
        sb.append(this.mIsExpanded);
        sb.append(", mAnimationsEnabled=");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_NOTIFICATION, "StackScroller", sb, this.mAnimationsEnabled);
        if (this.mIsExpanded && this.mAnimationsEnabled) {
            runnable.run();
            this.mNeedsAnimation = true;
        }
        requestChildrenUpdate$1();
    }

    public final void requestChildrenAndTopPaddingUpdate() {
        if (!this.mChildrenUpdateRequested || SeparateModeHelper.INSTANCE.getSeparateMode()) {
            this.mNotificationPanelController.requestScrollerTopPaddingUpdate();
        }
        if (this.mChildrenUpdateRequested) {
            return;
        }
        getViewTreeObserver().addOnPreDrawListener(this.mChildrenUpdater);
        this.mChildrenUpdateRequested = true;
        invalidate();
    }

    public final void requestChildrenUpdate$1() {
        if (this.mChildrenUpdateRequested) {
            return;
        }
        getViewTreeObserver().addOnPreDrawListener(this.mChildrenUpdater);
        this.mChildrenUpdateRequested = true;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            cancelLongPress();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        Trace.instant(4096L, "NotificationStackScrollLayout#requestLayout");
        super.requestLayout();
    }

    public final void resetAllSwipeState() {
        List<ExpandableNotificationRow> attachedChildren;
        Trace.beginSection("NSSL.resetAllSwipeState()");
        NotificationSwipeHelper notificationSwipeHelper = this.mSwipeHelper;
        notificationSwipeHelper.resetSwipeStates(true);
        notificationSwipeHelper.mCallback.resetMagneticStates();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            this.mSwipeHelper.getSwipeHelperEx().resetChildView(childAt);
            this.mSwipeHelper.forceResetSwipeState(childAt);
            if ((childAt instanceof ExpandableNotificationRow) && (attachedChildren = ((ExpandableNotificationRow) childAt).getAttachedChildren()) != null) {
                Iterator<ExpandableNotificationRow> it = attachedChildren.iterator();
                while (it.hasNext()) {
                    this.mSwipeHelper.forceResetSwipeState(it.next());
                }
            }
        }
        updateContinuousShadowDrawing();
        Trace.endSection();
    }

    public final void resetEmptyShadeViewTextColor() {
        int color = ((ViewGroup) this).mContext.getColor(android.R.color.primary_text_holo_light);
        int color2 = ((ViewGroup) this).mContext.getColor(android.R.color.primary_text_inverse_when_activated_material);
        StackScrollerDecorView stackScrollerDecorView = this.mEmptyShadeView;
        if (stackScrollerDecorView != null) {
            if (stackScrollerDecorView instanceof EmptyShadeIconView) {
                ((EmptyShadeIconView) stackScrollerDecorView).setContentColor(color);
            } else if (stackScrollerDecorView instanceof EmptyShadeView) {
                ((EmptyShadeView) stackScrollerDecorView).setTextColors(color, color2);
            }
        }
    }

    public final void resetExposedMenuView$1() {
        ((OplusNotificationSectionsManagerEx) DependencyEx.sDependency.getDependency(OplusNotificationSectionsManagerEx.class)).resetMenuView(null);
        this.mSwipeHelper.resetExposedMenuView(true, true);
    }

    public final void resetScrollPosition() {
        this.mScroller.abortAnimation();
        setOwnScrollY(0);
        ((NotificationStackScrollLayoutExtImpl) this.mExt).resetSpringChain();
    }

    public final void runAfterAnimationFinished$1(Runnable runnable) {
        this.mAnimationFinishedRunnables.add(runnable);
    }

    public final void runAnimationFinishedRunnables$1() {
        ArrayList arrayList = new ArrayList(this.mAnimationFinishedRunnables);
        this.mAnimationFinishedRunnables.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ((NotificationStackScrollLayoutExtImpl) this.mExt).onCapsuleStateAnimFinished();
    }

    public final boolean scrollTo(View view) {
        ExpandableView expandableView = (ExpandableView) view;
        int positionInLinearLayout$1 = getPositionInLinearLayout$1(view);
        this.mExt.getClass();
        int iTargetScrollForView = this.mExt.targetScrollForView(this, expandableView, positionInLinearLayout$1);
        int intrinsicHeight = expandableView.getIntrinsicHeight() + positionInLinearLayout$1;
        if (getOwnScrollY() >= iTargetScrollForView && intrinsicHeight >= getOwnScrollY()) {
            return false;
        }
        this.mScroller.startScroll(((ViewGroup) this).mScrollX, getOwnScrollY(), 0, iTargetScrollForView - getOwnScrollY());
        this.mDontReportNextOverScroll = true;
        animateScroll();
        return true;
    }

    public final void scrollToTop() {
        if (this.mOwnScrollY <= 0 || this.mOnScrollToTop) {
            return;
        }
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mOwnScrollY, LogUtil.TAG_NOTIFICATION, "StackScroller", new StringBuilder("scrollToTop mOwnScrollY = "));
        this.mScroller.abortAnimation();
        this.mExt.setFlingState(false);
        boolean zIsOverBorder = ((NotificationStackScrollLayoutExtImpl) this.mExt).isOverBorder(this.mOwnScrollY);
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = this.mExt;
        if (zIsOverBorder) {
            ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt).startRebound();
        } else {
            ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt).resetSpringChain();
        }
        OplusSpringOverScroller oplusSpringOverScroller = this.mScroller;
        int i = ((ViewGroup) this).mScrollX;
        int i2 = this.mOwnScrollY;
        oplusSpringOverScroller.startScroll(i, i2, 0, -i2);
        animateScroll();
        this.mOnScrollToTop = true;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setAccessibilityScrollEventConsumer(@Nullable Consumer<AccessibilityScrollEvent> consumer) {
        this.mScrollViewFields.setAccessibilityScrollEventConsumer(consumer);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (Trace.isEnabled()) {
            Trace.setCounter(TrackGroupUtils.trackGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "NSSLResultingAlpha"), (int) (f * 100.0f));
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setAlphaForLockscreenFadeIn(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setAnimExpandBecauseOfUserSlide(boolean z) {
        this.mAnimExpandBecauseOfUserSlid = z;
    }

    public void setAnimationRunning(boolean z) {
        if (z != this.mAnimationRunning) {
            if (z) {
                getViewTreeObserver().addOnPreDrawListener(this.mRunningAnimationUpdater);
            } else {
                getViewTreeObserver().removeOnPreDrawListener(this.mRunningAnimationUpdater);
            }
            this.mAnimationRunning = z;
            updateContinuousShadowDrawing();
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setAnimationsEnabled(boolean z) {
        this.mAnimationsEnabled = z;
        updateNotificationAnimationStates();
        if (z) {
            return;
        }
        this.mSwipedOutViews.clear();
        this.mChildrenToRemoveAnimated.clear();
        clearTemporaryViewsInGroup(this, "setAnimationsEnabled");
    }

    public void setApplyHunTranslation(boolean z) {
        this.mAmbientState.setApplyHunTranslation(z);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setBlurRadius(float f) {
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = this.mExt;
        if (notificationStackScrollLayoutExt != null) {
            notificationStackScrollLayoutExt.getClass();
            return;
        }
        if (this.mBlurRadius != f) {
            this.mBlurRadius = f;
            if (f > 0.0f) {
                this.mBlurEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP);
            } else {
                this.mBlurEffect = null;
            }
            invalidate();
        }
    }

    public void setCheckForLeaveBehind(boolean z) {
        this.mCheckForLeavebehind = z;
    }

    public void setChildTransferInProgress(boolean z) {
        Assert.isMainThread();
        this.mChildTransferInProgress = z;
    }

    public void setClearAllAnimationListener(ClearAllAnimationListener clearAllAnimationListener) {
        this.mClearAllAnimationListener = clearAllAnimationListener;
    }

    public void setClearAllFinishedWhilePanelExpandedRunnable(Runnable runnable) {
        this.mClearAllFinishedWhilePanelExpandedRunnable = runnable;
    }

    @VisibleForTesting
    public void setClearAllInProgress(boolean z) {
        this.mClearAllInProgress = z;
        this.mAmbientState.setClearAllInProgress(z);
        this.mController.getNotificationRoundnessManager().setClearAllInProgress(z);
    }

    public void setClearAllListener(ClearAllListener clearAllListener) {
        this.mClearAllListener = clearAllListener;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setClippingShape(@Nullable ShadeScrimShape shadeScrimShape) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setController(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        this.mController = notificationStackScrollLayoutController;
        notificationStackScrollLayoutController.getNotificationRoundnessManager().setAnimatedChildren(this.mChildrenToAddAnimated);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setCurrentGestureExpandingNotificationConsumer(@Nullable Consumer<Boolean> consumer) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setCurrentGestureInGutsConsumer(@Nullable Consumer<Boolean> consumer) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setCurrentSceneLockscreen(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setDozeAmount(float f) {
        this.mAmbientState.setDozeAmount(f);
        updateStackPosition(false);
        requestChildrenUpdate$1();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setDozing(boolean z) {
        AmbientState ambientState = this.mAmbientState;
        if (ambientState.mDozing == z) {
            return;
        }
        ambientState.setDozing(z);
        requestChildrenUpdate$1();
        notifyHeightChangeListener(this.mShelf, false);
    }

    public void setEmptyShadeView(StackScrollerDecorView stackScrollerDecorView) {
        int iIndexOfChild;
        StackScrollerDecorView stackScrollerDecorView2 = this.mEmptyShadeView;
        if (stackScrollerDecorView2 != null) {
            iIndexOfChild = indexOfChild(stackScrollerDecorView2);
            removeView(this.mEmptyShadeView);
        } else {
            iIndexOfChild = -1;
        }
        this.mEmptyShadeView = stackScrollerDecorView;
        addView(stackScrollerDecorView, iIndexOfChild);
        StackScrollerDecorView stackScrollerDecorView3 = this.mEmptyShadeView;
        if (stackScrollerDecorView3 instanceof EmptyShadeView) {
            this.mExt.setEmptyShadeView((EmptyShadeView) stackScrollerDecorView3);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setExpandFraction(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setExpandedHeight(float r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.setExpandedHeight(float):void");
    }

    public void setExpandingEnabled(boolean z) {
        this.mExpandHelper.setEnabled(z);
    }

    public void setExpandingNotification(ExpandableNotificationRow expandableNotificationRow) {
        ExpandableNotificationRow expandableNotificationRow2 = this.mExpandingNotificationRow;
        if (expandableNotificationRow2 != null && expandableNotificationRow == null) {
            expandableNotificationRow2.setExpandingClipPath(null);
            ExpandableNotificationRow notificationParent = this.mExpandingNotificationRow.getNotificationParent();
            if (notificationParent != null) {
                notificationParent.setExpandingClipPath(null);
            }
        }
        this.mExpandingNotificationRow = expandableNotificationRow;
    }

    public void setExpandingVelocity(float f) {
        this.mAmbientState.setExpandingVelocity(f);
    }

    public void setExtraTopInsetForFullShadeTransition(float f) {
        updateStackPosition(false);
        requestChildrenUpdate$1();
    }

    public void setFinishScrollingCallback(Runnable runnable) {
        this.mFinishScrollingCallback = runnable;
    }

    public void setFooterView(@NonNull FooterView footerView) {
        int iIndexOfChild;
        FooterView footerView2 = this.mFooterView;
        if (footerView2 != null) {
            iIndexOfChild = indexOfChild(footerView2);
            removeView(this.mFooterView);
        } else {
            iIndexOfChild = -1;
        }
        this.mFooterView = footerView;
        addView(footerView, iIndexOfChild);
    }

    public void setFractionToShade(float f) {
        this.mAmbientState.setFractionToShade(f);
        updateContentHeight();
        requestChildrenUpdate$1();
    }

    public void setHeadsUpAnimatingAway(boolean z) {
        if (NotificationExtFlag.OPLUS_HEADSUP) {
            return;
        }
        if (this.mHeadsUpAnimatingAway != z) {
            this.mHeadsUpAnimatingAway = z;
            Consumer consumer = this.mHeadsUpAnimatingAwayListener;
            if (consumer != null) {
                consumer.accept(Boolean.valueOf(z));
            }
        }
        updateClipping$1();
    }

    public void setHeadsUpAnimatingAwayListener(Consumer<Boolean> consumer) {
        this.mHeadsUpAnimatingAwayListener = consumer;
    }

    public void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController) {
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setHeadsUpBottom(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setHeadsUpGoingAwayAnimationsAllowed(boolean z) {
        this.mHeadsUpGoingAwayAnimationsAllowed = z;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setHeadsUpTop(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setHighPriorityBeforeSpeedBump(boolean z) {
        this.mHighPriorityBeforeSpeedBump = z;
    }

    public void setInHeadsUpPinnedMode(boolean z) {
        this.mInHeadsUpPinnedMode = z;
        updateClipping$1();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setInteractive(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setIntrinsicPadding(int i) {
        this.mIntrinsicPadding = i;
    }

    @VisibleForTesting
    public void setIsBeingDragged(boolean z) {
        this.mIsBeingDragged = z;
        if (z) {
            requestDisallowInterceptTouchEvent(true);
            cancelLongPress();
            resetExposedMenuView$1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0140 A[Catch: all -> 0x0133, Exception -> 0x0136, AndroidRuntimeException -> 0x0138, TryCatch #2 {Exception -> 0x0136, blocks: (B:69:0x011f, B:71:0x0123, B:73:0x012c, B:82:0x013a, B:83:0x0140, B:85:0x0144, B:87:0x014d, B:88:0x0153, B:90:0x0157, B:92:0x015d), top: B:112:0x011f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0153 A[Catch: all -> 0x0133, Exception -> 0x0136, AndroidRuntimeException -> 0x0138, TryCatch #2 {Exception -> 0x0136, blocks: (B:69:0x011f, B:71:0x0123, B:73:0x012c, B:82:0x013a, B:83:0x0140, B:85:0x0144, B:87:0x014d, B:88:0x0153, B:90:0x0157, B:92:0x015d), top: B:112:0x011f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0163  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setIsExpanded(boolean r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.setIsExpanded(boolean):void");
    }

    @VisibleForTesting
    public void setIsExpandingNotification(boolean z) {
        this.mExpandingNotification = z;
        if (this.mExpandedInThisMotion) {
            return;
        }
        this.mMaxScrollAfterExpand = getOwnScrollY();
        this.mExpandedInThisMotion = true;
    }

    public void setIsFullWidth(boolean z) {
        this.mAmbientState.setSmallScreen(z);
    }

    public void setKeyguardBottomPadding(float f) {
    }

    public void setKeyguardBypassEnabled(boolean z) {
        this.mKeyguardBypassEnabled = z;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setLStoShadeProgress(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setLogger(NotificationStackScrollLogger notificationStackScrollLogger) {
        this.mLogger = notificationStackScrollLogger;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setMaxAlpha(float f) {
        this.mController.setMaxAlphaFromView(f);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setMaxDisplayedNotifications(int i) {
        if (this.mMaxDisplayedNotifications != i) {
            NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
            if (notificationStackScrollLogger != null) {
                notificationStackScrollLogger.setMaxDisplayedNotifications(i);
            }
            this.mMaxDisplayedNotifications = i;
            updateContentHeight();
            notifyHeightChangeListener(this.mShelf, false);
        }
    }

    public void setMaxTopPadding(int i) {
        this.mMaxTopPadding = i;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setNegativeClippingShape(@Nullable ShadeScrimShape shadeScrimShape) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setNotificationLocationsChangedListener(@Nullable OnNotificationLocationsChangedListener onNotificationLocationsChangedListener) {
        this.mLocationsChangedListener = onNotificationLocationsChangedListener;
    }

    public void setNotificationPanelController(NotificationPanelViewController notificationPanelViewController) {
        this.mNotificationPanelController = notificationPanelViewController;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setOccluded(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setOnEmptySpaceClickListener(OnEmptySpaceClickListener onEmptySpaceClickListener) {
        this.mOnEmptySpaceClickListener = onEmptySpaceClickListener;
    }

    public void setOnHeightChangedListener(ExpandableView.OnHeightChangedListener onHeightChangedListener) {
        this.mOnHeightChangedListener = onHeightChangedListener;
    }

    public void setOnHeightChangedRunnable(Runnable runnable) {
        this.mOnHeightChangedRunnable = runnable;
    }

    public void setOnKeyguardTopLevelNotificationRemovedRunnable(Runnable runnable) {
        this.mOnKeyguardTopLevelNotificationRemovedRunnable = runnable;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setOnLockscreen(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setOnPulseHeightChangedListener(Runnable runnable) {
        this.mAmbientState.setOnPulseHeightChangedListener(runnable);
    }

    public void setOnScrollListener(Consumer<Integer> consumer) {
        this.mScrollListener = consumer;
    }

    public void setOnStackYChanged(Consumer<Boolean> consumer) {
        this.mOnStackYChanged = consumer;
    }

    public void setOplusDispatchDrawHook(@Nullable OplusDispatchDrawHook oplusDispatchDrawHook) {
        this.mOplusDispatchDrawHook = oplusDispatchDrawHook;
    }

    public void setOverExpansion(float f) {
        this.mAmbientState.setOverExpansion(f);
        setRoundingClippingYTranslation(this.mShouldUseSplitNotificationShade ? (int) f : 0);
        updateStackPosition(false);
        requestChildrenUpdate$1();
    }

    public final void setOverScrollAmount(boolean z, boolean z2, float f, boolean z3, boolean z4) {
        if (z3) {
            StackStateAnimator stackStateAnimator = this.mStateAnimator;
            ValueAnimator valueAnimator = z ? stackStateAnimator.mTopOverScrollAnimator : stackStateAnimator.mBottomOverScrollAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        float fMax = Math.max(0.0f, f);
        if (!z2) {
            float rubberBandFactor = fMax / getRubberBandFactor(z);
            if (z) {
                this.mOverScrolledTopPixels = rubberBandFactor;
            } else {
                this.mOverScrolledBottomPixels = rubberBandFactor;
            }
            AmbientState ambientState = this.mAmbientState;
            if (z) {
                ambientState.mOverScrollTopAmount = fMax;
            } else {
                ambientState.mOverScrollBottomAmount = fMax;
            }
            if (z) {
                notifyOverscrollTopListener(fMax, z4);
            }
            updateStackPosition(false);
            requestChildrenUpdate$1();
            return;
        }
        StackStateAnimator stackStateAnimator2 = this.mStateAnimator;
        float currentOverScrollAmount = stackStateAnimator2.mHostLayout.getCurrentOverScrollAmount(z);
        if (fMax == currentOverScrollAmount) {
            return;
        }
        ValueAnimator valueAnimator2 = z ? stackStateAnimator2.mTopOverScrollAnimator : stackStateAnimator2.mBottomOverScrollAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(currentOverScrollAmount, fMax);
        valueAnimatorOfFloat.setDuration(360L);
        StackStateAnimator.AnonymousClass5 anonymousClass5 = new StackStateAnimator.AnonymousClass5();
        anonymousClass5.this$0 = stackStateAnimator2;
        anonymousClass5.val$onTop = z;
        anonymousClass5.val$isRubberbanded = z4;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass5);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfFloat.addListener(stackStateAnimator2.new AnonymousClass2(z));
        valueAnimatorOfFloat.start();
        if (z) {
            stackStateAnimator2.mTopOverScrollAnimator = valueAnimatorOfFloat;
        } else {
            stackStateAnimator2.mBottomOverScrollAnimator = valueAnimatorOfFloat;
        }
    }

    public final void setOverScrolledPixels(float f, boolean z) {
        float rubberBandFactor = getRubberBandFactor(z);
        if (z && rubberBandFactor != 1.0f && LogUtil.getNormalDebug()) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("setOverScrolledPixels: rubberBandFactor = ", rubberBandFactor, ", numPixels = ", f, ", mExpandedInThisMotion = ");
            sbM.append(this.mExpandedInThisMotion);
            sbM.append(", mIsExpansionChanging = ");
            sbM.append(this.mIsExpansionChanging);
            sbM.append(", mPanelTracking = ");
            sbM.append(this.mPanelTracking);
            sbM.append(", mScrolledToTopOnFirstDown = ");
            sbM.append(this.mScrolledToTopOnFirstDown);
            sbM.append(", mShouldUseSplitNotificationShade = ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NOTIFICATION, "StackScroller", sbM, this.mShouldUseSplitNotificationShade);
        }
        setOverScrollAmount(f * rubberBandFactor, z, false, true);
    }

    public void setOverscrollTopChangedListener(OnOverscrollTopChangedListener onOverscrollTopChangedListener) {
        this.mOverscrollTopChangedListener = onOverscrollTopChangedListener;
    }

    public final void setOwnScrollY(int i, boolean z) {
        AmbientState ambientState = this.mAmbientState;
        if (ambientState.mIsClosing || ambientState.mClearAllInProgress || i == getOwnScrollY()) {
            return;
        }
        int i2 = ((ViewGroup) this).mScrollX;
        onScrollChanged(i2, i, i2, getOwnScrollY());
        this.mOwnScrollY = i;
        if (LogUtil.getNormalDebug()) {
            NotificationStackScrollLayout$$ExternalSyntheticLambda8 notificationStackScrollLayout$$ExternalSyntheticLambda8 = new NotificationStackScrollLayout$$ExternalSyntheticLambda8();
            notificationStackScrollLayout$$ExternalSyntheticLambda8.f$0 = this;
            VarHandle.storeStoreFence();
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "StackScroller", notificationStackScrollLayout$$ExternalSyntheticLambda8);
        }
        this.mExt.setOwnScrollY(getOwnScrollY());
        this.mAmbientState.setScrollY(getOwnScrollY());
        Consumer consumer = this.mScrollListener;
        if (consumer != null) {
            consumer.accept(Integer.valueOf(getOwnScrollY()));
        }
        updateForwardAndBackwardScrollability();
        requestChildrenUpdate$1();
        updateStackPosition(z);
    }

    public void setPanelFlinging(boolean z) {
        this.mAmbientState.setFlinging(z);
        if (z) {
            return;
        }
        updateStackPosition(false);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setPlaceholderAlpha(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public float setPulseHeight(float f) {
        float fMax;
        this.mAmbientState.setPulseHeight(f);
        if (this.mKeyguardBypassEnabled) {
            notifyAppearChangedListeners();
            fMax = Math.max(0.0f, f - getIntrinsicPadding());
        } else {
            fMax = Math.max(0.0f, f - this.mAmbientState.getInnerHeight(true));
        }
        requestChildrenUpdate$1();
        return fMax;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setQsExpandFraction(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setQsExpansionFraction(float f) {
        this.mQsExpansionFraction = f;
        updateUseRoundedRectClipping();
        if (getOwnScrollY() > 0) {
            setOwnScrollY((int) MathUtils.lerp(getOwnScrollY(), 0, getQsExpansionFraction()));
        }
    }

    public void setQsFullScreen(boolean z) {
        if (z == this.mQsFullScreen) {
            return;
        }
        this.mQsFullScreen = z;
        updateAlgorithmLayoutMinHeight();
        boolean z2 = !this.mQsFullScreen && getScrollRange() > 0;
        if (z2 != this.mScrollable) {
            this.mScrollable = z2;
            setFocusable(z2);
            updateForwardAndBackwardScrollability();
        }
    }

    public void setQsHeaderBoundsProvider(QSHeaderBoundsProvider qSHeaderBoundsProvider) {
        this.mQSHeaderBoundsProvider = qSHeaderBoundsProvider;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setRemoteInputRowBottomBoundConsumer(@Nullable Consumer<Float> consumer) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setResetUserExpandedStatesRunnable(Runnable runnable) {
        this.mResetUserExpandedStatesRunnable = runnable;
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setScrollState(@NonNull ShadeScrollState shadeScrollState) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setScrollingEnabled(boolean z) {
        this.mScrollingEnabled = z;
    }

    public void setShadeController(ShadeController shadeController) {
        this.mShadeController = shadeController;
    }

    public void setShelf(NotificationShelf notificationShelf) {
        int iIndexOfChild;
        NotificationShelf notificationShelf2 = this.mShelf;
        if (notificationShelf2 != null) {
            iIndexOfChild = indexOfChild(notificationShelf2);
            removeView(this.mShelf);
        } else {
            iIndexOfChild = -1;
        }
        this.mShelf = notificationShelf;
        addView(notificationShelf, iIndexOfChild);
        this.mAmbientState.setShelf(this.mShelf);
        this.mStateAnimator.setShelf(this.mShelf);
        AmbientState ambientState = this.mAmbientState;
        NotificationRoundnessManager notificationRoundnessManager = this.mController.getNotificationRoundnessManager();
        notificationShelf.mAmbientState = ambientState;
        notificationShelf.mHostLayout = this;
        notificationShelf.mRoundnessManager = notificationRoundnessManager;
    }

    public void setShouldShowShelfOnly(boolean z) {
        this.mShouldShowShelfOnly = z;
        updateAlgorithmLayoutMinHeight();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setShowingStackOnLockscreen(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setSplitShade(boolean z) {
        this.mShouldUseSplitNotificationShade = z;
        this.mShouldSkipTopPaddingAnimationAfterFold = true;
        this.mAmbientState.setUseSplitShade(z);
        updateDismissBehavior();
        updateUseRoundedRectClipping();
        requestLayout();
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setStackScrollTop(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setStackStateLogger(StackStateLogger stackStateLogger) {
        this.mStateAnimator.setLogger(stackStateLogger);
    }

    @VisibleForTesting
    public void setStatusBarState(int i) {
        boolean z = this.mStatusBarState != i;
        this.mStatusBarState = i;
        this.mAmbientState.setStatusBarState(i);
        this.mShelf.setOnKeyguard(i == 1);
        this.mSpeedBumpIndexDirty = true;
        updateDismissBehavior();
        if (z) {
            this.mExt.setStatusBarState(i);
        }
        this.mNotificationRowShowAnimationEx.onStatusBarStateChanged(this, i);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public void setSyntheticScrollConsumer(@Nullable Consumer<Float> consumer) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setTopHeadsUpRow(@Nullable ExpandableNotificationRow expandableNotificationRow) {
        this.mTopHeadsUpRow = expandableNotificationRow;
        Iterator<Object> it = this.mHeadsUpHeightChangedListeners.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public void setTouchHandler(NotificationStackScrollLayoutController.TouchHandler touchHandler) {
        this.mTouchHandler = touchHandler;
    }

    public void setTrackingHeadsUp(ExpandableNotificationRow expandableNotificationRow) {
        this.mAmbientState.setTrackedHeadsUpRow(expandableNotificationRow);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        this.mTranslationY = f;
        realUpdateTranslationY();
    }

    public void setTranslationYForLightOSCapsule(float f) {
        this.mTranslationYForLightOSCapsule = f;
        realUpdateTranslationY();
    }

    public void setTranslationYForPanelAnim(float f) {
        this.mTranslationYForPanelAnim = f;
        realUpdateTranslationY();
    }

    public void setWillExpand(boolean z) {
        this.mWillExpand = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final boolean shouldFilter() {
        return (this.mShouldUseSplitNotificationShade || this.mQsFullScreen || onKeyguard()) ? false : true;
    }

    @VisibleForTesting
    public boolean shouldRefuseTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x012a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startAnimationToState$1() {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.startAnimationToState$1():void");
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public final void suppressHeightUpdates(NotificationScrollViewModel.HeightSuppressionState heightSuppressionState) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final void tryAddPreDrawBeforeNssl(Runnable runnable) {
        if (!this.mChildrenUpdateRequested) {
            runnable.run();
            return;
        }
        try {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "StackScroller", "tryAddPreDrawBeforeNssl:capsule show from stack");
            }
            getViewTreeObserver().removeOnPreDrawListener(this.mChildrenUpdater);
            runnable.run();
            getViewTreeObserver().addOnPreDrawListener(this.mChildrenUpdater);
        } catch (Throwable th) {
            getViewTreeObserver().addOnPreDrawListener(this.mChildrenUpdater);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryFlingScrollClamp(int r19) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.tryFlingScrollClamp(int):void");
    }

    public final void tryResetOverscrollTop() {
        if (getCurrentOverScrollAmount(true) == 0.0f && this.mExpandedInThisMotion && ((NotificationStackScrollLayoutExtImpl) this.mExt).mStackScrollerOverScrolling) {
            setOverScrollAmount(0.0f, true, false, true);
        }
    }

    public final void updateAlgorithmHeightAndPadding() {
        this.mAmbientState.setLayoutHeight(getLayoutHeight());
        this.mAmbientState.setLayoutMaxHeight(this.mMaxLayoutHeight);
        updateAlgorithmLayoutMinHeight();
    }

    public final void updateAlgorithmLayoutMinHeight() {
        this.mAmbientState.setLayoutMinHeight((this.mQsFullScreen || isHeadsUpTransition()) ? getLayoutMinHeightInternal() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:246:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0a76  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateChildren$1() {
        /*
            Method dump skipped, instructions count: 2772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.updateChildren$1():void");
    }

    public final void updateClipping$1() {
        boolean z = (this.mRequestedClipBounds == null || this.mInHeadsUpPinnedMode || this.mHeadsUpAnimatingAway) ? false : true;
        if (this.mIsClipped != z) {
            this.mIsClipped = z;
        }
        if (this.mAmbientState.isHiddenAtAll() && !((NotificationStackScrollLayoutExtImpl) this.mExt).isPanoramicAodShow()) {
            invalidateOutline();
            if (this.mAmbientState.isFullyHidden()) {
                setClipBounds(null);
            }
        } else if (z) {
            setClipBounds(this.mRequestedClipBounds);
        } else {
            setClipBounds(null);
        }
        setClipToOutline(false);
    }

    public final void updateContentHeight() {
        float f = this.mIntrinsicContentHeight;
        int i = this.mContentHeight;
        float scrimTopPaddingOrZero = ((int) getScrimTopPaddingOrZero()) + ((int) this.mNotificationStackSizeCalculator.computeHeight(this, this.mMaxDisplayedNotifications, this.mShelf != null ? r3.getIntrinsicHeight() : 0, "updateContentHeight"));
        setIntrinsicContentHeight(scrimTopPaddingOrZero);
        this.mExt.getClass();
        setContentHeight(((NotificationStackScrollLayoutExtImpl) this.mExt).calcNsslContentHeight(getTopPadding(), getIntrinsicPadding(), scrimTopPaddingOrZero, this.mBottomPadding));
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = this.mExt;
        float f2 = this.mIntrinsicContentHeight;
        int i2 = this.mContentHeight;
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = (NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt;
        notificationStackScrollLayoutExtImpl.getClass();
        if (f != f2 || i != i2) {
            notificationStackScrollLayoutExtImpl.isContentHeightChanged = true;
        }
        boolean z = !this.mQsFullScreen && getScrollRange() > 0;
        if (z != this.mScrollable) {
            this.mScrollable = z;
            setFocusable(z);
            updateForwardAndBackwardScrollability();
        }
        clampScrollPosition();
        updateStackPosition(false);
        this.mAmbientState.setContentHeight(getContentHeight());
    }

    public final void updateContinuousShadowDrawing() {
        boolean z = this.mAnimationRunning || this.mSwipeHelper.mIsSwiping;
        if (z != this.mContinuousShadowUpdate) {
            if (z) {
                getViewTreeObserver().addOnPreDrawListener(this.mShadowUpdater);
            } else {
                getViewTreeObserver().removeOnPreDrawListener(this.mShadowUpdater);
            }
            this.mContinuousShadowUpdate = z;
        }
    }

    public final void updateDecorViews() {
        int color = ((ViewGroup) this).mContext.getColor(android.R.color.primary_text_holo_light);
        int color2 = ((ViewGroup) this).mContext.getColor(android.R.color.primary_text_inverse_when_activated_material);
        ColorUpdateLogger colorUpdateLogger = ColorUpdateLogger.getInstance();
        if (colorUpdateLogger != null) {
            colorUpdateLogger.logEvent("NSSL.updateDecorViews()", "onSurface=" + ColorUtilKt.hexColorString(Integer.valueOf(color)) + " onSurfaceVariant=" + ColorUtilKt.hexColorString(Integer.valueOf(color2)));
        }
        NotificationSectionsManager notificationSectionsManager = this.mSectionsManager;
        SectionHeaderView peopleHeaderView = notificationSectionsManager.getPeopleHeaderView();
        if (peopleHeaderView != null) {
            peopleHeaderView.setForegroundColors(color2);
        }
        SectionHeaderView silentHeaderView = notificationSectionsManager.getSilentHeaderView();
        if (silentHeaderView != null) {
            silentHeaderView.setForegroundColors(color2);
        }
        SectionHeaderView alertingHeaderView = notificationSectionsManager.getAlertingHeaderView();
        if (alertingHeaderView != null) {
            alertingHeaderView.setForegroundColors(color2);
        }
        FooterView footerView = this.mFooterView;
        if (footerView != null) {
            this.mExt.updateColors(footerView);
        }
        StackScrollerDecorView stackScrollerDecorView = this.mEmptyShadeView;
        if (stackScrollerDecorView != null) {
            ((EmptyShadeView) stackScrollerDecorView).setTextColors(color, color2);
        }
    }

    public final void updateDismissBehavior() {
        if (this.mDismissUsingRowTranslationX) {
            this.mDismissUsingRowTranslationX = false;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) childAt).setDismissUsingRowTranslationX(false, false);
                }
                this.mExt.setChildDismissUsingRowTranslationX(childAt, this.mDismissUsingRowTranslationX, this.mSectionsManager);
            }
        }
    }

    @VisibleForTesting
    public void updateExpandedHeight(float f) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final void updateFirstAndLastBackgroundViews() {
        ExpandableView lastChildWithBackground = getLastChildWithBackground();
        this.mSectionsManager.updateFirstAndLastViewsForAllSections(getChildrenWithBackground());
        this.mAmbientState.setLastVisibleBackgroundChild(lastChildWithBackground);
        invalidate();
    }

    public final void updateForcedScroll() {
        View view = this.mForcedScroll;
        if (view != null && (!view.hasFocus() || !this.mForcedScroll.isAttachedToWindow())) {
            this.mForcedScroll = null;
        }
        View view2 = this.mForcedScroll;
        if (view2 != null) {
            ExpandableView expandableView = (ExpandableView) view2;
            int positionInLinearLayout$1 = getPositionInLinearLayout$1(expandableView);
            this.mExt.getClass();
            int iTargetScrollForView = this.mExt.targetScrollForView(this, expandableView, positionInLinearLayout$1);
            int intrinsicHeight = expandableView.getIntrinsicHeight() + positionInLinearLayout$1;
            int iMax = Math.max(0, Math.min(iTargetScrollForView, getScrollRange()));
            if (getOwnScrollY() < iMax || intrinsicHeight < getOwnScrollY()) {
                setOwnScrollY(iMax);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateForwardAndBackwardScrollability() {
        /*
            r5 = this;
            boolean r0 = r5.mScrollable
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L17
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$8 r0 = r5.mScrollAdapter
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r0.this$0
            int r3 = r0.getOwnScrollY()
            int r0 = r0.getScrollRange()
            if (r3 < r0) goto L15
            goto L17
        L15:
            r0 = r2
            goto L18
        L17:
            r0 = r1
        L18:
            boolean r3 = r5.mScrollable
            if (r3 == 0) goto L26
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$8 r3 = r5.mScrollAdapter
            boolean r3 = r3.isScrolledToTop()
            if (r3 != 0) goto L26
            r3 = r2
            goto L27
        L26:
            r3 = r1
        L27:
            boolean r4 = r5.mForwardScrollable
            if (r0 != r4) goto L2f
            boolean r4 = r5.mBackwardScrollable
            if (r3 == r4) goto L30
        L2f:
            r1 = r2
        L30:
            r5.mForwardScrollable = r0
            r5.mBackwardScrollable = r3
            if (r1 == 0) goto L3b
            r0 = 2048(0x800, float:2.87E-42)
            r5.sendAccessibilityEvent(r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.updateForwardAndBackwardScrollability():void");
    }

    public final void updateImeInset$1(WindowInsets windowInsets) {
        if (this.mForcedScroll == null && windowInsets.getInsets(WindowInsets.Type.ime()).bottom > this.mImeInset) {
            this.mForcedScroll = this.mExt.getFocusedRemoteInputRow(this);
        }
        this.mImeInset = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        FooterView footerView = this.mFooterView;
        if (footerView != null && footerView.getViewState() != null) {
            ((FooterView.FooterViewState) this.mFooterView.getViewState()).resetY |= this.mImeInset > 0;
        }
        if (this.mForcedScroll != null) {
            updateForcedScroll();
        }
        int scrollRange = getScrollRange();
        if (getOwnScrollY() > scrollRange) {
            setOwnScrollY(scrollRange);
        }
    }

    @VisibleForTesting
    public void updateInterpolatedStackHeight(float f, float f2) {
        NotificationPanelViewControllerEx ext;
        NotificationStackScrollLayoutExtImpl notificationStackScrollLayoutExtImpl = (NotificationStackScrollLayoutExtImpl) this.mExt;
        NotificationStackScrollLayout view = notificationStackScrollLayoutExtImpl.getView();
        if (view == null) {
            NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) notificationStackScrollLayoutExtImpl.getView();
            if (notificationStackScrollLayout != null) {
                notificationStackScrollLayout.mAmbientState.setInterpolatedStackHeight(MathUtils.lerp(0.3f * f, f, f2));
                return;
            }
            return;
        }
        NotificationPanelViewController notificationPanelController = view.getNotificationPanelController();
        if (notificationPanelController != null && (ext = notificationPanelController.getExt()) != null && ext.canScaleFadePanelAtExpandFraction(f2)) {
            view.mAmbientState.setInterpolatedStackHeight(f);
            return;
        }
        NotificationStackScrollLayout notificationStackScrollLayout2 = (NotificationStackScrollLayout) notificationStackScrollLayoutExtImpl.getView();
        if (notificationStackScrollLayout2 != null) {
            notificationStackScrollLayout2.mAmbientState.setInterpolatedStackHeight(MathUtils.lerp(0.3f * f, f, f2));
        }
    }

    @VisibleForTesting
    public void updateIntrinsicStackHeight() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final void updateNotificationAnimationStates() {
        boolean z = this.mAnimationsEnabled || this.mPulsing;
        this.mShelf.setAnimationsEnabled(z);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            z &= this.mIsExpanded || isPinnedHeadsUp(childAt);
            if (childAt instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) childAt).setAnimationRunning(z);
            }
        }
    }

    public final void updateOwnTranslationZ() {
        ExpandableView firstChildNotGoneInternal;
        setTranslationZ((this.mKeyguardBypassEnabled && this.mAmbientState.isHiddenAtAll() && (firstChildNotGoneInternal = getFirstChildNotGoneInternal()) != null && firstChildNotGoneInternal.showingPulsing()) ? firstChildNotGoneInternal.getTranslationZ() : 0.0f);
    }

    public final void updateRoundedClipPath() {
        this.mRoundedClipPath.reset();
        Path path = this.mRoundedClipPath;
        float f = this.mRoundedRectClippingLeft;
        int i = this.mRoundedRectClippingTop;
        int i2 = this.mRoundedRectClippingYTranslation;
        path.addRoundRect(f, i + i2, this.mRoundedRectClippingRight, this.mRoundedRectClippingBottom + i2, this.mRoundedClipCornerRadii, Path.Direction.CW);
        if (this.mShouldUseRoundedRectClipping) {
            invalidate();
        }
    }

    @VisibleForTesting
    public void updateSplitNotificationShade() {
        boolean zShouldUseSplitNotificationShade = this.mSplitShadeStateController.shouldUseSplitNotificationShade(getResources());
        if (zShouldUseSplitNotificationShade != this.mShouldUseSplitNotificationShade) {
            setSplitShade(zShouldUseSplitNotificationShade);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    public final void updateStackBounds(YSpace ySpace) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @VisibleForTesting
    public float updateStackEndHeight() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateStackEndHeightAndStackHeight(float r8) {
        /*
            r7 = this;
            com.android.systemui.statusbar.notification.stack.AmbientState r0 = r7.mAmbientState
            float r0 = r0.getInterpolatedStackHeight()
            float r1 = r7.getQsExpansionFraction()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L46
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt r1 = r7.mExt
            r1.getClass()
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt r1 = r7.mExt
            com.android.systemui.statusbar.notification.stack.AmbientState r3 = r7.mAmbientState
            boolean r1 = r1.shouldSkipHeightUpdate(r3)
            if (r1 != 0) goto L46
            int r1 = r7.getHeight()
            float r1 = (float) r1
            int r3 = r7.getEmptyBottomMarginInternal()
            float r3 = (float) r3
            int r4 = r7.getTopPadding()
            float r4 = (float) r4
            int r5 = r7.mMaxDisplayedNotifications
            r6 = -1
            if (r5 == r6) goto L37
            float r1 = r7.getIntrinsicContentHeight()
            goto L3d
        L37:
            float r1 = r1 - r3
            float r1 = r1 - r4
            float r1 = java.lang.Math.max(r2, r1)
        L3d:
            com.android.systemui.statusbar.notification.stack.AmbientState r2 = r7.mAmbientState
            r2.setStackEndHeight(r1)
            r7.updateInterpolatedStackHeight(r1, r8)
            goto L4f
        L46:
            com.android.systemui.statusbar.notification.stack.AmbientState r1 = r7.mAmbientState
            float r1 = r1.getStackEndHeight()
            r7.updateInterpolatedStackHeight(r1, r8)
        L4f:
            com.android.systemui.statusbar.notification.stack.AmbientState r8 = r7.mAmbientState
            float r8 = r8.getInterpolatedStackHeight()
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 == 0) goto L5c
            r7.requestChildrenUpdate$1()
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.updateStackEndHeightAndStackHeight(float):void");
    }

    public final void updateStackPosition(boolean z) {
        NotificationPanelViewController notificationPanelController;
        NotificationPanelViewControllerEx ext;
        float currentOverScrollAmount = this.mShouldUseSplitNotificationShade ? getCurrentOverScrollAmount(true) : 0.0f;
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt = this.mExt;
        float topPadding = getTopPadding();
        float overExpansion = this.mAmbientState.getOverExpansion();
        boolean zCanScaleFadePanelAtExpandFraction = false;
        float currentOverScrollAmount2 = getCurrentOverScrollAmount(false);
        ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt).getClass();
        float f = ((topPadding + overExpansion) + currentOverScrollAmount) - currentOverScrollAmount2;
        float expansionFraction = this.mAmbientState.getExpansionFraction();
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mAmbientState.mStatusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager != null && statusBarKeyguardViewManager.mPrimaryBouncerInteractor.isInTransit() && getQsExpansionFraction() > 0.0f) {
            expansionFraction = BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(expansionFraction);
        }
        NotificationStackScrollLayoutExt notificationStackScrollLayoutExt2 = this.mExt;
        float stackTranslation = getStackTranslation();
        int i = this.mStatusBarState;
        NotificationStackScrollLayout view = ((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayoutExt2).getView();
        if (view != null && (notificationPanelController = view.getNotificationPanelController()) != null && (ext = notificationPanelController.getExt()) != null) {
            zCanScaleFadePanelAtExpandFraction = ext.canScaleFadePanelAtExpandFraction(expansionFraction);
        }
        if (zCanScaleFadePanelAtExpandFraction || i != 1) {
            f += stackTranslation;
        }
        this.mAmbientState.setStackY(f);
        Consumer consumer = this.mOnStackYChanged;
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(z));
        }
        updateStackEndHeightAndStackHeight(expansionFraction);
    }

    public final void updateTopPadding(float f, boolean z) throws Throwable {
        int i = (int) f;
        if (getLayoutMinHeightInternal() + i > getHeight()) {
            this.mTopPaddingOverflow = r0 - getHeight();
        } else {
            this.mTopPaddingOverflow = 0.0f;
        }
        if (this.mAmbientState.getTopPadding() != i) {
            this.mAmbientState.setTopPadding(i);
            boolean z2 = (z && !this.mKeyguardBypassEnabled) || this.mAnimateNextTopPaddingChange;
            updateAlgorithmHeightAndPadding();
            updateContentHeight();
            if (this.mAmbientState.isOnKeyguard() && !this.mShouldUseSplitNotificationShade && this.mShouldSkipTopPaddingAnimationAfterFold) {
                this.mShouldSkipTopPaddingAnimationAfterFold = false;
            } else if (z2 && this.mAnimationsEnabled && this.mIsExpanded) {
                this.mTopPaddingNeedsAnimation = true;
                this.mNeedsAnimation = true;
            }
            updateStackPosition(false);
            requestChildrenUpdate$1();
            notifyHeightChangeListener(null, z2);
            this.mAnimateNextTopPaddingChange = false;
        }
        setExpandedHeight(this.mExpandedHeight);
    }

    public final void updateUseRoundedRectClipping() {
        boolean z = this.mIsExpanded && ((getQsExpansionFraction() > 0.5f ? 1 : (getQsExpansionFraction() == 0.5f ? 0 : -1)) < 0 || this.mShouldUseSplitNotificationShade);
        if (z != this.mShouldUseRoundedRectClipping) {
            this.mShouldUseRoundedRectClipping = z;
            invalidate();
        }
    }

    public final void updateViewShadows() {
        for (int i = 0; i < getChildCount(); i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() != 8) {
                this.mTmpSortedChildren.add(expandableView);
            }
        }
        Collections.sort(this.mTmpSortedChildren, this.mViewPositionComparator);
        ExpandableView expandableView2 = null;
        int i2 = 0;
        while (true) {
            int size = this.mTmpSortedChildren.size();
            ArrayList arrayList = this.mTmpSortedChildren;
            if (i2 >= size) {
                arrayList.clear();
                return;
            }
            ExpandableView expandableView3 = (ExpandableView) arrayList.get(i2);
            float translationZ = expandableView3.getTranslationZ();
            float translationZ2 = (expandableView2 == null ? translationZ : expandableView2.getTranslationZ()) - translationZ;
            if (translationZ2 <= 0.0f || translationZ2 >= 0.1f) {
                expandableView3.setFakeShadowIntensity(0.0f, 0.0f, 0, 0);
            } else if (expandableView2 != null) {
                expandableView3.setFakeShadowIntensity(translationZ2 / 0.1f, expandableView2.getOutlineAlpha(), (int) ((expandableView2.getTranslationY() + expandableView2.getActualHeight()) - expandableView3.getTranslationY()), (int) (expandableView2.getTranslation() + expandableView2.getOutlineTranslation()));
            }
            i2++;
            expandableView2 = expandableView3;
        }
    }

    public final void updateVisibility$10() {
        boolean z = this.mExt.hookStackScrollLayoutAmbientVisible(this.mAmbientState) || !onKeyguard();
        this.mController.mView.setVisibility(z ? 0 : 4);
        ((OplusNotificationCapsuleInteractorImpl) ((OplusNotificationCapsuleInteractor) DependencyEx.sDependency.getDependency(OplusNotificationCapsuleInteractor.class))).onNsslVisibilityChanged(z);
        ((NotificationStackScrollLayoutExtImpl) this.mExt).onKeyguardNsslVisibilityChanged(z);
    }

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView
    @NonNull
    public ExpandHelper.Callback getExpandHelperCallback() {
        return this.mExpandHelperCallback;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationEvent {
        public static final AnimationFilter[] FILTERS;
        public static final int[] LENGTHS;
        public final int animationType;
        public final AnimationFilter filter;
        public boolean headsUpFromBottom;
        public boolean headsUpHasStatusBarChip;
        public final long length;
        public final ExpandableView mChangingView;
        public View viewAfterChangingView;

        static {
            AnimationFilter animationFilter = new AnimationFilter();
            animationFilter.animateAlpha = true;
            animationFilter.animateHeight = true;
            animationFilter.animateTopInset = true;
            animationFilter.animateY = true;
            animationFilter.animateScale();
            animationFilter.animateZ = true;
            AnimationFilter animationFilter2 = new AnimationFilter();
            animationFilter2.animateAlpha = true;
            animationFilter2.animateHeight = true;
            animationFilter2.animateTopInset = true;
            animationFilter2.animateY = true;
            animationFilter2.animateZ = true;
            animationFilter2.animateScale();
            AnimationFilter animationFilter3 = new AnimationFilter();
            animationFilter3.animateHeight = true;
            animationFilter3.animateTopInset = true;
            animationFilter3.animateY = true;
            animationFilter3.animateZ = true;
            animationFilter3.animateAlpha = true;
            animationFilter3.animateScale();
            AnimationFilter animationFilter4 = new AnimationFilter();
            animationFilter4.animateHeight = true;
            animationFilter4.animateTopInset = true;
            animationFilter4.animateY = true;
            animationFilter4.animateZ = true;
            animationFilter4.animateAlpha = true;
            animationFilter4.animateScale();
            AnimationFilter animationFilter5 = new AnimationFilter();
            animationFilter5.animateZ = true;
            AnimationFilter animationFilter6 = new AnimationFilter();
            AnimationFilter animationFilter7 = new AnimationFilter();
            animationFilter7.animateAlpha = true;
            animationFilter7.animateHeight = true;
            animationFilter7.animateTopInset = true;
            animationFilter7.animateY = true;
            animationFilter7.animateZ = true;
            animationFilter7.animateScale();
            AnimationFilter animationFilter8 = new AnimationFilter();
            animationFilter8.animateHeight = true;
            animationFilter8.animateTopInset = true;
            animationFilter8.animateY = true;
            animationFilter8.animateZ = true;
            animationFilter8.animateAlpha = true;
            animationFilter8.animateScale();
            animationFilter8.hasDelays = true;
            AnimationFilter animationFilter9 = new AnimationFilter();
            animationFilter9.animateHideSensitive = true;
            AnimationFilter animationFilter10 = new AnimationFilter();
            animationFilter10.animateHeight = true;
            animationFilter10.animateTopInset = true;
            animationFilter10.animateY = true;
            animationFilter10.animateZ = true;
            animationFilter10.animateScale();
            animationFilter10.animateAlpha = true;
            AnimationFilter animationFilter11 = new AnimationFilter();
            animationFilter11.animateAlpha = true;
            animationFilter11.animateHeight = true;
            animationFilter11.animateTopInset = true;
            animationFilter11.animateY = true;
            animationFilter11.animateZ = true;
            animationFilter11.animateScale();
            AnimationFilter animationFilter12 = new AnimationFilter();
            animationFilter12.animateHeight = true;
            animationFilter12.animateTopInset = true;
            animationFilter12.animateY = true;
            animationFilter12.animateZ = true;
            AnimationFilter animationFilter13 = new AnimationFilter();
            animationFilter13.animateHeight = true;
            animationFilter13.animateTopInset = true;
            animationFilter13.animateY = true;
            animationFilter13.animateZ = true;
            animationFilter13.hasDelays = true;
            AnimationFilter animationFilter14 = new AnimationFilter();
            animationFilter14.animateHeight = true;
            animationFilter14.animateTopInset = true;
            animationFilter14.animateY = true;
            animationFilter14.animateZ = true;
            animationFilter14.hasDelays = true;
            AnimationFilter animationFilter15 = new AnimationFilter();
            animationFilter15.animateHeight = true;
            animationFilter15.animateTopInset = true;
            animationFilter15.animateY = true;
            animationFilter15.animateZ = true;
            AnimationFilter animationFilter16 = new AnimationFilter();
            animationFilter16.animateAlpha = true;
            animationFilter16.animateHideSensitive = true;
            animationFilter16.animateHeight = true;
            animationFilter16.animateTopInset = true;
            animationFilter16.animateY = true;
            animationFilter16.animateZ = true;
            animationFilter16.animateScale();
            AnimationFilter animationFilter17 = new AnimationFilter();
            animationFilter17.animateHeight = true;
            animationFilter17.animateTopInset = true;
            animationFilter17.animateY = true;
            animationFilter17.animateZ = true;
            animationFilter17.hasDelays = true;
            AnimationFilter animationFilter18 = new AnimationFilter();
            animationFilter18.animateHeight = true;
            animationFilter18.animateTopInset = true;
            animationFilter18.animateY = true;
            animationFilter18.animateZ = true;
            animationFilter18.hasDelays = true;
            AnimationFilter animationFilter19 = new AnimationFilter();
            animationFilter19.animateAlpha = true;
            animationFilter19.animateHideSensitive = true;
            animationFilter19.animateHeight = true;
            animationFilter19.animateTopInset = true;
            animationFilter19.animateY = true;
            animationFilter19.animateZ = true;
            animationFilter19.animateScale();
            animationFilter19.hasDelays = true;
            AnimationFilter animationFilter20 = new AnimationFilter();
            animationFilter20.animateAlpha = true;
            animationFilter20.animateHideSensitive = true;
            animationFilter20.animateHeight = true;
            animationFilter20.animateTopInset = true;
            animationFilter20.animateY = true;
            animationFilter20.animateZ = true;
            animationFilter20.animateScale();
            animationFilter20.hasDelays = true;
            AnimationFilter animationFilter21 = new AnimationFilter();
            animationFilter21.animateHeight = true;
            animationFilter21.animateTopInset = true;
            animationFilter21.animateY = true;
            animationFilter21.animateZ = true;
            FILTERS = new AnimationFilter[]{animationFilter, animationFilter2, animationFilter3, animationFilter4, animationFilter5, animationFilter6, animationFilter7, animationFilter8, animationFilter9, animationFilter10, animationFilter11, animationFilter12, animationFilter13, animationFilter14, animationFilter15, animationFilter16, animationFilter17, animationFilter18, animationFilter19, animationFilter20, animationFilter21};
            LENGTHS = new int[]{384, 384, 360, 360, 220, 220, 360, 448, 360, 360, 360, 400, 400, 400, 360, 360, 400, 400, 350, 350, 350, 350, 350, 350, 360};
        }

        public AnimationEvent(ExpandableView expandableView, int i, long j, AnimationFilter animationFilter) {
            AnimationUtils.currentAnimationTimeMillis();
            this.mChangingView = expandableView;
            this.animationType = i;
            this.length = j;
            this.filter = animationFilter;
        }

        public int getAnimationType() {
            return this.animationType;
        }

        public AnimationEvent(ExpandableView expandableView, int i, AnimationFilter animationFilter) {
            this(expandableView, i, LENGTHS[i], animationFilter);
        }

        public AnimationEvent(ExpandableView expandableView, int i, long j) {
            this(expandableView, i, j, FILTERS[i]);
        }

        public AnimationEvent(ExpandableView expandableView, int i) {
            this(expandableView, i, LENGTHS[i]);
        }
    }

    @VisibleForTesting
    public void setOwnScrollY(int i) {
        setOwnScrollY(i, false);
    }

    public final void setOverScrollAmount(float f, boolean z, boolean z2, boolean z3) {
        setOverScrollAmount(z, z2, f, z3, isRubberbanded(z));
    }

    public final void clearNotifications(boolean z) {
        clearNotifications(0, z, !((NotificationStackScrollLayoutExtImpl) this.mExt).hasNonClearAbleSilentNotifs());
    }
}
