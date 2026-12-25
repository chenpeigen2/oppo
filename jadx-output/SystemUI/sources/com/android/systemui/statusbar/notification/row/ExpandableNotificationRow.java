package com.android.systemui.statusbar.notification.row;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ComposeView;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.FrameworkStatsLog;
import com.android.internal.widget.CallLayout;
import com.android.internal.widget.ConversationLayout;
import com.android.internal.widget.MessagingLayout;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.AboveShelfChangedListener;
import com.android.systemui.statusbar.notification.BundleInteractedEvent;
import com.android.systemui.statusbar.notification.BundleInteractionLogger;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.ConversationNotificationManager;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.collection.BundleEntryAdapter;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProvider;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationRebindingTracker;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationDecoratedCustomViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationMessagingTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.MagneticRowListener;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerLogger;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.SwipeableView;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.policy.InflatedSmartReplyState;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.statusbar.policy.RemoteInputViewControllerImpl;
import com.android.systemui.statusbar.policy.SmartReplyConstants;
import com.android.systemui.statusbar.policy.dagger.RemoteInputViewSubcomponent;
import com.android.systemui.util.ColorUtilKt;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.NotificationJankUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.notification.row.NotificationMenuRowExtImpl;
import com.oplus.systemui.notification.row.OplusNotificationClickEffect;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableOutlineViewExImpl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl;
import com.oplusos.systemui.common.BaseViewBinder;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ExpandableNotificationRow extends ActivatableNotificationView implements PluginListener, SwipeableView, NotificationFadeAware.FadeOptimizedNotification {
    public static final SourceType BASE_VALUE = SourceType.from("BaseValue");
    public static final SourceType FROM_PARENT = SourceType.from("FromParent(ENR)");
    public static final AnonymousClass2 TRANSLATE_CONTENT = new AnonymousClass2("translate");
    public long initializationTime;
    public boolean mAnimationRunning;
    public String mAppName;
    public BigPictureIconManager mBigPictureIconManager;
    public View.OnClickListener mBubbleClickListener;
    public BundleInteractionLogger mBundleInteractionLogger;
    public KeyguardBypassController mBypassController;
    public View mChildAfterViewWhenDismissed;
    public boolean mChildIsExpanding;
    public NotificationChildrenContainer mChildrenContainer;
    public NotificationChildrenContainerLogger mChildrenContainerLogger;
    public ViewStub mChildrenContainerStub;
    public boolean mChildrenExpanded;
    public ColorUpdateLogger mColorUpdateLogger;
    public NotificationDismissibilityProvider mDismissibilityProvider;
    public ExpandableNotificationRowDragController mDragController;
    public boolean mEnableNonGroupedNotificationExpand;
    public boolean mEnablePinnedHunExpansion;
    public EntryAdapter mEntryAdapter;
    public boolean mExpandAnimationRunning;
    public final AnonymousClass1 mExpandClickListener;
    public boolean mExpandable;
    public boolean mExpandedWhenPinned;
    public Path mExpandingClipPath;
    public OnExpansionChangedListener mExpansionChangedListener;
    public final ExpandableNotificationRow$$ExternalSyntheticLambda2 mExpireRecentlyAlertedFlag;
    public FalsingManager mFalsingManager;
    public boolean mGroupExpansionChanging;
    public GroupExpansionManager mGroupExpansionManager;
    public GroupMembershipManager mGroupMembershipManager;
    public ExpandableNotificationRow mGroupParentWhenDismissed;
    public NotificationGuts mGuts;
    public ViewStub mGutsStub;
    public boolean mHasStatusBarChipDuringHeadsUpAnimation;
    public boolean mHasUserChangedExpansion;
    public float mHeaderVisibleAmount;
    public Consumer mHeadsUpAnimatingAwayListener;
    public HeadsUpManager mHeadsUpManager;
    public boolean mHeadsupDisappearRunning;
    public boolean mHideSensitiveForIntrinsicHeight;
    public int mIconTransformContentShift;
    public boolean mIgnoreLockscreenConstraints;
    public ImageModelIndex mImageModelIndex;
    public final NotificationInlineImageResolver mImageResolver;
    public boolean mIsBundle;
    public boolean mIsFaded;
    public boolean mIsHeadsUp;
    public boolean mIsMinimized;
    public boolean mIsSummaryWithChildren;
    public boolean mIsSystemChildExpanded;
    public boolean mIsSystemExpanded;
    public boolean mIsUserSwipingToExpandRow;
    public boolean mJustClicked;
    public boolean mKeepInParentForDismissAnimation;
    public String mKey;
    public boolean mLastChronometerRunning;
    public boolean mLaunchAnimationRunning;
    public LayoutListener mLayoutListener;
    public NotificationContentView[] mLayouts;
    public final OplusLockscreenShadeTransitionControllerEx mLockscreenShadeTransitionController;
    public ExpandableNotificationRowController.AnonymousClass2 mLogger;
    public String mLoggingKey;
    public LongPressListener mLongPressListener;
    public int mMaxExpandedHeight;
    public int mMaxExpandedHeightForPromotedOngoing;
    public int mMaxHeadsUpHeight;
    public int mMaxHeadsUpHeightBeforeN;
    public int mMaxHeadsUpHeightBeforeP;
    public int mMaxHeadsUpHeightBeforeS;
    public int mMaxSmallHeight;
    public int mMaxSmallHeightBeforeN;
    public int mMaxSmallHeightBeforeP;
    public int mMaxSmallHeightBeforeS;
    public int mMaxSmallHeightWithSummarization;
    public NotificationMenuRowPlugin mMenuRow;
    public MetricsLogger mMetricsLogger;
    public NotificationActivityStarter mNotificationActivityStarter;
    public int mNotificationLaunchHeight;
    public ExpandableNotificationRow mNotificationParent;
    public NotificationUiEligibilityChecker mNotificationUiEligibilityChecker;
    public View.OnClickListener mOnClickListener;
    public OnDragSuccessListener mOnDragSuccessListener;
    public OnExpandClickListener mOnExpandClickListener;
    public ConversationNotificationManager.C16371.RunnableC04571 mOnIntrinsicHeightReachedRunnable;
    public OnUserInteractionCallback mOnUserInteractionCallback;
    public PeopleNotificationIdentifier mPeopleNotificationIdentifier;
    public PinnedStatus mPinnedStatus;
    public NotificationContentView mPrivateLayout;
    public NotificationContentView mPublicLayout;
    public NotificationRebindingTracker mRebindingTracker;
    public int mRedactionType;
    public boolean mRemoved;
    public RowContentBindStage mRowContentBindStage;
    public OplusExpandableNotificationRowEx mRowEx;
    public boolean mSaveSpaceOnLockscreen;
    public BooleanSupplier mSecureStateProvider;
    public boolean mSensitive;
    public boolean mSensitiveHiddenInGeneral;
    public boolean mShowGroupBackgroundWhenExpanded;
    public boolean mShowNoBackground;
    public boolean mShowPublicExpander;
    public boolean mShowSnooze;
    public boolean mShowingPublic;
    public boolean mShowingPublicInitialized;
    public final float mSmallRoundness;
    public StatusBarStateController mStatusBarStateController;
    public Animator mTranslateAnim;
    public ArrayList mTranslateableViews;
    public float mTranslationWhenRemoved;
    public boolean mUpdateSelfBackgroundOnUpdate;
    public boolean mUserExpanded;
    public boolean mWasChildInGroupWhenRemoved;
    public int orientation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ExpandableNotificationRow this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean z;
            if (((OplusExpandableNotificationRowExImpl) this.this$0.mRowEx).shouldSkipExpandBtnOnClick()) {
                return;
            }
            ExpandableNotificationRow expandableNotificationRow = this.this$0;
            int i = 1;
            if (!expandableNotificationRow.mIsBundle && (expandableNotificationRow.shouldShowPublic() || ((expandableNotificationRow.mIsMinimized && !expandableNotificationRow.isExpanded(false)) || !expandableNotificationRow.isGroupRoot()))) {
                if (expandableNotificationRow.mEnableNonGroupedNotificationExpand) {
                    if (view != null && view.isAccessibilityFocused()) {
                        expandableNotificationRow.mPrivateLayout.mFocusOnVisibilityChange = true;
                    }
                    if (expandableNotificationRow.mPinnedStatus.isPinned()) {
                        z = !expandableNotificationRow.mExpandedWhenPinned;
                        expandableNotificationRow.mExpandedWhenPinned = z;
                        OnExpansionChangedListener onExpansionChangedListener = expandableNotificationRow.mExpansionChangedListener;
                        if (onExpansionChangedListener != null) {
                            ((ConversationNotificationManager.C16371) onExpansionChangedListener).onExpansionChanged(z);
                        }
                    } else {
                        z = !expandableNotificationRow.isExpanded(false);
                        expandableNotificationRow.setUserExpanded(z);
                    }
                    expandableNotificationRow.notifyHeightChanged("ENR.toggleExpansionState", true);
                    ((StatusBarNotificationPresenter) expandableNotificationRow.mOnExpandClickListener).onExpandClicked(expandableNotificationRow, expandableNotificationRow.mEntryAdapter, z);
                    NotificationJankUtils.gfxExpandBegin(expandableNotificationRow.getContext(), z);
                    expandableNotificationRow.mMetricsLogger.action(407, z);
                    if (expandableNotificationRow.mEntryAdapter.getEntry() instanceof NotificationEntry) {
                        expandableNotificationRow.mRowEx.onNotificationUnfold((NotificationEntry) expandableNotificationRow.mEntryAdapter.getEntry(), false);
                        return;
                    }
                    return;
                }
                return;
            }
            if (expandableNotificationRow.mRowEx.snapBackIfNeeded(expandableNotificationRow)) {
                return;
            }
            expandableNotificationRow.mGroupExpansionChanging = true;
            boolean zIsGroupExpanded = ((GroupExpansionManagerImpl) expandableNotificationRow.mGroupExpansionManager).isGroupExpanded(expandableNotificationRow.mEntryAdapter);
            GroupExpansionManager groupExpansionManager = expandableNotificationRow.mGroupExpansionManager;
            EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
            GroupExpansionManagerImpl groupExpansionManagerImpl = (GroupExpansionManagerImpl) groupExpansionManager;
            groupExpansionManagerImpl.setGroupExpanded(entryAdapter, !groupExpansionManagerImpl.isGroupExpanded(entryAdapter));
            boolean zIsGroupExpanded2 = groupExpansionManagerImpl.isGroupExpanded(entryAdapter);
            boolean z2 = !zIsGroupExpanded;
            ((StatusBarNotificationPresenter) expandableNotificationRow.mOnExpandClickListener).onExpandClicked(expandableNotificationRow, expandableNotificationRow.mEntryAdapter, z2);
            if (expandableNotificationRow.mIsBundle) {
                BundleInteractionLogger bundleInteractionLogger = expandableNotificationRow.mBundleInteractionLogger;
                int bundleType = expandableNotificationRow.mEntryAdapter.getBundleType();
                bundleInteractionLogger.getClass();
                FrameworkStatsLog.write(1000, !zIsGroupExpanded ? BundleInteractedEvent.NOTIF_BUNDLE_EXPANDED.getId() : BundleInteractedEvent.NOTIF_BUNDLE_COLLAPSED.getId(), bundleType, true);
            } else {
                expandableNotificationRow.mMetricsLogger.action(408, z2);
            }
            expandableNotificationRow.setUserExpanded(z2, true);
            if (zIsGroupExpanded != zIsGroupExpanded2) {
                OplusNotificationClickEffect oplusNotificationClickEffect = (OplusNotificationClickEffect) DependencyEx.sDependency.getDependency(OplusNotificationClickEffect.class);
                ExpandableNotificationRow$$ExternalSyntheticLambda1 expandableNotificationRow$$ExternalSyntheticLambda1 = new ExpandableNotificationRow$$ExternalSyntheticLambda1(i);
                expandableNotificationRow$$ExternalSyntheticLambda1.f$1 = oplusNotificationClickEffect;
                expandableNotificationRow$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
                VarHandle.storeStoreFence();
                oplusNotificationClickEffect.handleClickAnimation(expandableNotificationRow, false, false, "REASON_GROUP_EXPANDED_TARGET_GROUP_HEADER", expandableNotificationRow$$ExternalSyntheticLambda1);
            }
            if (expandableNotificationRow.mEntryAdapter.getEntry() instanceof NotificationEntry) {
                expandableNotificationRow.mRowEx.onNotificationUnfold((NotificationEntry) expandableNotificationRow.mEntryAdapter.getEntry(), true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((ExpandableNotificationRow) obj).getTranslation());
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((ExpandableNotificationRow) obj).setTranslation(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface LayoutListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface LongPressListener {
        boolean onLongPress(ExpandableNotificationRow expandableNotificationRow, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class NotificationViewState extends ExpandableViewState {
        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void animateTo(View view, AnimationProperties animationProperties) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mExpandAnimationRunning) {
                    return;
                }
                if (expandableNotificationRow.mChildIsExpanding) {
                    setZTranslation(expandableNotificationRow.getTranslationZ());
                    this.clipTopAmount = expandableNotificationRow.getClipTopAmount();
                }
                super.animateTo(view, animationProperties);
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    expandableNotificationRow.mChildrenContainer.startAnimationToState(animationProperties);
                }
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mExpandAnimationRunning) {
                    return;
                }
                if (expandableNotificationRow.mChildIsExpanding) {
                    setZTranslation(expandableNotificationRow.getTranslationZ());
                    this.clipTopAmount = expandableNotificationRow.getClipTopAmount();
                }
                super.applyToView(view);
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    expandableNotificationRow.mChildrenContainer.applyState();
                }
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ViewState
        public final void onYTranslationAnimationFinished(View view) {
            super.onYTranslationAnimationFinished(view);
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mHeadsupDisappearRunning) {
                    expandableNotificationRow.setHeadsUpAnimatingAway(false);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnDragSuccessListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnExpandClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnExpansionChangedListener {
    }

    public static void $r8$lambda$kivRijGPfHGmv489BLT9GWjexto(ExpandableNotificationRow expandableNotificationRow, IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        indentingPrintWriter.println(expandableNotificationRow);
        indentingPrintWriter.print("visibility: " + expandableNotificationRow.getVisibility());
        indentingPrintWriter.print(", alpha: " + expandableNotificationRow.getAlpha());
        StringBuilder sbM = RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", isHeadsupDisappearRunning: "), expandableNotificationRow.mHeadsupDisappearRunning, indentingPrintWriter, ", mClipBottomAmount: ");
        sbM.append(expandableNotificationRow.mClipBottomAmount);
        indentingPrintWriter.print(sbM.toString());
        StringBuilder sbM2 = RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", mIsSummaryWithChildren: "), expandableNotificationRow.mIsSummaryWithChildren, indentingPrintWriter, ", isGroupExpanded: ");
        sbM2.append(expandableNotificationRow.isGroupExpanded());
        indentingPrintWriter.print(sbM2.toString());
        indentingPrintWriter.print(", isGroupExpansionChanging: " + expandableNotificationRow.isGroupExpansionChanging());
        StringBuilder sbM3 = RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", isUserSwipingToExpandRow: "), expandableNotificationRow.mIsUserSwipingToExpandRow, indentingPrintWriter, ", isChildInGroup: ");
        sbM3.append(expandableNotificationRow.isChildInGroup());
        indentingPrintWriter.print(sbM3.toString());
        indentingPrintWriter.print(", translationX: " + expandableNotificationRow.getTranslation());
        indentingPrintWriter.print(", translationY: " + expandableNotificationRow.getTranslationY());
        indentingPrintWriter.print(", entry dismissable: " + expandableNotificationRow.mDismissibilityProvider.isDismissable(expandableNotificationRow.getKey()));
        int i = 1;
        StringBuilder sbM4 = RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", mOnUserInteractionCallback==null: "), expandableNotificationRow.mOnUserInteractionCallback == null, indentingPrintWriter, ", removed: "), expandableNotificationRow.mRemoved, indentingPrintWriter, ", dismissed: "), expandableNotificationRow.mDismissed, indentingPrintWriter, ", expandAnimationRunning: "), expandableNotificationRow.mExpandAnimationRunning, indentingPrintWriter, ", mShowingPublic: "), expandableNotificationRow.mShowingPublic, indentingPrintWriter, ", mShowingPublicInitialized: ");
        sbM4.append(expandableNotificationRow.mShowingPublicInitialized);
        indentingPrintWriter.print(sbM4.toString());
        NotificationContentView showingLayout = expandableNotificationRow.getShowingLayout();
        StringBuilder sbM5 = RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", privateShowing: "), showingLayout == expandableNotificationRow.mPrivateLayout, indentingPrintWriter, ", childrenContainerShowing: "), !expandableNotificationRow.shouldShowPublic() && expandableNotificationRow.mIsSummaryWithChildren, indentingPrintWriter, ", mShowNoBackground: "), expandableNotificationRow.mShowNoBackground, indentingPrintWriter, ", clipBounds: ");
        sbM5.append(expandableNotificationRow.getClipBounds());
        indentingPrintWriter.print(sbM5.toString());
        indentingPrintWriter.print(", isPromotedOngoing: " + expandableNotificationRow.isPromotedOngoing());
        indentingPrintWriter.print(", isShowingExpanded: " + expandableNotificationRow.isShowingExpanded());
        indentingPrintWriter.print(", isAccessibilityExpandable: " + expandableNotificationRow.isContentExpandable());
        indentingPrintWriter.print(", isExpandable: " + expandableNotificationRow.isExpandable());
        StringBuilder sbM6 = RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", mExpandable: "), expandableNotificationRow.mExpandable, indentingPrintWriter, ", isUserExpanded: "), expandableNotificationRow.mUserExpanded, indentingPrintWriter, ", hasUserChangedExpansion: "), expandableNotificationRow.mHasUserChangedExpansion, indentingPrintWriter, ", isOnKeyguard: "), expandableNotificationRow.mOnKeyguard, indentingPrintWriter, ", isSummaryWithChildren: "), expandableNotificationRow.mIsSummaryWithChildren, indentingPrintWriter, ", enableNonGroupedExpand: "), expandableNotificationRow.mEnableNonGroupedNotificationExpand, indentingPrintWriter, ", mEnablePinnedHunExpansion: "), expandableNotificationRow.mEnablePinnedHunExpansion, indentingPrintWriter, ", isPinned: ");
        sbM6.append(expandableNotificationRow.mPinnedStatus.isPinned());
        indentingPrintWriter.print(sbM6.toString());
        StringBuilder sbM7 = RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", expandedWhenPinned: "), expandableNotificationRow.mExpandedWhenPinned, indentingPrintWriter, ", isMinimized: ");
        sbM7.append(expandableNotificationRow.mIsMinimized);
        indentingPrintWriter.print(sbM7.toString());
        indentingPrintWriter.print(", isAboveShelf: false");
        indentingPrintWriter.print(", redactionType: " + expandableNotificationRow.mRedactionType);
        StringBuilder sbM8 = RowInflaterTask$$ExternalSyntheticOutline0.m(RowInflaterTask$$ExternalSyntheticOutline0.m(new StringBuilder(", mIsSystemExpanded: "), expandableNotificationRow.mIsSystemExpanded, indentingPrintWriter, ", mChildrenExpanded: "), expandableNotificationRow.mChildrenExpanded, indentingPrintWriter, ", shouldShowPublic: ");
        sbM8.append(expandableNotificationRow.shouldShowPublic());
        indentingPrintWriter.print(sbM8.toString());
        indentingPrintWriter.println("groupKey: " + expandableNotificationRow.mEntryAdapter.getSbn().getGroupKey());
        if (expandableNotificationRow.mEntryAdapter.getSbn().getNotification() != null) {
            indentingPrintWriter.println("isGroupSummary: " + expandableNotificationRow.mEntryAdapter.getSbn().getNotification().isGroupSummary());
        }
        if (expandableNotificationRow.mMenuRow != null) {
            indentingPrintWriter.print(", menuVisible: " + expandableNotificationRow.mMenuRow.isMenuVisible());
        }
        indentingPrintWriter.println();
        indentingPrintWriter.print("Heights: ");
        indentingPrintWriter.print("intrinsic", Integer.valueOf(expandableNotificationRow.getIntrinsicHeight()));
        indentingPrintWriter.print("actual", Integer.valueOf(expandableNotificationRow.getActualHeight()));
        indentingPrintWriter.print("maxContent", Integer.valueOf(expandableNotificationRow.getMaxContentHeight()));
        indentingPrintWriter.print("maxExpanded", Integer.valueOf(expandableNotificationRow.getMaxExpandHeight()));
        indentingPrintWriter.print("collapsed", Integer.valueOf(expandableNotificationRow.getCollapsedHeight()));
        indentingPrintWriter.print("headsup", Integer.valueOf(expandableNotificationRow.getHeadsUpHeight()));
        indentingPrintWriter.print("headsup  without header", Integer.valueOf(expandableNotificationRow.getHeadsUpHeightWithoutHeader()));
        indentingPrintWriter.print("minHeight", Integer.valueOf(expandableNotificationRow.getMinHeight()));
        indentingPrintWriter.print("pinned headsup", Integer.valueOf(expandableNotificationRow.getPinnedHeadsUpHeight(true)));
        indentingPrintWriter.println();
        indentingPrintWriter.print("Intrinsic Height Factors: ");
        indentingPrintWriter.print("isUserSwipingToExpandRow()", Boolean.valueOf(expandableNotificationRow.mIsUserSwipingToExpandRow));
        indentingPrintWriter.print("isChildInGroup()", Boolean.valueOf(expandableNotificationRow.isChildInGroup()));
        indentingPrintWriter.print("isGroupExpanded()", Boolean.valueOf(expandableNotificationRow.isGroupExpanded()));
        indentingPrintWriter.print("sensitive", Boolean.valueOf(expandableNotificationRow.mSensitive));
        indentingPrintWriter.print("hideSensitiveForIntrinsicHeight", Boolean.valueOf(expandableNotificationRow.mHideSensitiveForIntrinsicHeight));
        indentingPrintWriter.print("isSummaryWithChildren", Boolean.valueOf(expandableNotificationRow.mIsSummaryWithChildren));
        indentingPrintWriter.print("canShowHeadsUp()", Boolean.valueOf(expandableNotificationRow.canShowHeadsUp()));
        indentingPrintWriter.print("isHeadsUpState()", Boolean.valueOf(expandableNotificationRow.isHeadsUpState()));
        indentingPrintWriter.print("isPinned()", Boolean.valueOf(expandableNotificationRow.mPinnedStatus.isPinned()));
        indentingPrintWriter.print("headsupDisappearRunning", Boolean.valueOf(expandableNotificationRow.mHeadsupDisappearRunning));
        indentingPrintWriter.print("isExpanded()", Boolean.valueOf(expandableNotificationRow.isExpanded(false)));
        indentingPrintWriter.println();
        indentingPrintWriter.print("contentView visibility: " + showingLayout.getVisibility());
        indentingPrintWriter.print(", alpha: " + showingLayout.getAlpha());
        indentingPrintWriter.print(", clipBounds: " + showingLayout.getClipBounds());
        indentingPrintWriter.print(", contentHeight: " + showingLayout.mContentHeight);
        indentingPrintWriter.print(", visibleType: " + showingLayout.mVisibleType);
        indentingPrintWriter.print(", mUserExpanding: " + showingLayout.mUserExpanding);
        indentingPrintWriter.print(", mIsChildInGroup: " + showingLayout.mIsChildInGroup);
        StringBuilder sb = new StringBuilder(", isGroupExpanded: ");
        ExpandableNotificationRow expandableNotificationRow2 = showingLayout.mContainingNotification;
        sb.append(expandableNotificationRow2 != null && expandableNotificationRow2.isGroupExpanded());
        indentingPrintWriter.print(sb.toString());
        indentingPrintWriter.print(", mRemoteInputVisible: " + showingLayout.mRemoteInputVisible);
        View viewForVisibleType = showingLayout.getViewForVisibleType(showingLayout.mVisibleType);
        indentingPrintWriter.print(", visibleView ");
        if (viewForVisibleType != null) {
            indentingPrintWriter.print(" visibility: " + viewForVisibleType.getVisibility());
            indentingPrintWriter.print(", alpha: " + viewForVisibleType.getAlpha());
            indentingPrintWriter.print(", clipBounds: " + viewForVisibleType.getClipBounds());
            View viewFindViewById = viewForVisibleType.findViewById(R.id.autofill_button_bar_spacer);
            if (viewFindViewById != null) {
                indentingPrintWriter.print(", action visibility: " + viewFindViewById.getVisibility());
                indentingPrintWriter.print(", action translationY: " + viewFindViewById.getTranslationY());
                indentingPrintWriter.print(", action clipBounds: " + viewFindViewById.getClipBounds());
            }
        } else {
            indentingPrintWriter.print("null");
        }
        indentingPrintWriter.println();
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(indentingPrintWriter);
        indentingPrintWriterAsIndenting.print("ContentDimensions: ");
        int i2 = showingLayout.mVisibleType;
        indentingPrintWriterAsIndenting.print("visibleType(String)", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "NONE" : "SINGLELINE" : "HEADSUP" : "EXPANDED" : "CONTRACTED");
        indentingPrintWriterAsIndenting.print("measured width", Integer.valueOf(showingLayout.getMeasuredWidth()));
        indentingPrintWriterAsIndenting.print("measured height", Integer.valueOf(showingLayout.getMeasuredHeight()));
        indentingPrintWriterAsIndenting.print("maxHeight", Integer.valueOf(showingLayout.getMaxHeight()));
        indentingPrintWriterAsIndenting.print("minHeight", Integer.valueOf(showingLayout.getMinHeight()));
        indentingPrintWriterAsIndenting.println();
        indentingPrintWriterAsIndenting.println("ChildViews:");
        NotificationContentView$$ExternalSyntheticLambda1 notificationContentView$$ExternalSyntheticLambda1 = new NotificationContentView$$ExternalSyntheticLambda1(transientViewCount);
        notificationContentView$$ExternalSyntheticLambda1.f$0 = showingLayout;
        notificationContentView$$ExternalSyntheticLambda1.f$1 = indentingPrintWriterAsIndenting;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, notificationContentView$$ExternalSyntheticLambda1);
        int extraRemoteInputHeight = showingLayout.getExtraRemoteInputHeight(showingLayout.mExpandedRemoteInput);
        int extraRemoteInputHeight2 = showingLayout.getExtraRemoteInputHeight(showingLayout.mHeadsUpRemoteInput);
        indentingPrintWriterAsIndenting.print("expandedRemoteInputHeight", Integer.valueOf(extraRemoteInputHeight));
        indentingPrintWriterAsIndenting.print("headsUpRemoteInputHeight", Integer.valueOf(extraRemoteInputHeight2));
        indentingPrintWriterAsIndenting.println();
        indentingPrintWriter.println("mBubblesEnabledForUser: " + showingLayout.mBubblesEnabledForUser);
        indentingPrintWriter.print("RemoteInputViews { ");
        indentingPrintWriter.print(" visibleType: " + showingLayout.mVisibleType);
        if (showingLayout.mHeadsUpRemoteInputController != null) {
            indentingPrintWriter.print(", headsUpRemoteInputController.isActive: " + ((RemoteInputViewControllerImpl) showingLayout.mHeadsUpRemoteInputController).isActive());
        } else {
            indentingPrintWriter.print(", headsUpRemoteInputController: null");
        }
        if (showingLayout.mExpandedRemoteInputController != null) {
            indentingPrintWriter.print(", expandedRemoteInputController.isActive: " + ((RemoteInputViewControllerImpl) showingLayout.mExpandedRemoteInputController).isActive());
        } else {
            indentingPrintWriter.print(", expandedRemoteInputController: null");
        }
        indentingPrintWriter.println(" }");
        NotificationViewWrapper notificationViewWrapper = showingLayout.mShownWrapper;
        if (notificationViewWrapper != null && (notificationViewWrapper instanceof NotificationMessagingTemplateViewWrapper)) {
            indentingPrintWriter.print("mMessagingLayout{ " + ((NotificationMessagingTemplateViewWrapper) showingLayout.mShownWrapper).mMessagingLayout.toString());
            indentingPrintWriter.println(" }");
        }
        indentingPrintWriter.print("AppearAnimation: ");
        indentingPrintWriter.print("mDrawingAppearAnimation", Boolean.valueOf(expandableNotificationRow.mDrawingAppearAnimation));
        indentingPrintWriter.print("mAppearAnimationFraction", Float.valueOf(expandableNotificationRow.mAppearAnimationFraction));
        indentingPrintWriter.print("mIsHeadsUpAnimation", Boolean.valueOf(expandableNotificationRow.mIsHeadsUpAnimation));
        indentingPrintWriter.print("mIsHeadsUpCycling", Boolean.valueOf(expandableNotificationRow.mIsHeadsUpCycling));
        indentingPrintWriter.print("mTargetPoint", expandableNotificationRow.mTargetPoint);
        indentingPrintWriter.println();
        indentingPrintWriter.print("CustomOutline: ");
        indentingPrintWriter.print("mHasCustomOutline", Boolean.valueOf(expandableNotificationRow.mHasCustomOutline));
        indentingPrintWriter.print("mOutlineRect", expandableNotificationRow.mOutlineRect);
        indentingPrintWriter.print("mOutlineAlpha", Float.valueOf(expandableNotificationRow.mOutlineAlpha));
        indentingPrintWriter.print("mAlwaysRoundBothCorners", Boolean.valueOf(expandableNotificationRow.mAlwaysRoundBothCorners));
        indentingPrintWriter.println();
        indentingPrintWriter.print("Clipping: ");
        indentingPrintWriter.print("mInRemovalAnimation", Boolean.valueOf(expandableNotificationRow.mInRemovalAnimation));
        indentingPrintWriter.print("mClipTopAmount", Integer.valueOf(expandableNotificationRow.mClipTopAmount));
        indentingPrintWriter.print("mTopOverlap", Integer.valueOf(expandableNotificationRow.mTopOverlap));
        indentingPrintWriter.print("mClipBottomAmount", Integer.valueOf(expandableNotificationRow.mClipBottomAmount));
        indentingPrintWriter.print("mBottomOverlap", Integer.valueOf(expandableNotificationRow.mBottomOverlap));
        indentingPrintWriter.print("mClipToActualHeight", Boolean.valueOf(expandableNotificationRow.mClipToActualHeight));
        indentingPrintWriter.print("mExtraWidthForClipping", Float.valueOf(expandableNotificationRow.mExtraWidthForClipping));
        indentingPrintWriter.print("mMinimumHeightForClipping", Integer.valueOf(expandableNotificationRow.mMinimumHeightForClipping));
        indentingPrintWriter.print("getClipBounds()", expandableNotificationRow.getClipBounds());
        indentingPrintWriter.print("mYTranslationSource", expandableNotificationRow.mYTranslationSource);
        indentingPrintWriter.println();
        if (expandableNotificationRow.getViewState() != null) {
            expandableNotificationRow.getViewState().dump(indentingPrintWriter, strArr);
            indentingPrintWriter.println();
        } else {
            indentingPrintWriter.println("no viewState!!!");
        }
        indentingPrintWriter.println(expandableNotificationRow.getRoundableState().debugString());
        BigPictureIconManager bigPictureIconManager = expandableNotificationRow.mBigPictureIconManager;
        if (bigPictureIconManager != null) {
            bigPictureIconManager.dump(indentingPrintWriter, strArr);
        }
        indentingPrintWriter.println("Background View: " + expandableNotificationRow.mBackgroundNormal);
        indentingPrintWriter.println("mCurrentBackgroundTint: " + ColorUtilKt.hexColorString(Integer.valueOf(expandableNotificationRow.mCurrentBackgroundTint)));
        expandableNotificationRow.mActivatableViewEx.getClass();
        if (expandableNotificationRow.mBackgroundNormal != null) {
            ActivatableNotificationView$$ExternalSyntheticLambda1 activatableNotificationView$$ExternalSyntheticLambda1 = new ActivatableNotificationView$$ExternalSyntheticLambda1();
            activatableNotificationView$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
            activatableNotificationView$$ExternalSyntheticLambda1.f$1 = indentingPrintWriter;
            activatableNotificationView$$ExternalSyntheticLambda1.f$2 = strArr;
            VarHandle.storeStoreFence();
            DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, activatableNotificationView$$ExternalSyntheticLambda1);
        }
        StringBuilder sb2 = new StringBuilder("PhysicalAnimation#translationY: ");
        PhysicsProperty physicsProperty = PhysicsPropertyAnimator.Y_TRANSLATION;
        Object tag = expandableNotificationRow.getTag(physicsProperty.getTag());
        Object tag2 = PersonalityData.NONE_LIVE_CLOCK;
        sb2.append(tag != null ? expandableNotificationRow.getTag(physicsProperty.getTag()) : PersonalityData.NONE_LIVE_CLOCK);
        indentingPrintWriter.println(sb2.toString());
        StringBuilder sb3 = new StringBuilder("PhysicalAnimation#height: ");
        if (expandableNotificationRow.getTag(com.android.systemui.R.id.height_animator_tag) != null) {
            tag2 = expandableNotificationRow.getTag(com.android.systemui.R.id.height_animator_tag);
        }
        sb3.append(tag2);
        indentingPrintWriter.println(sb3.toString());
        NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
        transientViewCount = notificationChildrenContainer != null ? notificationChildrenContainer.getTransientViewCount() : 0;
        if (!expandableNotificationRow.mIsSummaryWithChildren && transientViewCount <= 0) {
            NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
            if (notificationContentView != null) {
                if (notificationContentView.mHeadsUpSmartReplyView != null) {
                    indentingPrintWriter.println("HeadsUp SmartReplyView:");
                    indentingPrintWriter.increaseIndent();
                    notificationContentView.mHeadsUpSmartReplyView.dump(indentingPrintWriter);
                    indentingPrintWriter.decreaseIndent();
                }
                if (notificationContentView.mExpandedSmartReplyView != null) {
                    indentingPrintWriter.println("Expanded SmartReplyView:");
                    indentingPrintWriter.increaseIndent();
                    notificationContentView.mExpandedSmartReplyView.dump(indentingPrintWriter);
                    indentingPrintWriter.decreaseIndent();
                    return;
                }
                return;
            }
            return;
        }
        NotificationChildrenContainer notificationChildrenContainer2 = expandableNotificationRow.mChildrenContainer;
        indentingPrintWriter.println("NotificationChildrenContainer { visibility: " + notificationChildrenContainer2.getVisibility() + ", alpha: " + notificationChildrenContainer2.getAlpha() + ", translationY: " + notificationChildrenContainer2.getTranslationY() + ", clipBounds: " + notificationChildrenContainer2.getClipBounds() + ", roundableState: " + notificationChildrenContainer2.getRoundableState().debugString() + "}");
        StringBuilder sb4 = new StringBuilder("Children Container Intrinsic Height: ");
        sb4.append(expandableNotificationRow.mChildrenContainer.getIntrinsicHeight());
        indentingPrintWriter.println(sb4.toString());
        indentingPrintWriter.println();
        List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
        StringBuilder sb5 = new StringBuilder("Children: ");
        sb5.append(attachedChildren.size());
        sb5.append(" {");
        indentingPrintWriter.print(sb5.toString());
        ExpandableNotificationRow$$ExternalSyntheticLambda7 expandableNotificationRow$$ExternalSyntheticLambda7 = new ExpandableNotificationRow$$ExternalSyntheticLambda7(i);
        expandableNotificationRow$$ExternalSyntheticLambda7.f$0 = attachedChildren;
        expandableNotificationRow$$ExternalSyntheticLambda7.f$1 = indentingPrintWriter;
        expandableNotificationRow$$ExternalSyntheticLambda7.f$2 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, expandableNotificationRow$$ExternalSyntheticLambda7);
        indentingPrintWriter.println("}");
        indentingPrintWriter.print("Transient Views: " + transientViewCount + " {");
        ExpandableNotificationRow$$ExternalSyntheticLambda10 expandableNotificationRow$$ExternalSyntheticLambda10 = new ExpandableNotificationRow$$ExternalSyntheticLambda10();
        expandableNotificationRow$$ExternalSyntheticLambda10.f$0 = expandableNotificationRow;
        expandableNotificationRow$$ExternalSyntheticLambda10.f$1 = transientViewCount;
        expandableNotificationRow$$ExternalSyntheticLambda10.f$2 = indentingPrintWriter;
        expandableNotificationRow$$ExternalSyntheticLambda10.f$3 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, expandableNotificationRow$$ExternalSyntheticLambda10);
        indentingPrintWriter.println("}");
    }

    public ExpandableNotificationRow(Context context, AttributeSet attributeSet, Context context2) {
        super(context, attributeSet);
        this.mUpdateSelfBackgroundOnUpdate = true;
        this.mShowSnooze = false;
        this.mHasStatusBarChipDuringHeadsUpAnimation = false;
        this.mImageModelIndex = null;
        this.mShowPublicExpander = true;
        this.mHeaderVisibleAmount = 1.0f;
        this.mLastChronometerRunning = true;
        this.mPinnedStatus = PinnedStatus.NotPinned;
        this.mLockscreenShadeTransitionController = (OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class);
        this.initializationTime = -1L;
        this.orientation = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExpandClickListener = anonymousClass1;
        new ListenerSet();
        this.mRedactionType = 0;
        ExpandableNotificationRow$$ExternalSyntheticLambda2 expandableNotificationRow$$ExternalSyntheticLambda2 = new ExpandableNotificationRow$$ExternalSyntheticLambda2(0);
        expandableNotificationRow$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mExpireRecentlyAlertedFlag = expandableNotificationRow$$ExternalSyntheticLambda2;
        this.mRowEx = (OplusExpandableNotificationRowEx) makeEx();
        NotificationInlineImageCache notificationInlineImageCache = new NotificationInlineImageCache();
        notificationInlineImageCache.mCache = new ConcurrentHashMap();
        VarHandle.storeStoreFence();
        NotificationInlineImageResolver notificationInlineImageResolver = new NotificationInlineImageResolver();
        notificationInlineImageResolver.mContext = context2;
        notificationInlineImageResolver.mImageCache = notificationInlineImageCache;
        notificationInlineImageCache.setImageResolver(notificationInlineImageResolver);
        notificationInlineImageResolver.mMaxImageWidth = notificationInlineImageResolver.getMaxImageWidth();
        notificationInlineImageResolver.mMaxImageHeight = notificationInlineImageResolver.getMaxImageHeight();
        VarHandle.storeStoreFence();
        this.mImageResolver = notificationInlineImageResolver;
        this.mSmallRoundness = getResources().getDimension(com.android.systemui.R.dimen.notification_corner_radius_small) / getMaxRadius();
        this.mMagneticAnimator = new SpringAnimation(FloatPropertyCompat.createFloatPropertyCompat(TRANSLATE_CONTENT), this);
        initDimens$1();
    }

    public static /* synthetic */ void access$001(ExpandableNotificationRow expandableNotificationRow, long j, float f, boolean z, boolean z2, Runnable runnable, AnimatorListenerAdapter animatorListenerAdapter) {
        super.performRemoveAnimation(j, 0L, f, z, z2, null, runnable, animatorListenerAdapter, ExpandableView.ClipSide.BOTTOM);
    }

    private int getHeadsUpHeight() {
        return getShowingLayout().getHeadsUpHeight(false);
    }

    private void setChildIsExpanding(boolean z) {
        this.mChildIsExpanding = z;
        updateClipping$1();
        invalidate();
    }

    public static void setChronometerRunningForChild(View view, boolean z) {
        if (view != null) {
            View viewFindViewById = view.findViewById(R.id.density);
            if (viewFindViewById instanceof Chronometer) {
                ((Chronometer) viewFindViewById).setStarted(z);
            }
        }
    }

    public static void setIconAnimationRunningForChild(View view, boolean z) {
        if (view != null) {
            setImageViewAnimationRunning((ImageView) view.findViewById(R.id.icon), z);
            setImageViewAnimationRunning((ImageView) view.findViewById(R.id.stateHidden), z);
        }
    }

    public static void setImageViewAnimationRunning(ImageView imageView, boolean z) {
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
                if (z) {
                    animationDrawable.start();
                    return;
                } else {
                    animationDrawable.stop();
                    return;
                }
            }
            if (drawable instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                if (z) {
                    animatedVectorDrawable.start();
                } else {
                    animatedVectorDrawable.stop();
                }
            }
        }
    }

    private void setNotificationFadedOnChildren(boolean z) {
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setNotificationFaded(z);
        } else {
            NotificationFadeAware.setLayerTypeForFaded(notificationChildrenContainer, z);
        }
        for (NotificationContentView notificationContentView : this.mLayouts) {
            if (notificationContentView != null) {
                notificationContentView.setNotificationFaded(z);
            } else {
                NotificationFadeAware.setLayerTypeForFaded(notificationContentView, z);
            }
        }
    }

    private void setTargetPoint(Point point) {
        this.mTargetPoint = point;
    }

    public final void addChildNotification(ExpandableNotificationRow expandableNotificationRow, int i) {
        if (this.mChildrenContainer == null) {
            this.mChildrenContainerStub.inflate();
        }
        if (expandableNotificationRow.mKeepInParentForDismissAnimation) {
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                anonymousClass2.this$0.mLogBufferLogger.logSkipAttachingKeepInParentChild(expandableNotificationRow.getLoggingKey(), this.mLoggingKey);
                return;
            }
            return;
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            if (expandableNotificationRow.getParent() != null) {
                expandableNotificationRow.removeFromTransientContainerForAdditionTo(notificationChildrenContainer);
            }
            if (i < 0) {
                i = ((ArrayList) notificationChildrenContainer.mAttachedChildren).size();
            }
            notificationChildrenContainer.mAttachedChildren.add(i, expandableNotificationRow);
            if (((ArrayList) notificationChildrenContainer.mAttachedChildren).size() > 1 && notificationChildrenContainer.getGroupHeader() != null) {
                notificationChildrenContainer.getGroupHeader().setOnClickListener(notificationChildrenContainer.mHeaderClickListener);
            }
            notificationChildrenContainer.mExt.onAddNotification(expandableNotificationRow);
            notificationChildrenContainer.addView(expandableNotificationRow);
            expandableNotificationRow.setUserSwipingToExpandRow(notificationChildrenContainer.mIsUserSwipingToExpandRow);
            View viewInflateDivider = notificationChildrenContainer.inflateDivider();
            notificationChildrenContainer.addView(viewInflateDivider);
            notificationChildrenContainer.mDividers.add(i, viewInflateDivider);
            expandableNotificationRow.setNotificationFaded(notificationChildrenContainer.mContainingNotificationIsFaded);
            ExpandableViewState viewState = expandableNotificationRow.getViewState();
            if (viewState != null) {
                viewState.cancelAnimations(expandableNotificationRow);
                expandableNotificationRow.mLogger.this$0.mLogBufferLogger.logCancelAppearDrawing(expandableNotificationRow.mLoggingKey, expandableNotificationRow.mDrawingAppearAnimation);
                ValueAnimator valueAnimator = expandableNotificationRow.mAppearAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    expandableNotificationRow.mAppearAnimator = null;
                }
                expandableNotificationRow.enableAppearDrawing(false);
            }
            notificationChildrenContainer.mExt.resetChildDefaultRoundness(notificationChildrenContainer.mChildrenExpanded || notificationChildrenContainer.mIsUserSwipingToExpandRow, notificationChildrenContainer.mAttachedChildren);
            notificationChildrenContainer.applyRoundnessAndInvalidate();
        }
        onAttachedChildrenCountChanged();
        expandableNotificationRow.setIsChildInGroup(this, true);
        NotificationChildrenContainer notificationChildrenContainer2 = this.mChildrenContainer;
        if (notificationChildrenContainer2 != null) {
            notificationChildrenContainer2.mOverlayEx.onChildAdd();
        }
    }

    public final void addTransientView(View view, int i) {
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                anonymousClass2.this$0.mLogBufferLogger.logAddTransientRow(expandableNotificationRow.getLoggingKey(), this.mLoggingKey, i);
            }
        }
        super.addTransientView(view, i);
    }

    public final void animateResetTranslation() {
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
        Animator translateViewAnimator = getTranslateViewAnimator(0.0f, null);
        this.mTranslateAnim = translateViewAnimator;
        translateViewAnimator.start();
    }

    public final String appendTraceStyleTag(String str) {
        if (!Trace.isEnabled()) {
            return str;
        }
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "(");
        sbM16m.append(getEntryAdapter().getStyle());
        sbM16m.append(")");
        return sbM16m.toString();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.Roundable
    public final void applyRoundnessAndInvalidate() {
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.requestRoundness(getTopRoundness(), getBottomRoundness(), FROM_PARENT, false);
        }
        super.applyRoundnessAndInvalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean areChildrenExpanded() {
        return this.mChildrenExpanded;
    }

    public final boolean areGutsExposed() {
        NotificationGuts notificationGuts = this.mGuts;
        return notificationGuts != null && notificationGuts.mExposed;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    public final float calculateMaxRadius() {
        float fCalculateMaxRadius = super.calculateMaxRadius();
        return this.mIsBundle ? Math.min(fCalculateMaxRadius, getContext().getResources().getDimension(com.android.systemui.R.dimen.notification_bundle_header_height) / 2.0f) : fCalculateMaxRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean canExpandableViewBeDismissed() {
        if (areGutsExposed() || !hasFinishedInitialization()) {
            return false;
        }
        return canViewBeDismissed();
    }

    public final boolean canShowHeadsUp() {
        KeyguardBypassController keyguardBypassController;
        boolean zCanPeek = this.mEntryAdapter.canPeek();
        if (!this.mOnKeyguard) {
            return true;
        }
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        if ((statusBarStateController != null && statusBarStateController.isDozing()) || (keyguardBypassController = this.mBypassController) == null || keyguardBypassController.getBypassEnabled()) {
            return true;
        }
        if (zCanPeek) {
            return this.mIgnoreLockscreenConstraints || !this.mSaveSpaceOnLockscreen;
        }
        return false;
    }

    public final boolean canViewBeDismissed() {
        if (this.mDismissibilityProvider.isDismissable(getKey())) {
            return (shouldShowPublic() && this.mSensitiveHiddenInGeneral) ? false : true;
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void cancelTranslationAnimations() {
        PhysicsAnimator instanceIfExists = PhysicsAnimator.getInstanceIfExists(this);
        if (instanceIfExists != null) {
            instanceIfExists.cancel();
        }
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r4 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
    
        if (hasRoundedCorner() == false) goto L46;
     */
    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean childNeedsClipping(android.view.View r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.row.NotificationContentView
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L4b
            r0 = r7
            com.android.systemui.statusbar.notification.row.NotificationContentView r0 = (com.android.systemui.statusbar.notification.row.NotificationContentView) r0
            boolean r3 = r6.isClippingNeeded()
            if (r3 == 0) goto L11
            goto L7f
        L11:
            boolean r3 = r6.hasRoundedCorner()
            if (r3 == 0) goto L89
            r6.getTopRoundness()
            float r3 = r6.getBottomRoundness()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 == 0) goto L25
            r3 = r2
            goto L26
        L25:
            r3 = r1
        L26:
            int r4 = r0.getVisibleType()
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r4 = r0.getVisibleWrapper(r4)
            if (r4 != 0) goto L32
            r4 = r1
            goto L36
        L32:
            boolean r4 = r4.shouldClipToRounding(r3)
        L36:
            boolean r5 = r0.mUserExpanding
            if (r5 == 0) goto L48
            int r5 = r0.mTransformationStartVisibleType
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r0 = r0.getVisibleWrapper(r5)
            if (r0 != 0) goto L43
            goto L47
        L43:
            boolean r1 = r0.shouldClipToRounding(r3)
        L47:
            r4 = r4 | r1
        L48:
            if (r4 == 0) goto L89
            goto L7f
        L4b:
            com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r0 = r6.mChildrenContainer
            if (r7 != r0) goto L80
            com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx r0 = r6.mRowEx
            com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl r0 = (com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl) r0
            r0.getClass()
            java.lang.Class<com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt> r0 = com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt.class
            com.android.systemui.DependencyEx r3 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r3.getDependency(r0)
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt r0 = (com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt) r0
            if (r0 == 0) goto L73
            com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl r0 = (com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl) r0
            boolean r0 = r0.isHorizontalSwitch
            if (r0 != r2) goto L73
            boolean r0 = r6.mIsSummaryWithChildren
            if (r0 == 0) goto L73
            boolean r0 = r6.isGroupExpanded()
            if (r0 == 0) goto L73
            return r1
        L73:
            boolean r0 = r6.isClippingNeeded()
            if (r0 != 0) goto L7f
            boolean r0 = r6.hasRoundedCorner()
            if (r0 == 0) goto L89
        L7f:
            return r2
        L80:
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.row.NotificationGuts
            if (r0 == 0) goto L89
            boolean r6 = r6.hasRoundedCorner()
            return r6
        L89:
            boolean r6 = super.childNeedsClipping(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.childNeedsClipping(android.view.View):boolean");
    }

    public final boolean childrenRequireOverlappingRendering() {
        RemoteInputView remoteInputView;
        if (this.mEntryAdapter.isColorized()) {
            return true;
        }
        NotificationContentView showingLayout = getShowingLayout();
        if (showingLayout == null) {
            return false;
        }
        RemoteInputView remoteInputView2 = showingLayout.mHeadsUpRemoteInput;
        return (remoteInputView2 != null && remoteInputView2.isActive()) || ((remoteInputView = showingLayout.mExpandedRemoteInput) != null && remoteInputView.isActive());
    }

    public final void collectVisibleLocations(Map map) {
        if (getVisibility() == 0) {
            map.put(getKey(), Integer.valueOf(getViewState().location));
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            if (notificationChildrenContainer != null) {
                List<ExpandableNotificationRow> attachedChildren = notificationChildrenContainer.getAttachedChildren();
                for (int i = 0; i < attachedChildren.size(); i++) {
                    attachedChildren.get(i).collectVisibleLocations(map);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final ExpandableViewState createExpandableViewState() {
        return new NotificationViewState();
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public final NotificationMenuRowPlugin createMenu() {
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin == null) {
            return null;
        }
        if (notificationMenuRowPlugin.getMenuView() == null) {
            this.mMenuRow.createMenu(this);
            this.mMenuRow.setAppName(this.mAppName);
            addView(this.mMenuRow.getMenuView(), 0, new FrameLayout.LayoutParams(-1, -1));
        } else if (!canViewBeDismissed()) {
            NotificationMenuRowPlugin notificationMenuRowPlugin2 = this.mMenuRow;
            if ((notificationMenuRowPlugin2 instanceof NotificationMenuRow) && ((NotificationMenuRowExtImpl) ((NotificationMenuRow) notificationMenuRowPlugin2).mNotificationMenuRowExt).showingDelete) {
                notificationMenuRowPlugin2.onNotificationUpdated();
                this.mMenuRow.setAppName(this.mAppName);
            }
        }
        this.mRowEx.updateSnoozeItem(this.mMenuRow);
        return this.mMenuRow;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Path path = this.mExpandingClipPath;
        if (path != null && (this.mExpandAnimationRunning || this.mChildIsExpanding)) {
            canvas.clipPath(path);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void doDragCallback(float f, float f2) {
        if (this.mDragController != null) {
            setTargetPoint(new Point((int) f, (int) f2));
            this.mDragController.startDragAndDrop(this);
        }
    }

    public final void doLongClickCallback(int i, int i2) {
        createMenu();
        NotificationMenuRowPlugin provider = getProvider();
        NotificationMenuRowPlugin.MenuItem longpressMenuItem = provider != null ? provider.getLongpressMenuItem(((FrameLayout) this).mContext) : null;
        LongPressListener longPressListener = this.mLongPressListener;
        if (longPressListener == null || longpressMenuItem == null) {
            return;
        }
        longPressListener.onLongPress(this, i, i2, longpressMenuItem);
    }

    public final void doSmartActionClick(int i, int i2) {
        createMenu();
        NotificationMenuRowPlugin provider = getProvider();
        NotificationMenuRowPlugin.MenuItem longpressMenuItem = provider != null ? provider.getLongpressMenuItem(((FrameLayout) this).mContext) : null;
        if (longpressMenuItem != null) {
            Object gutsContent = longpressMenuItem.getGutsContent();
            if (gutsContent instanceof NotificationConversationInfo) {
                ((NotificationConversationInfo) gutsContent).setSelectedAction(2);
            }
        }
        LongPressListener longPressListener = this.mLongPressListener;
        if (longPressListener == null || longpressMenuItem == null) {
            return;
        }
        longPressListener.onLongPress(this, i, i2, longpressMenuItem);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("Notification: " + getKey());
        ExpandableNotificationRow$$ExternalSyntheticLambda7 expandableNotificationRow$$ExternalSyntheticLambda7 = new ExpandableNotificationRow$$ExternalSyntheticLambda7(0);
        expandableNotificationRow$$ExternalSyntheticLambda7.f$0 = this;
        expandableNotificationRow$$ExternalSyntheticLambda7.f$1 = indentingPrintWriterAsIndenting;
        expandableNotificationRow$$ExternalSyntheticLambda7.f$2 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, expandableNotificationRow$$ExternalSyntheticLambda7);
    }

    public String getAppName() {
        return this.mAppName;
    }

    public List<ExpandableNotificationRow> getAttachedChildren() {
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer == null) {
            return null;
        }
        return notificationChildrenContainer.getAttachedChildren();
    }

    public BigPictureIconManager getBigPictureIconManager() {
        return this.mBigPictureIconManager;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    public View.OnClickListener getBubbleClickListener() {
        return this.mBubbleClickListener;
    }

    public View getChildAfterViewWhenDismissed() {
        return this.mChildAfterViewWhenDismissed;
    }

    public float getChildRenderingStartPosition() {
        if (this.mIsSummaryWithChildren) {
            return getChildrenContainerNonNull().getChildRenderingStartPosition();
        }
        return 0.0f;
    }

    public NotificationChildrenContainer getChildrenContainer() {
        return this.mChildrenContainer;
    }

    public NotificationChildrenContainer getChildrenContainerNonNull() {
        if (this.mChildrenContainer == null) {
            this.mChildrenContainerStub.inflate();
        }
        return this.mChildrenContainer;
    }

    public View.OnClickListener getClickerListener() {
        return this.mOnClickListener;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getCollapsedHeight() {
        return this.mRowEx.getExtButtonExtraHeight(this) + getContentCollapsedHeight();
    }

    public int getContentCollapsedHeight() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? getMinHeight() : this.mChildrenContainer.getCollapsedHeight();
    }

    public int getContentIntrinsicHeight() {
        if (this.mIsUserSwipingToExpandRow) {
            return (!isChildInGroup() || getNotificationParent().isGroupExpanded()) ? getActualHeight() : isExpanded(false) ? getMaxExpandHeight() : getShowingLayout().getMinHeight(true);
        }
        NotificationGuts notificationGuts = this.mGuts;
        return (notificationGuts == null || !notificationGuts.mExposed) ? ((this.mSensitive && this.mHideSensitiveForIntrinsicHeight) || this.mRowEx.getShouldEncrypted()) ? getMinHeight() : this.mIsSummaryWithChildren ? this.mChildrenContainer.getIntrinsicHeight() : isChildInGroup() ? (isGroupExpanded() || ((OplusExpandableNotificationRowExImpl) this.mRowEx).isChildrenExpandedAnimating()) ? isExpanded(false) ? getMaxExpandHeight() : getShowingLayout().getMinHeight(true) : this.mPrivateLayout.getMinHeight() : (canShowHeadsUp() && isHeadsUpState()) ? (this.mPinnedStatus.isPinned() || this.mHeadsupDisappearRunning) ? getPinnedHeadsUpHeight(true) : isExpanded(false) ? Math.max(getMaxExpandHeight(), getHeadsUpHeight()) : Math.max(getContentCollapsedHeight(), getHeadsUpHeight()) : isExpanded(false) ? getMaxExpandHeight() : getContentCollapsedHeight() : notificationGuts.getIntrinsicHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public float getContentTransformationShift() {
        return this.mIconTransformContentShift;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public View getContentView() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? getShowingLayout() : this.mChildrenContainer;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableOutlineView
    public final Path getCustomClipPath(View view) {
        if (view instanceof NotificationGuts) {
            return getClipPath(true);
        }
        Path extButtonClipPath = this.mOutlineViewEx.getExtButtonClipPath(view);
        if (extButtonClipPath != null) {
            return extButtonClipPath;
        }
        return null;
    }

    public View.OnClickListener getDismissButtonOnClickListener() {
        ExpandableNotificationRow$$ExternalSyntheticLambda6 expandableNotificationRow$$ExternalSyntheticLambda6 = new ExpandableNotificationRow$$ExternalSyntheticLambda6();
        expandableNotificationRow$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        return expandableNotificationRow$$ExternalSyntheticLambda6;
    }

    @Deprecated
    public NotificationEntry getEntry() {
        EntryAdapter entryAdapter = this.mEntryAdapter;
        if (entryAdapter == null || entryAdapter.getEntry() == null || !(this.mEntryAdapter.getEntry() instanceof NotificationEntry)) {
            return null;
        }
        return (NotificationEntry) this.mEntryAdapter.getEntry();
    }

    public EntryAdapter getEntryAdapter() {
        return this.mEntryAdapter;
    }

    public InflatedSmartReplyState getExistingSmartReplyState() {
        return this.mPrivateLayout.getCurrentSmartReplyState();
    }

    public View getGroupParentWhenDismissed() {
        return this.mGroupParentWhenDismissed;
    }

    public NotificationGuts getGuts() {
        return this.mGuts;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public float getHeaderVisibleAmount() {
        return this.mHeaderVisibleAmount;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public int getHeadsUpHeightWithoutHeader() {
        return (canShowHeadsUp() && this.mIsHeadsUp) ? (!this.mIsSummaryWithChildren || shouldShowPublic()) ? getShowingLayout().getHeadsUpHeight(true) : this.mChildrenContainer.getCollapsedHeightWithoutHeader() : getCollapsedHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getHeightWithoutLockscreenConstraints() {
        this.mIgnoreLockscreenConstraints = true;
        int intrinsicHeight = getIntrinsicHeight();
        this.mIgnoreLockscreenConstraints = false;
        return intrinsicHeight;
    }

    public NotificationInlineImageResolver getImageResolver() {
        return this.mImageResolver;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getIntrinsicHeight() {
        int cachedIntrinsicHeight = this.mExpandableViewEx.getCachedIntrinsicHeight();
        if (cachedIntrinsicHeight != -1) {
            return cachedIntrinsicHeight;
        }
        return this.mRowEx.getExtButtonExtraHeight(this) + getContentIntrinsicHeight();
    }

    public String getKey() {
        return this.mKey;
    }

    public NotificationContentView[] getLayouts() {
        NotificationContentView[] notificationContentViewArr = this.mLayouts;
        return (NotificationContentView[]) Arrays.copyOf(notificationContentViewArr, notificationContentViewArr.length);
    }

    public String getLoggingKey() {
        return this.mLoggingKey;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getMaxContentHeight() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? getShowingLayout().getMaxHeight() : this.mChildrenContainer.getMaxContentHeight();
    }

    public int getMaxExpandHeight() {
        return this.mPrivateLayout.getExpandHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getMinHeight(boolean z) {
        NotificationGuts notificationGuts;
        return (z || (notificationGuts = this.mGuts) == null || !notificationGuts.mExposed) ? (!z && canShowHeadsUp() && this.mIsHeadsUp && !((OplusExpandableNotificationRowExImpl) this.mRowEx).isDragDownFromHeadsUpDisabled() && ((Boolean) this.mHeadsUpManager.isTrackingHeadsUp().getValue()).booleanValue()) ? getPinnedHeadsUpHeight(false) : (!this.mIsSummaryWithChildren || isGroupExpanded() || shouldShowPublic()) ? (!z && canShowHeadsUp() && this.mIsHeadsUp) ? getHeadsUpHeight() : getShowingLayout().getMinHeight() : this.mChildrenContainer.getMinHeight() : notificationGuts.getIntrinsicHeight();
    }

    public ExpandableNotificationRow getNotificationParent() {
        return this.mNotificationParent;
    }

    public NotificationViewWrapper getNotificationViewWrapper() {
        return this.mIsSummaryWithChildren ? this.mChildrenContainer.getNotificationViewWrapper() : this.mPrivateLayout.getNotificationViewWrapper();
    }

    public int getOriginalIconColor() {
        int originalIconColor = getShowingLayout().getOriginalIconColor();
        if (originalIconColor != 1) {
            return originalIconColor;
        }
        return this.mEntryAdapter.getContrastedColor(((FrameLayout) this).mContext, this.mIsMinimized && !isExpanded(false), getBackgroundColorWithoutTint());
    }

    public final int getPinnedHeadsUpHeight(boolean z) {
        if (this.mIsSummaryWithChildren) {
            return this.mChildrenContainer.getIntrinsicHeight();
        }
        if (isPromotedOngoing()) {
            return getMaxExpandHeight();
        }
        if (this.mExpandedWhenPinned) {
            return Math.max(getMaxExpandHeight(), getHeadsUpHeight());
        }
        if (!getShowingLayout().mIsHUNCompact && z) {
            return Math.max(getCollapsedHeight(), getHeadsUpHeight());
        }
        return getHeadsUpHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public PinnedStatus getPinnedStatus() {
        return this.mPinnedStatus;
    }

    public NotificationContentView getPrivateLayout() {
        return this.mPrivateLayout;
    }

    public NotificationMenuRowPlugin getProvider() {
        return this.mMenuRow;
    }

    public NotificationContentView getPublicLayout() {
        return this.mPublicLayout;
    }

    public float getRemoteInputActionsContainerExpandedOffset() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return 0.0f;
    }

    public boolean getSaveSpaceOnLockscreen() {
        return this.mSaveSpaceOnLockscreen;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public StatusBarIconView getShelfIcon() {
        return getEntryAdapter().getIcons().getShelfIcon();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public View getShelfTransformationTarget() {
        if (!this.mIsSummaryWithChildren || shouldShowPublic()) {
            return getShowingLayout().getShelfTransformationTarget();
        }
        NotificationViewWrapper visibleWrapper = this.mChildrenContainer.getVisibleWrapper();
        if (visibleWrapper == null) {
            return null;
        }
        return visibleWrapper.getShelfTransformationTarget();
    }

    public boolean getShowSnooze() {
        return this.mShowSnooze;
    }

    public NotificationContentView getShowingLayout() {
        return shouldShowPublic() ? this.mPublicLayout : this.mPrivateLayout;
    }

    public HybridNotificationView getSingleLineView() {
        return this.mPrivateLayout.getSingleLineView();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    public final Animator getTranslateViewAnimator(final float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, TRANSLATE_CONTENT, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.3
            public boolean cancelled = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                this.cancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                NotificationMenuRowPlugin notificationMenuRowPlugin;
                if (!this.cancelled && f == 0.0f && (notificationMenuRowPlugin = ExpandableNotificationRow.this.mMenuRow) != null) {
                    notificationMenuRowPlugin.resetMenu();
                }
                ExpandableNotificationRow.this.mTranslateAnim = null;
            }
        });
        this.mTranslateAnim = objectAnimatorOfFloat;
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.stack.SwipeableView
    public float getTranslation() {
        if (this.mDismissUsingRowTranslationX) {
            return getTranslationX();
        }
        ArrayList arrayList = this.mTranslateableViews;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0.0f;
        }
        return ((View) this.mTranslateableViews.get(0)).getTranslationX();
    }

    public float getTranslationWhenRemoved() {
        return this.mTranslationWhenRemoved;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    public final ExpandableNotificationRow getViewAtPosition(float f) {
        ExpandableNotificationRow viewAtPosition;
        if (this.mIsSummaryWithChildren && this.mChildrenExpanded) {
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            int size = ((ArrayList) notificationChildrenContainer.mAttachedChildren).size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    viewAtPosition = null;
                    break;
                }
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) notificationChildrenContainer.mAttachedChildren).get(i);
                float translationY = expandableNotificationRow.getTranslationY();
                float fMax = Math.max(Math.max(0, expandableNotificationRow.getClipTopAmount()), expandableNotificationRow.getTopOverlap()) + translationY;
                float actualHeight = translationY + expandableNotificationRow.getActualHeight();
                if (f >= fMax && f <= actualHeight) {
                    viewAtPosition = expandableNotificationRow.getViewAtPosition(f - fMax);
                    break;
                }
                i++;
            }
            if (viewAtPosition != null) {
                return viewAtPosition;
            }
        }
        return this;
    }

    public NotificationViewWrapper getVisibleNotificationViewWrapper() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? getShowingLayout().getVisibleWrapper() : this.mChildrenContainer.getVisibleWrapper();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean hasExpandingChild() {
        return this.mChildIsExpanding;
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public final boolean hasFinishedInitialization() {
        return this.initializationTime != -1 && SystemClock.elapsedRealtime() > this.initializationTime + 400;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final boolean hasOverlappingRendering() {
        return super.hasOverlappingRendering() && childrenRequireOverlappingRendering();
    }

    public final void initDimens$1() {
        this.mMaxSmallHeightBeforeN = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_min_height_legacy, ((FrameLayout) this).mContext);
        this.mMaxSmallHeightBeforeP = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_min_height_before_p, ((FrameLayout) this).mContext);
        this.mMaxSmallHeightBeforeS = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_min_height_before_s, ((FrameLayout) this).mContext);
        this.mMaxSmallHeight = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_2025_min_height, ((FrameLayout) this).mContext);
        this.mMaxSmallHeightWithSummarization = NotificationUtils.getFontScaledHeight(R.dimen.resolver_icon_margin, ((FrameLayout) this).mContext);
        this.mMaxExpandedHeight = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_max_height, ((FrameLayout) this).mContext);
        this.mMaxExpandedHeightForPromotedOngoing = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_max_height_for_promoted_ongoing, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeightBeforeN = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_max_heads_up_height_legacy, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeightBeforeP = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_max_heads_up_height_before_p, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeightBeforeS = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_max_heads_up_height_before_s, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeight = NotificationUtils.getFontScaledHeight(com.android.systemui.R.dimen.notification_max_heads_up_height, ((FrameLayout) this).mContext);
        Resources resources = getResources();
        this.mEnableNonGroupedNotificationExpand = resources.getBoolean(com.android.systemui.R.bool.config_enableNonGroupedNotificationExpand);
        this.mShowGroupBackgroundWhenExpanded = resources.getBoolean(com.android.systemui.R.bool.config_showGroupNotificationBgWhenExpanded);
        this.mEnablePinnedHunExpansion = resources.getBoolean(com.android.systemui.R.bool.config_enableHUNExpansion);
    }

    public final void initialize(EntryAdapter entryAdapter, RemoteInputViewSubcomponent.Factory factory, String str, String str2, ExpandableNotificationRowController.AnonymousClass2 anonymousClass2, KeyguardBypassController keyguardBypassController, GroupMembershipManager groupMembershipManager, GroupExpansionManager groupExpansionManager, HeadsUpManager headsUpManager, RowContentBindStage rowContentBindStage, OnExpandClickListener onExpandClickListener, FalsingManager falsingManager, StatusBarStateController statusBarStateController, PeopleNotificationIdentifier peopleNotificationIdentifier, OnUserInteractionCallback onUserInteractionCallback, NotificationDismissibilityProvider notificationDismissibilityProvider, MetricsLogger metricsLogger, NotificationChildrenContainerLogger notificationChildrenContainerLogger, ColorUpdateLogger colorUpdateLogger, SmartReplyConstants smartReplyConstants, SmartReplyController smartReplyController, IStatusBarService iStatusBarService, UiEventLogger uiEventLogger, NotificationRebindingTracker notificationRebindingTracker, BundleInteractionLogger bundleInteractionLogger, NotificationActivityStarter notificationActivityStarter, NotificationUiEligibilityChecker notificationUiEligibilityChecker) {
        this.mEntryAdapter = entryAdapter;
        boolean z = entryAdapter instanceof BundleEntryAdapter;
        this.mIsBundle = z;
        if (z) {
            float fCalculateMaxRadius = calculateMaxRadius();
            RoundableState roundableState = ((ExpandableOutlineView) this).mRoundableState;
            if (roundableState == null) {
                ((ExpandableOutlineView) this).mRoundableState = new RoundableState(this, this, fCalculateMaxRadius);
            } else {
                roundableState.setMaxRadius(fCalculateMaxRadius);
            }
        }
        this.mAppName = str;
        this.mRebindingTracker = notificationRebindingTracker;
        this.mNotificationActivityStarter = notificationActivityStarter;
        if (this.mMenuRow == null) {
            this.mMenuRow = new NotificationMenuRow(((FrameLayout) this).mContext, notificationActivityStarter);
        }
        if (this.mMenuRow.getMenuView() != null) {
            this.mMenuRow.setAppName(this.mAppName);
        }
        this.mLogger = anonymousClass2;
        this.mKey = str2;
        this.mLoggingKey = NotificationUtils.logKey(str2);
        this.mBypassController = keyguardBypassController;
        this.mGroupMembershipManager = groupMembershipManager;
        this.mGroupExpansionManager = groupExpansionManager;
        this.mPrivateLayout.setGroupMembershipManager(groupMembershipManager);
        this.mHeadsUpManager = headsUpManager;
        this.mRowContentBindStage = rowContentBindStage;
        this.mOnExpandClickListener = onExpandClickListener;
        this.mFalsingManager = falsingManager;
        this.mStatusBarStateController = statusBarStateController;
        this.mPeopleNotificationIdentifier = peopleNotificationIdentifier;
        if (factory != null) {
            for (NotificationContentView notificationContentView : this.mLayouts) {
                notificationContentView.mPeopleIdentifier = this.mPeopleNotificationIdentifier;
                notificationContentView.mRemoteInputSubcomponentFactory = factory;
                notificationContentView.mSmartReplyConstants = smartReplyConstants;
                notificationContentView.mSmartReplyController = smartReplyController;
                notificationContentView.mStatusBarService = iStatusBarService;
                notificationContentView.mUiEventLogger = uiEventLogger;
                notificationContentView.setIsRootNamespace(true);
            }
        }
        this.mOnUserInteractionCallback = onUserInteractionCallback;
        this.mMetricsLogger = metricsLogger;
        this.mChildrenContainerLogger = notificationChildrenContainerLogger;
        this.mColorUpdateLogger = colorUpdateLogger;
        this.mDismissibilityProvider = notificationDismissibilityProvider;
        this.mBundleInteractionLogger = bundleInteractionLogger;
        this.mNotificationUiEligibilityChecker = notificationUiEligibilityChecker;
        setHapticFeedbackEnabled(false);
        if (this.mEntryAdapter.getEntry() instanceof NotificationEntry) {
            this.mRowEx.setOplusMcsBg((NotificationEntry) this.mEntryAdapter.getEntry(), this.mBackgroundNormal);
        }
        ((OplusExpandableNotificationRowExImpl) this.mRowEx).updateShouldEncrypted();
    }

    @VisibleForTesting
    public boolean isBundledSummaryClickable() {
        return this.mIsSummaryWithChildren && !isGroupExpanded() && isChildInGroup();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isChildInGroup() {
        return this.mNotificationParent != null;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isContentExpandable() {
        if (!this.mIsSummaryWithChildren || shouldShowPublic()) {
            return getShowingLayout().mIsContentExpandable;
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isExpandAnimationRunning() {
        return this.mExpandAnimationRunning;
    }

    public final boolean isExpandable() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? !isPromotedOngoing() && this.mEnableNonGroupedNotificationExpand && this.mExpandable : !this.mChildrenExpanded;
    }

    public final boolean isExpanded(boolean z) {
        if (!isPromotedOngoing()) {
            return !shouldShowPublic() && (!this.mLockscreenShadeTransitionController.isOnOrGoingKeyguard(this.mOnKeyguard) || z || this.mUserExpanded) && ((!this.mHasUserChangedExpansion && (this.mIsSystemExpanded || this.mIsSystemChildExpanded)) || this.mUserExpanded);
        }
        if (shouldShowPublic()) {
            return false;
        }
        if (!this.mOnKeyguard || z || this.mIgnoreLockscreenConstraints) {
            return true;
        }
        return !this.mSaveSpaceOnLockscreen;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isGroupExpanded() {
        return ((GroupExpansionManagerImpl) this.mGroupExpansionManager).isGroupExpanded(this.mEntryAdapter);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isGroupExpansionChanging() {
        return isChildInGroup() ? this.mNotificationParent.isGroupExpansionChanging() : this.mGroupExpansionChanging;
    }

    @VisibleForTesting
    public boolean isGroupRoot() {
        GroupMembershipManager groupMembershipManager = this.mGroupMembershipManager;
        EntryAdapter entryAdapter = this.mEntryAdapter;
        ((GroupMembershipManagerImpl) groupMembershipManager).getClass();
        return entryAdapter.isGroupRoot();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final boolean isHeadsUp() {
        return this.mIsHeadsUp;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isHeadsUpAnimatingAway() {
        return this.mHeadsupDisappearRunning;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isHeadsUpState() {
        return this.mIsHeadsUp || this.mHeadsupDisappearRunning;
    }

    public final boolean isParentGroupExpanded() {
        if (isChildInGroup()) {
            return getNotificationParent().isGroupExpanded();
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isPinned() {
        return this.mPinnedStatus.isPinned();
    }

    public final boolean isPromotedOngoing() {
        if (getEntryAdapter() == null) {
            return false;
        }
        return getEntryAdapter().isPromotedOngoing();
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public final boolean isRemoved() {
        return this.mRemoved;
    }

    public final boolean isShowingExpanded() {
        if (!shouldShowPublic() && ((!this.mIsMinimized || isExpanded(false)) && isGroupRoot())) {
            return isGroupExpanded();
        }
        if (this.mEnableNonGroupedNotificationExpand) {
            return this.mPinnedStatus.isPinned() ? this.mExpandedWhenPinned : isExpanded(false);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean isSoundEffectsEnabled() {
        BooleanSupplier booleanSupplier;
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        return (statusBarStateController == null || !statusBarStateController.isDozing() || (booleanSupplier = this.mSecureStateProvider) == null || booleanSupplier.getAsBoolean()) && super.isSoundEffectsEnabled();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isSummaryWithChildren() {
        return this.mIsSummaryWithChildren;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final boolean isUseZoomRadius() {
        return this.mRowEx.getUseZoomRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final BaseViewBinder makeEx() {
        if (this.mRowEx == null) {
            OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = (OplusExpandableNotificationRowEx) DependencyEx.sDependency.createNewInstance(OplusExpandableNotificationRowEx.class);
            this.mRowEx = oplusExpandableNotificationRowEx;
            oplusExpandableNotificationRowEx.bind(this);
        }
        return this.mRowEx;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void markHeadsUpSeen() {
        updateBackgroundTint();
        this.mRowEx.updateExpandButtons(this.mPrivateLayout, isExpandable());
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void notifyHeightChanged(String str, boolean z) {
        ((OplusExpandableViewExImpl) this.mExpandableViewEx).invalidateResetPassCache(false);
        super.notifyHeightChanged(str, z);
        getShowingLayout().selectLayout(z || this.mIsUserSwipingToExpandRow, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void onAppearAnimationFinished(boolean z, boolean z2) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        anonymousClass2.this$0.mLogBufferLogger.logAppearAnimationFinished(this.mLoggingKey, z, z2);
        if (!z) {
            setHeadsUpAnimatingAway(false);
            return;
        }
        resetAllContentAlphas();
        setNotificationFaded(false);
        if (getEntry() == null || getEntry().getEx() == null) {
            return;
        }
        ((OplusNotificationEntryExImpl) getEntry().getEx()).setHeadsUpEnd();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void onAppearAnimationSkipped(boolean z) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        anonymousClass2.this$0.mLogBufferLogger.logAppearAnimationSkipped(this.mLoggingKey, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void onAppearAnimationStarted(boolean z) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        anonymousClass2.this$0.mLogBufferLogger.logAppearAnimationStarted(this.mLoggingKey, z);
    }

    public final void onAttachedChildrenCountChanged() {
        boolean z = this.mIsSummaryWithChildren;
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        boolean z2 = notificationChildrenContainer != null && notificationChildrenContainer.getNotificationChildCount() > 0;
        this.mIsSummaryWithChildren = z2;
        if (z2) {
            Trace.beginSection("ExpNotRow#onChildCountChanged (summary)");
        }
        if (!this.mIsSummaryWithChildren && z && (this.mEntryAdapter.getEntry() instanceof NotificationEntry)) {
            this.mRowEx.setNotificationTime(this.mPublicLayout, (NotificationEntry) this.mEntryAdapter.getEntry());
        }
        getShowingLayout().updateBackgroundColor(false);
        this.mPrivateLayout.updateExpandButtonsDuringLayout(isExpandable(), false);
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.mContainingNotification.getAttachedChildren().forEach(new NotificationChildrenContainer$$ExternalSyntheticLambda1());
        }
        updateChildrenVisibility();
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.requestRoundness(getTopRoundness(), getBottomRoundness(), FROM_PARENT, false);
        }
        ((OplusExpandableNotificationRowExImpl) this.mRowEx).updateEncryptPublicContentView();
        if (this.mIsSummaryWithChildren) {
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isChildInGroup()) {
            requestRoundnessReset(BASE_VALUE);
        } else {
            float f = this.mSmallRoundness;
            requestRoundness(f, f, BASE_VALUE);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = configuration.orientation;
        if (this.orientation != i) {
            resetTranslation();
            this.orientation = i;
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onConfigurationChanged();
        }
        NotificationInlineImageResolver notificationInlineImageResolver = this.mImageResolver;
        if (notificationInlineImageResolver != null) {
            notificationInlineImageResolver.mMaxImageWidth = notificationInlineImageResolver.getMaxImageWidth();
            notificationInlineImageResolver.mMaxImageHeight = notificationInlineImageResolver.getMaxImageHeight();
        }
        BigPictureIconManager bigPictureIconManager = this.mBigPictureIconManager;
        if (bigPictureIconManager != null) {
            bigPictureIconManager.updateMaxImageSizes();
        }
    }

    public final void onDensityOrFontScaleChanged() {
        this.mAlwaysRoundBothCorners = getResources().getBoolean(com.android.systemui.R.bool.config_clipNotificationsToOutline);
        float fCalculateMaxRadius = calculateMaxRadius();
        RoundableState roundableState = ((ExpandableOutlineView) this).mRoundableState;
        if (roundableState == null) {
            ((ExpandableOutlineView) this).mRoundableState = new RoundableState(this, this, fCalculateMaxRadius);
        } else {
            roundableState.setMaxRadius(fCalculateMaxRadius);
        }
        setClipToOutline(this.mAlwaysRoundBothCorners);
        applyRoundnessAndInvalidate();
        initDimens$1();
        initBackground();
        reInflateViews();
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.dispatchConfigurationChanged(getResources().getConfiguration());
            this.mChildrenContainer.mOverlayEx.onDensityOrFontScaleChanged();
        }
    }

    public final void onExpandedByGesture(boolean z) {
        this.mMetricsLogger.action(isGroupRoot() ? 410 : 409, z);
    }

    public final void onExpansionChanged(boolean z, boolean z2) {
        boolean zIsExpanded = (!this.mIsSummaryWithChildren || (this.mIsMinimized && !z2)) ? isExpanded(false) : isGroupExpanded();
        if (zIsExpanded != z2) {
            updateShelfIconColor();
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                anonymousClass2.this$0.mStatsLogger.onNotificationExpansionChanged(this.mLoggingKey, zIsExpanded, getViewState().location, z);
            }
            if (this.mIsSummaryWithChildren) {
                NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
                if (notificationChildrenContainer.mIsMinimized) {
                    boolean z3 = notificationChildrenContainer.mIsUserSwipingToExpandRow;
                    if (z3) {
                        notificationChildrenContainer.setUserSwipingToExpandRow(z3);
                    }
                    notificationChildrenContainer.updateHeaderVisibility(true);
                }
            }
            OnExpansionChangedListener onExpansionChangedListener = this.mExpansionChangedListener;
            if (onExpansionChangedListener != null) {
                ((ConversationNotificationManager.C16371) onExpansionChangedListener).onExpansionChanged(zIsExpanded);
            }
            if (AccessibilityManager.getInstance(((FrameLayout) this).mContext).isEnabled()) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(2048);
                accessibilityEventObtain.setContentChangeTypes(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR);
                sendAccessibilityEventUnchecked(accessibilityEventObtain);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void onFakeAppearAnimationFinished() {
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, android.view.View
    public final void onFinishInflate() {
        ArrayList arrayList;
        super.onFinishInflate();
        this.mRowEx.onFinishInflate(this);
        this.mPublicLayout = (NotificationContentView) findViewById(com.android.systemui.R.id.expandedPublic);
        NotificationContentView notificationContentView = (NotificationContentView) findViewById(com.android.systemui.R.id.expanded);
        this.mPrivateLayout = notificationContentView;
        NotificationContentView[] notificationContentViewArr = {notificationContentView, this.mPublicLayout};
        this.mLayouts = notificationContentViewArr;
        int i = 0;
        for (NotificationContentView notificationContentView2 : notificationContentViewArr) {
            notificationContentView2.setExpandClickListener(this.mExpandClickListener);
            notificationContentView2.setContainingNotification(this);
            this.mRowEx.updateContentHeight(notificationContentView2, notificationContentView2.getContentHeight(), getActualHeight());
        }
        ViewStub viewStub = (ViewStub) findViewById(com.android.systemui.R.id.notification_guts_stub);
        this.mGutsStub = viewStub;
        ExpandableNotificationRow$$ExternalSyntheticLambda4 expandableNotificationRow$$ExternalSyntheticLambda4 = new ExpandableNotificationRow$$ExternalSyntheticLambda4(i);
        expandableNotificationRow$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        viewStub.setOnInflateListener(expandableNotificationRow$$ExternalSyntheticLambda4);
        ViewStub viewStub2 = (ViewStub) findViewById(com.android.systemui.R.id.child_container_stub);
        this.mChildrenContainerStub = viewStub2;
        this.mRowEx.overlayChildContainerInflateFactory(viewStub2);
        ViewStub viewStub3 = this.mChildrenContainerStub;
        ExpandableNotificationRow$$ExternalSyntheticLambda4 expandableNotificationRow$$ExternalSyntheticLambda42 = new ExpandableNotificationRow$$ExternalSyntheticLambda4(1);
        expandableNotificationRow$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        viewStub3.setOnInflateListener(expandableNotificationRow$$ExternalSyntheticLambda42);
        this.mTranslateableViews = new ArrayList();
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            arrayList = this.mTranslateableViews;
            if (i2 >= childCount) {
                break;
            }
            arrayList.add(getChildAt(i2));
            i2++;
        }
        arrayList.remove(this.mChildrenContainerStub);
        this.mTranslateableViews.remove(this.mGutsStub);
        setDefaultFocusHighlightEnabled(false);
        if (this.mRowEx.getOplusStyle()) {
            this.mTranslateableViews.remove(this.mBackgroundNormal);
        }
        ExpandableOutlineView expandableOutlineView = (ExpandableOutlineView) ((OplusExpandableOutlineViewExImpl) this.mRowEx).getView();
        if (expandableOutlineView != null) {
            expandableOutlineView.requestRoundness(1.0f, 1.0f, OplusExpandableOutlineViewEx.Companion.getForceUpdateSource(), false);
        }
    }

    public final void onFinishedExpansionChange() {
        this.mRowEx.getClass();
        ExpandableNotificationRow$$ExternalSyntheticLambda2 expandableNotificationRow$$ExternalSyntheticLambda2 = new ExpandableNotificationRow$$ExternalSyntheticLambda2(1);
        expandableNotificationRow$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.mOverlayEx.onFinishedExpansionChange(expandableNotificationRow$$ExternalSyntheticLambda2);
            if (notificationChildrenContainer.mChildrenExpanded) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationChildrenContainer", " Force updateSummaryHeaderBlurRadius 0f");
            }
            notificationChildrenContainer.mExt.updateSummaryHeaderBlurRadius(0.0f);
        }
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        NotificationGuts.GutsContent gutsContent;
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        if (this.mLongPressListener == null) {
            z = false;
        } else if (areGutsExposed()) {
            NotificationGuts notificationGuts = this.mGuts;
            z = !((notificationGuts == null || (gutsContent = notificationGuts.mGutsContent) == null || !gutsContent.isLeavebehind()) ? false : true);
        } else {
            z = true;
        }
        if (z) {
            if (isPromotedOngoing()) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), getContext().getResources().getString(com.android.systemui.R.string.notification_promoted_ongoing_long_click)));
            } else {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
            }
        }
        accessibilityNodeInfo.setLongClickable(z);
        if (canViewBeDismissed()) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_DISMISS);
        }
        if (!isContentExpandable()) {
            accessibilityNodeInfo.setExpandedState(0);
        } else if (isShowingExpanded()) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
            accessibilityNodeInfo.setExpandedState(3);
        } else {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
            accessibilityNodeInfo.setExpandedState(1);
        }
        NotificationMenuRowPlugin provider = getProvider();
        if (provider != null && provider.getSnoozeMenuItem(getContext()) != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(com.android.systemui.R.id.action_snooze, getContext().getResources().getString(com.android.systemui.R.string.notification_menu_snooze_action)));
        }
        if (this.mIsBundle) {
            accessibilityNodeInfo.setContentDescription(getChildrenContainerNonNull().getBundleHeaderDescription());
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            this.mFalsingManager.isFalseTap(2);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return false;
        }
        doLongClickCallback(getWidth() / 2, getHeight() / 2);
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return super.onKeyUp(i, keyEvent);
        }
        if (keyEvent.isCanceled()) {
            return true;
        }
        performClick();
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection(appendTraceStyleTag("ExpNotRow#onLayout"));
        int intrinsicHeight = getIntrinsicHeight();
        super.onLayout(z, i, i2, i3, i4);
        if (intrinsicHeight != getIntrinsicHeight() && (intrinsicHeight != 0 || getActualHeight() > 0)) {
            notifyHeightChanged("ENR.onLayout", true);
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onParentHeightUpdate();
        }
        NotificationViewWrapper visibleNotificationViewWrapper = getVisibleNotificationViewWrapper();
        View icon = visibleNotificationViewWrapper == null ? null : visibleNotificationViewWrapper.getIcon();
        if (icon != null) {
            this.mIconTransformContentShift = icon.getHeight() + getRelativeTopPadding(icon);
        } else {
            this.mIconTransformContentShift = this.mContentShift;
        }
        LayoutListener layoutListener = this.mLayoutListener;
        if (layoutListener != null) {
            NotificationMenuRow notificationMenuRow = (NotificationMenuRow) layoutListener;
            notificationMenuRow.mIconsPlaced = false;
            notificationMenuRow.setMenuLocation();
            notificationMenuRow.mParent.setLayoutListener(null);
        }
        Trace.endSection();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int contentIntrinsicHeight;
        Trace.beginSection(appendTraceStyleTag("ExpNotRow#onMeasure"));
        super.onMeasure(i, i2);
        int extButtonExtraHeight = this.mRowEx.getExtButtonExtraHeight(this);
        if (extButtonExtraHeight > 0 && getMeasuredHeight() < (contentIntrinsicHeight = getContentIntrinsicHeight() + extButtonExtraHeight)) {
            setMeasuredDimension(getMeasuredWidth(), contentIntrinsicHeight);
        }
        Trace.endSection();
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginConnected(Plugin plugin, Context context) {
        NotificationMenuRowPlugin notificationMenuRowPlugin = (NotificationMenuRowPlugin) plugin;
        NotificationMenuRowPlugin notificationMenuRowPlugin2 = this.mMenuRow;
        boolean z = (notificationMenuRowPlugin2 == null || notificationMenuRowPlugin2.getMenuView() == null) ? false : true;
        if (z) {
            removeView(this.mMenuRow.getMenuView());
        }
        if (notificationMenuRowPlugin == null) {
            return;
        }
        this.mMenuRow = notificationMenuRowPlugin;
        if (notificationMenuRowPlugin.shouldUseDefaultMenuItems()) {
            ArrayList<NotificationMenuRowPlugin.MenuItem> arrayList = new ArrayList<>();
            arrayList.add(NotificationMenuRow.createConversationItem(((FrameLayout) this).mContext));
            arrayList.add(NotificationMenuRow.createPartialConversationItem(((FrameLayout) this).mContext));
            arrayList.add(NotificationMenuRow.createInfoItem(((FrameLayout) this).mContext));
            arrayList.add(NotificationMenuRow.createSnoozeItem(((FrameLayout) this).mContext));
            this.mMenuRow.setMenuItems(arrayList);
        }
        if (z) {
            createMenu();
        }
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginDisconnected(Plugin plugin) {
        boolean z = this.mMenuRow.getMenuView() != null;
        this.mMenuRow = new NotificationMenuRow(((FrameLayout) this).mContext, this.mNotificationActivityStarter);
        if (z) {
            createMenu();
        }
    }

    public final boolean onRequestSendAccessibilityEventInternal(View view, AccessibilityEvent accessibilityEvent) {
        if (super.onRequestSendAccessibilityEventInternal(view, accessibilityEvent)) {
            try {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                onInitializeAccessibilityEvent(accessibilityEventObtain);
                dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
                accessibilityEvent.appendRecord(accessibilityEventObtain);
                return true;
            } catch (IllegalArgumentException e) {
                Log.e("ExpandableNotifRow", "Failed to record accessibility event", e);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || !isChildInGroup() || isGroupExpanded() || isBundledSummaryClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void onUiModeChanged() {
        if (this.mIsBundle) {
            updateBackgroundColorsOfSelf();
        } else {
            this.mUpdateSelfBackgroundOnUpdate = true;
        }
        reInflateViews();
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            Iterator<ExpandableNotificationRow> it = notificationChildrenContainer.getAttachedChildren().iterator();
            while (it.hasNext()) {
                it.next().onUiModeChanged();
            }
            this.mChildrenContainer.mOverlayEx.onUiModeChanged();
        }
    }

    public final boolean performAccessibilityActionInternal(int i, Bundle bundle) {
        NotificationMenuRowPlugin provider;
        if (!super.performAccessibilityActionInternal(i, bundle)) {
            if (i == 32) {
                doLongClickCallback(getWidth() / 2, getHeight() / 2);
                return true;
            }
            if (i == 262144 || i == 524288) {
                this.mExpandClickListener.onClick(this);
                return true;
            }
            if (i == 1048576) {
                performDismiss(true);
                return true;
            }
            if (i != com.android.systemui.R.id.action_snooze || (provider = getProvider()) == null) {
                return false;
            }
            NotificationMenuRowPlugin.MenuItem snoozeMenuItem = provider.getSnoozeMenuItem(getContext());
            if (snoozeMenuItem != null) {
                int width = getWidth() / 2;
                int height = getHeight() / 2;
                LongPressListener longPressListener = this.mLongPressListener;
                if (longPressListener != null) {
                    longPressListener.onLongPress(this, width, height, snoozeMenuItem);
                }
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        anonymousClass2.this$0.mLogBufferLogger.logStartAppearAnimation(this.mLoggingKey, true);
        super.performAddAnimation(j, j2, z, z2, runnable);
    }

    public final void performDismiss(boolean z) {
        List<ExpandableNotificationRow> attachedChildren;
        int iIndexOf;
        this.mMetricsLogger.count("notification_dismissed", 1);
        this.mDismissed = true;
        this.mRefocusOnDismiss = z;
        if (!this.mIsBundle) {
            setLongPressListener(null);
            setDragController(null);
        }
        if (this.mIsBundle) {
            this.mIsSystemExpanded = false;
        }
        this.mGroupParentWhenDismissed = this.mNotificationParent;
        this.mChildAfterViewWhenDismissed = null;
        if (isChildInGroup() && (iIndexOf = (attachedChildren = this.mNotificationParent.getAttachedChildren()).indexOf(this)) != -1 && iIndexOf < attachedChildren.size() - 1) {
            this.mChildAfterViewWhenDismissed = attachedChildren.get(iIndexOf + 1);
        }
        if (!this.mDismissibilityProvider.isDismissable(getKey()) || this.mOnUserInteractionCallback == null) {
            return;
        }
        Runnable runnableRegisterFutureDismissal = getEntryAdapter().registerFutureDismissal();
        if (runnableRegisterFutureDismissal != null) {
            this.mRowEx.post(runnableRegisterFutureDismissal);
        }
        ((OplusExpandableNotificationRowExImpl) this.mRowEx).onRemoveNotification();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final long performRemoveAnimation(final long j, long j2, final float f, final boolean z, final boolean z2, final Runnable runnable, final Runnable runnable2, final AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        anonymousClass2.this$0.mLogBufferLogger.logStartAppearAnimation(this.mLoggingKey, false);
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin == null || !notificationMenuRowPlugin.isMenuVisible()) {
            super.performRemoveAnimation(j, 0L, f, z, z2, runnable, runnable2, animatorListenerAdapter, clipSide);
            return 0L;
        }
        Animator translateViewAnimator = getTranslateViewAnimator(0.0f, null);
        translateViewAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ExpandableNotificationRow.access$001(ExpandableNotificationRow.this, j, f, z, z2, runnable2, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                runnable.run();
            }
        });
        translateViewAnimator.start();
        return translateViewAnimator.getDuration();
    }

    public final void reInflateViews() {
        Trace.beginSection("ExpandableNotificationRow#reInflateViews");
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.initDimens$1$1();
            for (int i = 0; i < ((ArrayList) notificationChildrenContainer.mDividers).size(); i++) {
                View view = (View) ((ArrayList) notificationChildrenContainer.mDividers).get(i);
                int iIndexOfChild = notificationChildrenContainer.indexOfChild(view);
                notificationChildrenContainer.removeView(view);
                View viewInflateDivider = notificationChildrenContainer.inflateDivider();
                notificationChildrenContainer.addView(viewInflateDivider, iIndexOfChild);
                notificationChildrenContainer.mDividers.set(i, viewInflateDivider);
            }
            notificationChildrenContainer.mExt.recreateOplusNotificationHeader(notificationChildrenContainer, notificationChildrenContainer.mHeaderClickListener, notificationChildrenContainer.mChildrenExpanded);
            notificationChildrenContainer.mOverlayEx.clearAndRefreshOverlayContent("Container#reInflateViews");
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null) {
            int iIndexOfChild2 = indexOfChild(notificationGuts);
            removeView(notificationGuts);
            NotificationGuts notificationGuts2 = (NotificationGuts) LayoutInflater.from(((FrameLayout) this).mContext).inflate(com.android.systemui.R.layout.notification_guts, (ViewGroup) this, false);
            this.mGuts = notificationGuts2;
            notificationGuts2.setVisibility(notificationGuts.mExposed ? 0 : 8);
            addView(this.mGuts, iIndexOfChild2);
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        View menuView = notificationMenuRowPlugin == null ? null : notificationMenuRowPlugin.getMenuView();
        if (menuView != null) {
            int iIndexOfChild3 = indexOfChild(menuView);
            removeView(menuView);
            this.mMenuRow.createMenu(this);
            this.mMenuRow.setAppName(this.mAppName);
            addView(this.mMenuRow.getMenuView(), iIndexOfChild3);
        }
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.mMinContractedHeight = notificationContentView.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.min_notification_layout_height);
            notificationContentView.mMinSingleLineHeight = notificationContentView.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.conversation_single_line_face_pile_size);
        }
        ((OplusExpandableNotificationRowExImpl) this.mRowEx).reInflateViews();
        if (getEntryAdapter().isViewBacked()) {
            this.mEntryAdapter.prepareForInflation();
            getEntryAdapter().markForReinflation(this.mRowContentBindStage);
            NotificationRebindingTracker.RebindFinishedCallback rebindFinishedCallbackTrackRebinding = this.mRebindingTracker.trackRebinding(getKey());
            EntryAdapter entryAdapter = getEntryAdapter();
            RowContentBindStage rowContentBindStage = this.mRowContentBindStage;
            ExpandableNotificationRow$$ExternalSyntheticLambda11 expandableNotificationRow$$ExternalSyntheticLambda11 = new ExpandableNotificationRow$$ExternalSyntheticLambda11();
            expandableNotificationRow$$ExternalSyntheticLambda11.f$0 = this;
            expandableNotificationRow$$ExternalSyntheticLambda11.f$1 = rebindFinishedCallbackTrackRebinding;
            VarHandle.storeStoreFence();
            entryAdapter.requestRebind(rowContentBindStage, expandableNotificationRow$$ExternalSyntheticLambda11);
            Trace.endSection();
        }
    }

    public final void removeChildNotification(ExpandableNotificationRow expandableNotificationRow) {
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            if (this.mRowEx.shouldUpdateBackgroundWhenRemove(notificationChildrenContainer)) {
                updateBackgroundForGroupState();
            }
            this.mChildrenContainer.removeNotification(expandableNotificationRow);
            expandableNotificationRow.setKeepInParentForDismissAnimation(false);
            ExpandableOutlineView expandableOutlineView = (ExpandableOutlineView) ((OplusExpandableOutlineViewExImpl) expandableNotificationRow.mRowEx).getView();
            if (expandableOutlineView != null) {
                expandableOutlineView.requestRoundness(1.0f, 1.0f, OplusExpandableOutlineViewEx.Companion.getForceUpdateSource(), false);
            }
        }
        onAttachedChildrenCountChanged();
        expandableNotificationRow.setIsChildInGroup(null, false);
        NotificationChildrenContainer notificationChildrenContainer2 = this.mChildrenContainer;
        if (notificationChildrenContainer2 != null) {
            notificationChildrenContainer2.mOverlayEx.onChildRemove();
        }
    }

    public final void removeChildrenWithKeepInParent() {
        if (this.mChildrenContainer == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mChildrenContainer.getAttachedChildren());
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) obj;
            if (expandableNotificationRow.mKeepInParentForDismissAnimation) {
                this.mChildrenContainer.removeNotification(expandableNotificationRow);
                expandableNotificationRow.setIsChildInGroup(null, false);
                expandableNotificationRow.setKeepInParentForDismissAnimation(false);
                ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
                if (anonymousClass2 != null) {
                    anonymousClass2.this$0.mLogBufferLogger.logKeepInParentChildDetached(expandableNotificationRow.getLoggingKey(), this.mLoggingKey);
                }
                z = true;
            }
        }
        if (z) {
            onAttachedChildrenCountChanged();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void removeFromTransientContainer() {
        ViewGroup transientContainer = getTransientContainer();
        ViewParent parent = getParent();
        if (transientContainer == null || transientContainer != parent) {
            super.removeFromTransientContainer();
            return;
        }
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        if (anonymousClass2 != null) {
            NotificationRowLogger notificationRowLogger = anonymousClass2.this$0.mLogBufferLogger;
            if (transientContainer instanceof NotificationChildrenContainer) {
                notificationRowLogger.logRemoveTransientFromContainer(this.mLoggingKey, ((NotificationChildrenContainer) transientContainer).getContainingNotification().getLoggingKey());
            } else {
                boolean z = transientContainer instanceof NotificationStackScrollLayout;
                String str = this.mLoggingKey;
                if (z) {
                    notificationRowLogger.logRemoveTransientFromNssl(str);
                } else {
                    notificationRowLogger.logRemoveTransientFromViewGroup(str, transientContainer);
                }
            }
        }
        super.removeFromTransientContainer();
    }

    public final void removeTransientView(View view) {
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                anonymousClass2.this$0.mLogBufferLogger.logRemoveTransientRow(expandableNotificationRow.getLoggingKey(), this.mLoggingKey);
            }
        }
        super.removeTransientView(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public final void reset() {
        this.mShowingPublicInitialized = false;
        this.mDismissed = false;
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if ((notificationMenuRowPlugin == null || !notificationMenuRowPlugin.isMenuVisible()) && this.mRowEx.isAllowResetTranslation(this.mMenuRow)) {
            resetTranslation();
        }
        ExpandableView.OnHeightChangedListener onHeightChangedListener = this.mOnHeightChangedListener;
        if (onHeightChangedListener != null) {
            onHeightChangedListener.onReset(this);
        }
        requestLayout();
        setTargetPoint(null);
        if (this.mIsBundle) {
            this.mIsSystemExpanded = false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void resetAllContentAlphas() {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        anonymousClass2.this$0.mLogBufferLogger.logResetAllContentAlphas(this.mLoggingKey);
        this.mPrivateLayout.setAlpha(1.0f);
        this.mPrivateLayout.setLayerType(0, null);
        this.mPublicLayout.setAlpha(1.0f);
        this.mPublicLayout.setLayerType(0, null);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setAlpha(1.0f);
            this.mChildrenContainer.setLayerType(0, null);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.SwipeableView
    public final void resetTranslation() {
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
        if (this.mDismissUsingRowTranslationX) {
            setTranslationX(0.0f);
        } else if (this.mTranslateableViews != null) {
            if (PhysicsAnimator.getInstance(this).isRunning()) {
                PhysicsAnimator.getInstance(this).cancel();
            }
            for (int i = 0; i < this.mTranslateableViews.size(); i++) {
                ((View) this.mTranslateableViews.get(i)).setTranslationX(0.0f);
            }
            invalidateOutline();
            StatusBarIconView shelfIcon = getShelfIcon();
            if (shelfIcon != null) {
                shelfIcon.setScrollX(0);
            }
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null) {
            notificationMenuRowPlugin.resetMenu();
        }
    }

    public final void resetUserExpansion() {
        boolean zIsExpanded = isExpanded(false);
        this.mHasUserChangedExpansion = false;
        this.mUserExpanded = false;
        if (zIsExpanded != isExpanded(false)) {
            if (this.mIsSummaryWithChildren) {
                NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
                if (notificationChildrenContainer.mIsMinimized) {
                    boolean z = notificationChildrenContainer.mIsUserSwipingToExpandRow;
                    if (z) {
                        notificationChildrenContainer.setUserSwipingToExpandRow(z);
                    }
                    notificationChildrenContainer.updateHeaderVisibility(true);
                }
            }
            notifyHeightChanged("ENR.resetUserExpansion", false);
        }
        updateShelfIconColor();
    }

    public void setAboveShelf(boolean z) {
    }

    public void setAboveShelfChangedListener(AboveShelfChangedListener aboveShelfChangedListener) {
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setActualHeight(int i, boolean z) {
        ViewGroup viewGroup;
        boolean z2 = i != getActualHeight();
        super.setActualHeight(i, z);
        if (z2 && this.mRemoved && (viewGroup = (ViewGroup) getParent()) != null) {
            viewGroup.invalidate();
        }
        if (z2) {
            OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = this.mRowEx;
            oplusExpandableNotificationRowEx.updateDragViewLocation(oplusExpandableNotificationRowEx.getDragView(), i, this);
            this.mRowEx.onExtButtonActualHeightChanged(this);
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null && notificationGuts.mExposed) {
            notificationGuts.setActualHeight(i);
            return;
        }
        int extButtonExtraHeight = i - this.mRowEx.getExtButtonExtraHeight(this);
        if (extButtonExtraHeight < 0) {
            extButtonExtraHeight = i;
        }
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.setContentHeight(extButtonExtraHeight);
        }
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.setActualHeight(extButtonExtraHeight);
        }
        NotificationGuts notificationGuts2 = this.mGuts;
        if (notificationGuts2 != null) {
            notificationGuts2.setActualHeight(i);
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onParentHeightUpdate();
        }
        if (this.mOnIntrinsicHeightReachedRunnable == null || getActualHeight() != getIntrinsicHeight()) {
            return;
        }
        this.mOnIntrinsicHeightReachedRunnable.run();
        this.mOnIntrinsicHeightReachedRunnable = null;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setActualHeightAnimating(boolean z) {
        NotificationContentView notificationContentView = this.mPrivateLayout;
        if (notificationContentView != null) {
            notificationContentView.setContentHeightAnimating(z);
        }
    }

    public void setAnimationRunning(boolean z) {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            if (notificationContentView != null) {
                notificationContentView.setContentAnimationRunning(z);
                View contractedChild = notificationContentView.getContractedChild();
                View expandedChild = notificationContentView.getExpandedChild();
                View headsUpChild = notificationContentView.getHeadsUpChild();
                setIconAnimationRunningForChild(contractedChild, z);
                setIconAnimationRunningForChild(expandedChild, z);
                setIconAnimationRunningForChild(headsUpChild, z);
            }
        }
        if (this.mIsSummaryWithChildren) {
            NotificationViewWrapper notificationViewWrapper = this.mChildrenContainer.getNotificationViewWrapper();
            if (notificationViewWrapper != null) {
                setIconAnimationRunningForChild(notificationViewWrapper.getIcon(), z);
            }
            NotificationViewWrapper minimizedGroupHeaderWrapper = this.mChildrenContainer.getMinimizedGroupHeaderWrapper();
            if (minimizedGroupHeaderWrapper != null) {
                setIconAnimationRunningForChild(minimizedGroupHeaderWrapper.getIcon(), z);
            }
            List<ExpandableNotificationRow> attachedChildren = this.mChildrenContainer.getAttachedChildren();
            for (int i = 0; i < attachedChildren.size(); i++) {
                attachedChildren.get(i).setAnimationRunning(z);
            }
        }
        this.mAnimationRunning = z;
    }

    @VisibleForTesting
    public void setAutomationBackgroundEnabled(boolean z) {
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public void setBackgroundTintColor(int i) {
        EntryAdapter entryAdapter = this.mEntryAdapter;
        if (entryAdapter != null ? entryAdapter.isColorized() : false) {
            i = ColorUtils.setAlphaComponent(i, 255);
        } else if (this.mBgTint == 0) {
            i = this.mOpaqueColor;
        }
        super.setBackgroundTintColor(i);
        NotificationContentView showingLayout = getShowingLayout();
        if (showingLayout != null) {
            showingLayout.setBackgroundTintColor(i);
        }
    }

    public void setBigPictureIconManager(BigPictureIconManager bigPictureIconManager) {
        this.mBigPictureIconManager = bigPictureIconManager;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setBottomOverlap(int i) {
        if (this.mExpandAnimationRunning || i == this.mBottomOverlap) {
            return;
        }
        super.setBottomOverlap(i);
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.setBottomOverlap(i);
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null) {
            notificationGuts.setBottomOverlap(i);
        }
    }

    public void setBubbleClickListener(View.OnClickListener onClickListener) {
        this.mBubbleClickListener = onClickListener;
        NotificationContentView notificationContentView = this.mPrivateLayout;
        notificationContentView.applyBubbleAction(notificationContentView.mExpandedChild);
        NotificationContentView notificationContentView2 = this.mPublicLayout;
        notificationContentView2.applyBubbleAction(notificationContentView2.mExpandedChild);
    }

    public void setBundleHeaderView(ComposeView composeView) {
        getChildrenContainerNonNull().setBundleHeaderView(composeView);
    }

    public void setBundleHeaderViewModel(BundleHeaderViewModel bundleHeaderViewModel) {
        getChildrenContainerNonNull().setBundleHeaderViewModel(bundleHeaderViewModel);
        updateBackgroundForGroupState();
    }

    @VisibleForTesting
    public void setChildrenContainer(NotificationChildrenContainer notificationChildrenContainer) {
        this.mChildrenContainer = notificationChildrenContainer;
    }

    public void setChildrenExpanded(boolean z) {
        this.mRowEx.prepareExtButtonForGroupExpansion(this, z);
        this.mChildrenExpanded = z;
        this.mRowEx.setChildrenExpandedAnimating(true);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setChildrenExpanded(z);
            if (this.mIsBundle) {
                Iterator<ExpandableNotificationRow> it = this.mChildrenContainer.getAttachedChildren().iterator();
                while (it.hasNext()) {
                    it.next().updateClickAndFocus();
                }
            }
        }
        updateBackgroundForGroupState();
        updateClickAndFocus();
    }

    public void setChronometerRunning(boolean z) {
        this.mLastChronometerRunning = z;
        setChronometerRunning(this.mPrivateLayout, z);
        setChronometerRunning(this.mPublicLayout, z);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            List<ExpandableNotificationRow> attachedChildren = notificationChildrenContainer.getAttachedChildren();
            for (int i = 0; i < attachedChildren.size(); i++) {
                attachedChildren.get(i).setChronometerRunning(z);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipBottomAmount(int i) {
        if (this.mExpandAnimationRunning) {
            return;
        }
        if (i != this.mClipBottomAmount) {
            super.setClipBottomAmount(i);
            for (NotificationContentView notificationContentView : this.mLayouts) {
                notificationContentView.setClipBottomAmount(i);
            }
            NotificationGuts notificationGuts = this.mGuts;
            if (notificationGuts != null) {
                notificationGuts.setClipBottomAmount(i);
            }
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer == null || this.mChildIsExpanding) {
            return;
        }
        notificationChildrenContainer.setClipBottomAmount(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipToActualHeight(boolean z) {
        boolean z2 = true;
        super.setClipToActualHeight(z || this.mIsUserSwipingToExpandRow);
        NotificationContentView showingLayout = getShowingLayout();
        if (!z && !this.mIsUserSwipingToExpandRow) {
            z2 = false;
        }
        showingLayout.setClipToActualHeight(z2);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipTopAmount(int i) {
        if (getClipTopAmount() == i) {
            return;
        }
        super.setClipTopAmount(i);
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.setClipTopAmount(i);
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null) {
            notificationGuts.setClipTopAmount(i);
        }
    }

    public void setContentAlpha(float f) {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.setAlpha(f);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setContentAlpha(f);
        }
    }

    public final void setDismissUsingRowTranslationX(boolean z, boolean z2) {
        if (z2 || z != this.mDismissUsingRowTranslationX) {
            float translation = getTranslation();
            if (translation != 0.0f) {
                setTranslation(0.0f);
            }
            this.mDismissUsingRowTranslationX = z;
            if (translation != 0.0f) {
                setTranslation(translation);
            }
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            if (notificationChildrenContainer != null) {
                List<ExpandableNotificationRow> attachedChildren = notificationChildrenContainer.getAttachedChildren();
                for (int i = 0; i < attachedChildren.size(); i++) {
                    attachedChildren.get(i).setDismissUsingRowTranslationX(z, z2);
                }
            }
        }
    }

    public void setDragController(ExpandableNotificationRowDragController expandableNotificationRowDragController) {
        this.mDragController = expandableNotificationRowDragController;
    }

    @VisibleForTesting
    public void setEntryAdapter(EntryAdapter entryAdapter) {
        this.mEntryAdapter = entryAdapter;
    }

    public void setExpandAnimationRunning(boolean z) {
        this.mRowEx.setWillLaunchActivity(z);
        if (z) {
            setAboveShelf(true);
            this.mExpandAnimationRunning = true;
            getViewState().cancelAnimations(this);
            this.mNotificationLaunchHeight = Math.max(1, getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.z_distance_between_notifications)) * 4;
        } else {
            this.mExpandAnimationRunning = false;
            setAboveShelf(false);
            setVisibility(0);
            NotificationGuts notificationGuts = this.mGuts;
            if (notificationGuts != null) {
                notificationGuts.setAlpha(1.0f);
            }
            resetAllContentAlphas();
            setExtraWidthForClipping(0.0f);
            ExpandableNotificationRow expandableNotificationRow = this.mNotificationParent;
            if (expandableNotificationRow != null) {
                expandableNotificationRow.setExtraWidthForClipping(0.0f);
                this.mNotificationParent.setMinimumHeightForClipping(0);
            }
        }
        ExpandableNotificationRow expandableNotificationRow2 = this.mNotificationParent;
        if (expandableNotificationRow2 != null) {
            expandableNotificationRow2.setChildIsExpanding(this.mExpandAnimationRunning);
        }
        updateChildrenVisibility();
        updateClipping$1();
        this.mBackgroundNormal.setExpandAnimationRunning(z);
    }

    public void setExpandable(boolean z) {
        this.mExpandable = z;
        this.mPrivateLayout.updateExpandButtonsDuringLayout(isExpandable(), false);
    }

    public void setExpandingClipPath(Path path) {
        this.mExpandingClipPath = path;
        invalidate();
    }

    public void setGroupExpansionChanging(boolean z) {
        this.mGroupExpansionChanging = z;
    }

    public void setGroupHeader(NotificationHeaderView notificationHeaderView) {
        NotificationChildrenContainer childrenContainerNonNull = getChildrenContainerNonNull();
        childrenContainerNonNull.mHeaderClickListener = this.mExpandClickListener;
        NotificationHeaderView notificationHeaderView2 = childrenContainerNonNull.mGroupHeader;
        if (notificationHeaderView2 != null) {
            childrenContainerNonNull.removeView(notificationHeaderView2);
            childrenContainerNonNull.mGroupHeader = null;
            childrenContainerNonNull.mGroupHeaderWrapper = null;
        }
        if (notificationHeaderView != null) {
            childrenContainerNonNull.mGroupHeader = notificationHeaderView;
            childrenContainerNonNull.mExt.applyCollapsedGroupHeaderExpandButton(notificationHeaderView);
            childrenContainerNonNull.mGroupHeader.setOnClickListener(childrenContainerNonNull.mHeaderClickListener);
            childrenContainerNonNull.updateHeaderTouchability();
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) NotificationViewWrapper.wrap(childrenContainerNonNull.getContext(), childrenContainerNonNull.mGroupHeader, childrenContainerNonNull.mContainingNotification);
            childrenContainerNonNull.mGroupHeaderWrapper = notificationHeaderViewWrapper;
            NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda0 = new NotificationChildrenContainer$$ExternalSyntheticLambda0();
            notificationChildrenContainer$$ExternalSyntheticLambda0.f$0 = childrenContainerNonNull;
            VarHandle.storeStoreFence();
            notificationHeaderViewWrapper.setOnRoundnessChangedListener(notificationChildrenContainer$$ExternalSyntheticLambda0);
            childrenContainerNonNull.mExt.initLabel(childrenContainerNonNull.mGroupHeaderWrapper);
            childrenContainerNonNull.addView((View) childrenContainerNonNull.mGroupHeader, 0);
            childrenContainerNonNull.invalidate();
            childrenContainerNonNull.mGroupHeaderWrapper.setExpanded(childrenContainerNonNull.mChildrenExpanded);
            childrenContainerNonNull.mGroupHeaderWrapper.onContentUpdated(childrenContainerNonNull.mContainingNotification);
            childrenContainerNonNull.updateGroupOverflow();
            childrenContainerNonNull.resetHeaderVisibilityIfNeeded(childrenContainerNonNull.mGroupHeader, childrenContainerNonNull.showingAsLowPriority() ? childrenContainerNonNull.mMinimizedGroupHeader : childrenContainerNonNull.mGroupHeader);
            childrenContainerNonNull.updateHeaderVisibility(false);
            childrenContainerNonNull.mContainingNotification.getAttachedChildren().forEach(new NotificationChildrenContainer$$ExternalSyntheticLambda1());
            childrenContainerNonNull.mExt.recreateOplusNotificationHeader(childrenContainerNonNull, childrenContainerNonNull.mHeaderClickListener, childrenContainerNonNull.mChildrenExpanded);
            Trace.endSection();
        }
        updateBackgroundForGroupState();
    }

    public void setGutsView(NotificationMenuRowPlugin.MenuItem menuItem) {
        if (getGuts() != null) {
            Object gutsContent = menuItem.getGutsContent();
            if (gutsContent instanceof NotificationGuts.GutsContent) {
                getGuts().setGutsContent((NotificationGuts.GutsContent) gutsContent);
            }
        }
    }

    public void setHasStatusBarChipDuringHeadsUpAnimation(boolean z) {
        this.mHasStatusBarChipDuringHeadsUpAnimation = z;
    }

    public void setHeaderVisibleAmount(float f) {
        if (this.mHeaderVisibleAmount != f) {
            this.mHeaderVisibleAmount = f;
            for (NotificationContentView notificationContentView : this.mLayouts) {
                notificationContentView.setHeaderVisibleAmount(f);
            }
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            if (notificationChildrenContainer != null) {
                notificationChildrenContainer.setHeaderVisibleAmount(f);
            }
            notifyHeightChanged("setHeaderVisibleAmount", false);
        }
    }

    public void setHeadsUp(boolean z) {
        int intrinsicHeight = getIntrinsicHeight();
        this.mIsHeadsUp = z;
        this.mPrivateLayout.setHeadsUp(z);
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.updateGroupOverflow();
            this.mRowEx.updateLayoutExpanded(true, this.mIsSummaryWithChildren, this.mGroupExpansionManager, this.mEntryAdapter);
        }
        if (intrinsicHeight != getIntrinsicHeight()) {
            notifyHeightChanged("ENR.setHeadsUp", false);
        }
        updateBackgroundTint();
    }

    public void setHeadsUpAnimatingAway(boolean z) {
        Consumer consumer;
        ExpandableNotificationRow expandableNotificationRow;
        boolean z2 = z != this.mHeadsupDisappearRunning;
        this.mHeadsupDisappearRunning = z;
        if (z2 && (expandableNotificationRow = (ExpandableNotificationRow) ((OplusExpandableNotificationRowExImpl) this.mRowEx).getView()) != null) {
            expandableNotificationRow.mRowEx.setBoostFrameRate(z);
        }
        this.mPrivateLayout.setHeadsUpAnimatingAway(z);
        if (z2 && (consumer = this.mHeadsUpAnimatingAwayListener) != null) {
            consumer.accept(Boolean.valueOf(z));
        }
        updateBackgroundTint();
    }

    public void setHeadsUpAnimatingAwayListener(Consumer<Boolean> consumer) {
        this.mHeadsUpAnimatingAwayListener = consumer;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setHideSensitive(boolean z, boolean z2, long j, long j2) {
        if (getVisibility() == 8) {
            return;
        }
        boolean z3 = this.mShowingPublic;
        int i = 0;
        boolean z4 = this.mSensitive && z;
        this.mShowingPublic = z4;
        boolean z5 = z4 || this.mRowEx.getShouldEncrypted();
        this.mShowingPublic = z5;
        boolean z6 = z5 == z3;
        if (this.mShowingPublicInitialized && z6) {
            return;
        }
        boolean z7 = z5 && z6;
        float f = 0.0f;
        if (!z2 || z7) {
            boolean z8 = getShowingLayout().getAlpha() == 0.0f;
            if (this.mShowingPublic != z3 || z8) {
                this.mPublicLayout.animate().cancel();
                this.mPrivateLayout.animate().cancel();
                NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
                if (notificationChildrenContainer != null) {
                    notificationChildrenContainer.animate().cancel();
                }
                resetAllContentAlphas();
            } else {
                this.mLogger.this$0.mLogBufferLogger.logSkipResetAllContentAlphas(this.mLoggingKey);
            }
            this.mPublicLayout.setVisibility(this.mShowingPublic ? 0 : 4);
            updateChildrenVisibility();
        } else {
            View[] viewArr = this.mIsSummaryWithChildren ? new View[]{this.mChildrenContainer} : new View[]{this.mPrivateLayout};
            View[] viewArr2 = {this.mPublicLayout};
            View[] viewArr3 = z5 ? viewArr : viewArr2;
            if (z5) {
                viewArr = viewArr2;
            }
            long j3 = (j2 / 10) / 2;
            long j4 = (j2 / 3) + j3;
            long j5 = j3 + (j2 - j4);
            int length = viewArr3.length;
            int i2 = 0;
            while (i2 < length) {
                View view = viewArr3[i2];
                view.setVisibility(0);
                view.animate().cancel();
                ViewPropertyAnimator duration = view.animate().alpha(f).setStartDelay(j).setDuration(j4);
                ExpandableNotificationRow$$ExternalSyntheticLambda1 expandableNotificationRow$$ExternalSyntheticLambda1 = new ExpandableNotificationRow$$ExternalSyntheticLambda1(i);
                expandableNotificationRow$$ExternalSyntheticLambda1.f$0 = this;
                expandableNotificationRow$$ExternalSyntheticLambda1.f$1 = view;
                VarHandle.storeStoreFence();
                duration.withEndAction(expandableNotificationRow$$ExternalSyntheticLambda1);
                i2++;
                f = 0.0f;
            }
            for (View view2 : viewArr) {
                view2.setVisibility(0);
                view2.setAlpha(0.0f);
                view2.animate().cancel();
                view2.animate().alpha(1.0f).setStartDelay((j + j2) - j5).setDuration(j5);
            }
        }
        getShowingLayout().updateBackgroundColor(z2);
        this.mRowEx.updateLayoutExpanded(this.mShowingPublic, this.mIsSummaryWithChildren, this.mGroupExpansionManager, this.mEntryAdapter);
        this.mPrivateLayout.updateExpandButtonsDuringLayout(isExpandable(), false);
        updateBackgroundForGroupState();
        updateShelfIconColor();
        this.mShowingPublicInitialized = true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setHideSensitiveForIntrinsicHeight(boolean z) {
        this.mHideSensitiveForIntrinsicHeight = z;
        if (this.mIsSummaryWithChildren) {
            List<ExpandableNotificationRow> attachedChildren = this.mChildrenContainer.getAttachedChildren();
            for (int i = 0; i < attachedChildren.size(); i++) {
                attachedChildren.get(i).setHideSensitiveForIntrinsicHeight(z);
            }
        }
    }

    @VisibleForTesting
    public void setIgnoreLockscreenConstraints(boolean z) {
        this.mIgnoreLockscreenConstraints = z;
    }

    public void setInitializationTime(long j) {
        if (this.initializationTime == -1) {
            this.initializationTime = j;
        }
    }

    public final void setIsChildInGroup(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        ExpandableNotificationRow expandableNotificationRow2;
        if (this.mExpandAnimationRunning && !z && (expandableNotificationRow2 = this.mNotificationParent) != null) {
            expandableNotificationRow2.setChildIsExpanding(false);
            this.mNotificationParent.setExpandingClipPath(null);
            this.mNotificationParent.setExtraWidthForClipping(0.0f);
            this.mNotificationParent.setMinimumHeightForClipping(0);
        }
        if (this.mNotificationParent != null && !z) {
            setClipToActualHeight(true);
        }
        if (!z) {
            expandableNotificationRow = null;
        }
        this.mNotificationParent = expandableNotificationRow;
        this.mPrivateLayout.setIsChildInGroup(z);
        this.mPublicLayout.setIsChildInGroup(z);
        updateBackgroundForGroupState();
        updateClickAndFocus();
        if (this.mNotificationParent != null) {
            setOverrideTintColor(0.0f, 0);
            this.mNotificationParent.updateBackgroundForGroupState();
        }
        this.mBackgroundNormal.setBottomAmountClips(!isChildInGroup());
        if (isChildInGroup()) {
            requestRoundnessReset(BASE_VALUE);
        } else {
            float f = this.mSmallRoundness;
            requestRoundness(f, f, BASE_VALUE);
        }
    }

    public void setIsMinimized(boolean z) {
        if (this.mChildrenContainer != null) {
            z = false;
        }
        this.mIsMinimized = z;
        this.mPrivateLayout.setIsLowPriority(z);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setHeaderClickListener(this.mExpandClickListener);
            this.mChildrenContainer.setIsMinimized(z);
        }
    }

    public void setIsShowingAppIcon(boolean z) {
    }

    public void setJustClicked(boolean z) {
        this.mRowEx.setJustClicked(z);
        this.mJustClicked = z;
    }

    public void setKeepInParentForDismissAnimation(boolean z) {
        this.mKeepInParentForDismissAnimation = z;
    }

    public void setLabelKey(String str) {
        this.mRowEx.setLabelKey(str, this.mChildrenContainer, this.mChildrenContainerStub);
    }

    public void setLastAudiblyAlertedMs(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        boolean z = jCurrentTimeMillis < 30000;
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.setRecentlyAudiblyAlerted(z);
        }
        this.mPrivateLayout.setRecentlyAudiblyAlerted(z);
        this.mPublicLayout.setRecentlyAudiblyAlerted(z);
        removeCallbacks(this.mExpireRecentlyAlertedFlag);
        if (z) {
            postDelayed(this.mExpireRecentlyAlertedFlag, 30000 - jCurrentTimeMillis);
        }
    }

    public void setLaunchAnimationRunning(boolean z) {
        this.mLaunchAnimationRunning = z;
    }

    public void setLayoutListener(LayoutListener layoutListener) {
        this.mLayoutListener = layoutListener;
    }

    public void setLegacy(boolean z) {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.setLegacy(z);
        }
    }

    public void setLongPressListener(LongPressListener longPressListener) {
        this.mLongPressListener = longPressListener;
    }

    @VisibleForTesting
    public void setMagneticRowListener(MagneticRowListener magneticRowListener) {
        this.mMagneticRowListener = magneticRowListener;
    }

    public void setMinimizedGroupHeader(NotificationHeaderView notificationHeaderView) {
        NotificationChildrenContainer childrenContainerNonNull = getChildrenContainerNonNull();
        AnonymousClass1 anonymousClass1 = this.mExpandClickListener;
        NotificationHeaderView notificationHeaderView2 = childrenContainerNonNull.mMinimizedGroupHeader;
        if (notificationHeaderView2 != null) {
            childrenContainerNonNull.removeView(notificationHeaderView2);
            childrenContainerNonNull.mMinimizedGroupHeader = null;
            childrenContainerNonNull.mMinimizedGroupHeaderWrapper = null;
        }
        if (notificationHeaderView == null) {
            return;
        }
        childrenContainerNonNull.mMinimizedGroupHeader = notificationHeaderView;
        childrenContainerNonNull.mExt.applyCollapsedGroupHeaderExpandButton(notificationHeaderView);
        childrenContainerNonNull.mMinimizedGroupHeader.setOnClickListener(anonymousClass1);
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) NotificationViewWrapper.wrap(childrenContainerNonNull.getContext(), childrenContainerNonNull.mMinimizedGroupHeader, childrenContainerNonNull.mContainingNotification);
        childrenContainerNonNull.mMinimizedGroupHeaderWrapper = notificationHeaderViewWrapper;
        NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda0 = new NotificationChildrenContainer$$ExternalSyntheticLambda0();
        notificationChildrenContainer$$ExternalSyntheticLambda0.f$0 = childrenContainerNonNull;
        VarHandle.storeStoreFence();
        notificationHeaderViewWrapper.setOnRoundnessChangedListener(notificationChildrenContainer$$ExternalSyntheticLambda0);
        childrenContainerNonNull.addView((View) childrenContainerNonNull.mMinimizedGroupHeader, 0);
        childrenContainerNonNull.invalidate();
        childrenContainerNonNull.mMinimizedGroupHeaderWrapper.onContentUpdated(childrenContainerNonNull.mContainingNotification);
        childrenContainerNonNull.resetHeaderVisibilityIfNeeded(childrenContainerNonNull.mMinimizedGroupHeader, childrenContainerNonNull.showingAsLowPriority() ? childrenContainerNonNull.mMinimizedGroupHeader : childrenContainerNonNull.mGroupHeader);
        childrenContainerNonNull.updateHeaderVisibility(false);
        childrenContainerNonNull.mContainingNotification.getAttachedChildren().forEach(new NotificationChildrenContainer$$ExternalSyntheticLambda1());
    }

    @Override // com.android.systemui.statusbar.notification.NotificationFadeAware.FadeOptimizedNotification, com.android.systemui.statusbar.notification.NotificationFadeAware
    public void setNotificationFaded(boolean z) {
        this.mIsFaded = z;
        if (childrenRequireOverlappingRendering()) {
            NotificationFadeAware.setLayerTypeForFaded(this, z);
            setNotificationFadedOnChildren(false);
        } else {
            setLayerType(0, null);
            setNotificationFadedOnChildren(z);
        }
    }

    public void setNotificationGroupWhen(long j) {
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.setNotificationGroupWhen(j);
            this.mPublicLayout.setNotificationWhen(j);
        } else {
            Log.w("ExpandableNotifRow", "setNotificationGroupWhen( whenMillis: " + j + ") mIsSummaryWithChildren: false mChildrenContainer has not been inflated yet.");
        }
    }

    public void setOnBundleHeaderClickedListener(View.OnClickListener onClickListener) {
        this.mChildrenContainer.setBundleHeaderOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            super.setOnClickListener(onClickListener);
        } else {
            super.setOnClickListener(this.mRowEx.getOnClickListener());
        }
        this.mOnClickListener = onClickListener;
        updateClickAndFocus();
    }

    public void setOnDragSuccessListener(OnDragSuccessListener onDragSuccessListener) {
        this.mOnDragSuccessListener = onDragSuccessListener;
    }

    public void setOnExpansionChangedListener(OnExpansionChangedListener onExpansionChangedListener) {
        this.mExpansionChangedListener = onExpansionChangedListener;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public void setOnKeyguard(boolean z) {
        if (z == this.mOnKeyguard) {
            return;
        }
        boolean z2 = false;
        boolean zIsExpanded = isExpanded(false);
        super.setOnKeyguard(z);
        onExpansionChanged(false, zIsExpanded);
        if (zIsExpanded != isExpanded(false)) {
            if (this.mIsSummaryWithChildren) {
                this.mChildrenContainer.updateGroupOverflow();
            }
            if (!z && ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).mScreenLifecycle.getScreenState() != 0) {
                z2 = true;
            }
            notifyHeightChanged("ENR.setOnKeyguard=" + z, z2);
        }
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = this.mRowEx;
        if (oplusExpandableNotificationRowEx != null) {
            oplusExpandableNotificationRowEx.onKeyguardChanged(this, z);
        }
    }

    public void setPinnedStatus(PinnedStatus pinnedStatus) {
        int intrinsicHeight = getIntrinsicHeight();
        this.mPinnedStatus = pinnedStatus;
        if (intrinsicHeight != getIntrinsicHeight()) {
            notifyHeightChanged("ENR.setPinnedStatus", false);
        }
        if (pinnedStatus.isPinned()) {
            setAnimationRunning(true);
            this.mExpandedWhenPinned = false;
        } else if (this.mExpandedWhenPinned) {
            setUserExpanded(true);
        }
        updateBackgroundTint();
        setChronometerRunning(this.mLastChronometerRunning);
        this.mRowEx.updateDragViewState(this);
    }

    @VisibleForTesting
    public void setPrivateLayout(NotificationContentView notificationContentView) {
        this.mPrivateLayout = notificationContentView;
        this.mLayouts = new NotificationContentView[]{notificationContentView, this.mPublicLayout};
    }

    public void setPublicExpanderVisible(boolean z) {
        if (this.mShowPublicExpander != z) {
            this.mShowPublicExpander = z;
            boolean oplusStyle = this.mRowEx.getOplusStyle();
            NotificationContentView notificationContentView = this.mPublicLayout;
            if (oplusStyle) {
                notificationContentView.updateExpandButtonsDuringLayout(false, false);
            } else {
                notificationContentView.updateExpandButtonsDuringLayout(this.mShowPublicExpander, false);
            }
        }
    }

    @VisibleForTesting
    public void setPublicLayout(NotificationContentView notificationContentView) {
        this.mPublicLayout = notificationContentView;
        this.mLayouts = new NotificationContentView[]{this.mPrivateLayout, notificationContentView};
    }

    public void setRedactionType(int i) {
        this.mRedactionType = i;
    }

    public void setRemoteInputController(RemoteInputController remoteInputController) {
        this.mPrivateLayout.setRemoteInputController(remoteInputController);
    }

    public void setSaveSpaceOnLockscreen(boolean z) {
        this.mSaveSpaceOnLockscreen = z;
    }

    public void setSecureStateProvider(BooleanSupplier booleanSupplier) {
        this.mSecureStateProvider = booleanSupplier;
    }

    public void setShowSnooze(boolean z) {
        this.mShowSnooze = z;
    }

    public void setSingleLineWidthIndention(int i) {
        this.mPrivateLayout.setSingleLineWidthIndention(i);
    }

    public void setSystemChildExpanded(boolean z) {
        this.mIsSystemChildExpanded = z;
    }

    public void setSystemExpanded(boolean z) {
        if (z == this.mIsSystemExpanded) {
            if (this.mPrivateLayout == null || !z || shouldShowPublic() || this.mPrivateLayout.getVisibleType() != 0 || isHeadsUpState() || !isExpanded(false) || this.mPrivateLayout.mExpandedChild == null) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "ExpandableNotifRow", "Force update view expanded! Key is " + getKey());
            }
            NotificationContentView notificationContentView = this.mPrivateLayout;
            notificationContentView.mVisibleType = 1;
            notificationContentView.updateViewVisibilities(1);
            notificationContentView.updateBackgroundColor(false);
            NotificationViewWrapper visibleWrapper = this.mPrivateLayout.getVisibleWrapper(1);
            if (visibleWrapper instanceof NotificationTemplateViewWrapper) {
                ((NotificationTemplateViewWrapper) visibleWrapper).updateActionOffset();
                return;
            }
            return;
        }
        boolean zIsExpanded = isExpanded(false);
        this.mIsSystemExpanded = z;
        if (this.mIsBundle) {
            zIsExpanded = ((GroupExpansionManagerImpl) this.mGroupExpansionManager).isGroupExpanded(this.mEntryAdapter);
            ((GroupExpansionManagerImpl) this.mGroupExpansionManager).setGroupExpanded(this.mEntryAdapter, z);
        }
        notifyHeightChanged("ENR.setSystemExpanded", false);
        onExpansionChanged(false, zIsExpanded);
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.updateGroupOverflow();
            if (this.mIsSummaryWithChildren) {
                NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
                if (notificationChildrenContainer.mChildrenExpanded || notificationChildrenContainer.mIsUserSwipingToExpandRow) {
                    notificationChildrenContainer.mExt.childResetRoundness(notificationChildrenContainer.mAttachedChildren);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView
    public void setTopOverlap(int i) {
        if (this.mTopOverlap != i) {
            super.setTopOverlap(i);
            for (NotificationContentView notificationContentView : this.mLayouts) {
                notificationContentView.setTopOverlap(i);
            }
            NotificationGuts notificationGuts = this.mGuts;
            if (notificationGuts != null) {
                notificationGuts.setTopOverlap(i);
            }
        }
    }

    @Override // android.view.View
    public void setTransitionAlpha(float f) {
        super.setTransitionAlpha(f);
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = this.mRowEx;
        if (oplusExpandableNotificationRowEx != null) {
            oplusExpandableNotificationRowEx.getClass();
            this.mRowEx.setTransitionAlpha(f);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.stack.SwipeableView
    public void setTranslation(float f) {
        invalidate();
        if (this.mDismissUsingRowTranslationX) {
            setTranslationX(f);
        } else if (this.mTranslateableViews != null) {
            for (int i = 0; i < this.mTranslateableViews.size(); i++) {
                if (this.mTranslateableViews.get(i) != null) {
                    ((View) this.mTranslateableViews.get(i)).setTranslationX(f);
                }
            }
            invalidateOutline();
            StatusBarIconView shelfIcon = getShelfIcon();
            if (shelfIcon != null) {
                shelfIcon.setScrollX((int) (-f));
            }
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onParentTranslationUpdate(f);
        }
        this.mRowEx.setTranslationX(f, this);
        ViewParent parent = getParent();
        if (parent instanceof NotificationChildrenContainer) {
            ((NotificationChildrenContainer) parent).invalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = this.mRowEx;
        if (oplusExpandableNotificationRowEx != null) {
            oplusExpandableNotificationRowEx.getClass();
            this.mRowEx.setTranslationY(f, this);
        }
    }

    public void setUntruncatedChildCount(int i) {
        if (this.mChildrenContainer == null) {
            this.mChildrenContainerStub.inflate();
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setUntruncatedChildCount(i);
            ((OplusExpandableNotificationRowExImpl) this.mRowEx).updateEncryptPublicContentView();
        }
    }

    public final void setUserExpanded(boolean z, boolean z2) {
        if (this.mIsBundle || (z2 && !shouldShowPublic() && ((!this.mIsMinimized || isExpanded(false)) && isGroupRoot()))) {
            boolean zIsGroupExpanded = isGroupExpanded();
            if (this.mEntryAdapter.isGroupRoot()) {
                ((GroupExpansionManagerImpl) this.mGroupExpansionManager).setGroupExpanded(this.mEntryAdapter, z);
            }
            this.mHasUserChangedExpansion = true;
            this.mUserExpanded = z;
            onExpansionChanged(true, zIsGroupExpanded);
            return;
        }
        if (!z || this.mExpandable) {
            boolean zIsExpanded = isExpanded(false);
            this.mHasUserChangedExpansion = true;
            this.mUserExpanded = z;
            onExpansionChanged(true, zIsExpanded);
            if (zIsExpanded || !isExpanded(false) || getActualHeight() == getIntrinsicHeight()) {
                return;
            }
            notifyHeightChanged("ENR.setUserExpanded", true);
        }
    }

    public void setUserSwipingToExpandRow(boolean z) {
        if (isPromotedOngoing()) {
            return;
        }
        if (this.mIsUserSwipingToExpandRow != z) {
            this.mIsUserSwipingToExpandRow = z;
            this.mPrivateLayout.setUserExpanding(z);
            this.mPublicLayout.setUserExpanding(z);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setUserSwipingToExpandRow(z);
            if (this.mIsSummaryWithChildren) {
                if (z || !isGroupExpanded()) {
                    updateBackgroundForGroupState();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean shouldClipToActualHeight() {
        return !this.mExpandAnimationRunning;
    }

    public final boolean shouldShowPublic() {
        return (this.mSensitive && this.mHideSensitiveForIntrinsicHeight) || this.mRowEx.getShouldEncrypted();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean showingPulsing() {
        if (!isHeadsUpState()) {
            return false;
        }
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        if (statusBarStateController != null && statusBarStateController.isDozing()) {
            return true;
        }
        if (!this.mOnKeyguard) {
            return false;
        }
        KeyguardBypassController keyguardBypassController = this.mBypassController;
        return keyguardBypassController == null || keyguardBypassController.getBypassEnabled();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void updateBackgroundColors() {
        updateBackgroundColorsOfSelf();
        if (this.mIsSummaryWithChildren) {
            Iterator<ExpandableNotificationRow> it = this.mChildrenContainer.getAttachedChildren().iterator();
            while (it.hasNext()) {
                it.next().updateBackgroundColors();
            }
        }
    }

    public final void updateBackgroundColorsOfSelf() {
        super.updateBackgroundColors();
        this.mColorUpdateLogger.getClass();
    }

    public final void updateBackgroundForGroupState() {
        boolean z = this.mIsSummaryWithChildren;
        boolean z2 = true;
        if (z && this.mIsBundle) {
            this.mShowNoBackground = true;
            this.mChildrenContainer.updateHeaderForExpansion(true);
        } else if (z) {
            if ((this.mShowGroupBackgroundWhenExpanded || !isGroupExpanded()) && !isGroupExpansionChanging() && !((OplusExpandableNotificationRowExImpl) this.mRowEx).isChildrenExpandedAnimating() && !this.mIsUserSwipingToExpandRow) {
                z2 = false;
            }
            this.mShowNoBackground = z2;
            this.mChildrenContainer.updateHeaderForExpansion(z2);
            List<ExpandableNotificationRow> attachedChildren = this.mChildrenContainer.getAttachedChildren();
            for (int i = 0; i < attachedChildren.size(); i++) {
                attachedChildren.get(i).updateBackgroundForGroupState();
            }
        } else if (!isChildInGroup()) {
            this.mShowNoBackground = false;
        } else if (getShowingLayout().getBackgroundColorForExpansionState() == 0) {
            this.mShowNoBackground = !this.mNotificationParent.mShowNoBackground;
        } else {
            this.mShowNoBackground = !(isGroupExpanded() || this.mNotificationParent.isGroupExpansionChanging() || ((OplusExpandableNotificationRowExImpl) this.mNotificationParent.mRowEx).isChildrenExpandedAnimating() || this.mNotificationParent.mIsUserSwipingToExpandRow);
        }
        if (!this.mHasCustomOutline) {
            setOutlineProvider(needsOutline() ? this.mProvider : null);
        }
        this.mBackgroundNormal.setVisibility(this.mShowNoBackground ? 4 : 0);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void updateBackgroundTint() {
        updateBackgroundTint(false);
        updateBackgroundForGroupState();
        if (this.mIsSummaryWithChildren) {
            List<ExpandableNotificationRow> attachedChildren = this.mChildrenContainer.getAttachedChildren();
            for (int i = 0; i < attachedChildren.size(); i++) {
                ExpandableNotificationRow expandableNotificationRow = attachedChildren.get(i);
                expandableNotificationRow.updateBackgroundTint();
                expandableNotificationRow.updateBackgroundForGroupState();
            }
        }
    }

    public final void updateBubbleButton() {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.applyBubbleAction(notificationContentView.mExpandedChild);
        }
    }

    public final void updateChildrenStates() {
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.updateState(getViewState());
        }
    }

    public final void updateChildrenVisibility() {
        NotificationGuts notificationGuts;
        boolean z = this.mExpandAnimationRunning && (notificationGuts = this.mGuts) != null && notificationGuts.mExposed;
        this.mPrivateLayout.setVisibility((this.mShowingPublic || this.mIsSummaryWithChildren || z) ? 4 : 0);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            if (this.mIsBundle) {
                notificationChildrenContainer.setVisibility(z ? 4 : 0);
            } else {
                notificationChildrenContainer.setVisibility((this.mShowingPublic || !this.mIsSummaryWithChildren || z) ? 4 : 0);
            }
        }
        updateLimits();
    }

    public final void updateClickAndFocus() {
        boolean z = !isChildInGroup() || isGroupExpanded() || (getEntryAdapter().isBundled() && isParentGroupExpanded());
        boolean z2 = this.mOnClickListener != null && z;
        if (isFocusable() != z) {
            setFocusable(z);
        }
        if (isClickable() != z2) {
            setClickable(z2);
        }
    }

    public final void updateContentAccessibilityImportanceForGuts(boolean z) {
        setImportantForAccessibility(z ? 0 : 2);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setImportantForAccessibility(z ? 0 : 4);
        }
        NotificationContentView[] notificationContentViewArr = this.mLayouts;
        if (notificationContentViewArr != null) {
            for (NotificationContentView notificationContentView : notificationContentViewArr) {
                notificationContentView.setImportantForAccessibility(z ? 0 : 4);
            }
        }
        if (z) {
            requestAccessibilityFocus();
        }
    }

    public final void updateLimits() {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            int i = isPromotedOngoing() ? this.mMaxExpandedHeightForPromotedOngoing : this.mMaxExpandedHeight;
            View contractedChild = notificationContentView.getContractedChild();
            boolean z = true;
            boolean z2 = (contractedChild == null || contractedChild.getId() == 16909714) ? false : true;
            int targetSdk = this.mEntryAdapter.getTargetSdk();
            boolean z3 = targetSdk < 24;
            boolean z4 = targetSdk < 28;
            boolean z5 = targetSdk < 31;
            boolean z6 = contractedChild instanceof CallLayout;
            if (!(contractedChild instanceof MessagingLayout) && !(contractedChild instanceof ConversationLayout)) {
                z = false;
            }
            int i2 = (z2 && z5 && !this.mIsSummaryWithChildren) ? z3 ? this.mMaxSmallHeightBeforeN : z4 ? this.mMaxSmallHeightBeforeP : this.mMaxSmallHeightBeforeS : z6 ? i : (z && !TextUtils.isEmpty(this.mEntryAdapter.getSummarization())) ? this.mMaxSmallHeightWithSummarization : this.mMaxSmallHeight;
            int iMax = (notificationContentView.getHeadsUpChild() == null || notificationContentView.getHeadsUpChild().getId() == 16909714 || !z5) ? this.mMaxHeadsUpHeight : z3 ? this.mMaxHeadsUpHeightBeforeN : z4 ? this.mMaxHeadsUpHeightBeforeP : this.mMaxHeadsUpHeightBeforeS;
            NotificationViewWrapper visibleWrapper = notificationContentView.getVisibleWrapper(2);
            if (visibleWrapper != null) {
                iMax = Math.max(iMax, visibleWrapper.getMinLayoutHeight());
            }
            OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = this.mRowEx;
            if (oplusExpandableNotificationRowEx == null || !oplusExpandableNotificationRowEx.getOplusStyle()) {
                notificationContentView.mSmallHeight = i2;
                notificationContentView.mHeadsUpHeight = iMax;
                notificationContentView.mNotificationMaxHeight = i;
            } else if (!NotificationDecoratedCustomViewWrapper.hasCustomView(contractedChild) || z5 || this.mIsSummaryWithChildren) {
                notificationContentView.mSmallHeight = i2;
                notificationContentView.mHeadsUpHeight = iMax;
                notificationContentView.mNotificationMaxHeight = i;
            } else {
                int maxSmallHeightCustom = this.mRowEx.getMaxSmallHeightCustom();
                int maxExpandedHeightCustom = this.mRowEx.getMaxExpandedHeightCustom();
                notificationContentView.mSmallHeight = maxSmallHeightCustom;
                notificationContentView.mHeadsUpHeight = iMax;
                notificationContentView.mNotificationMaxHeight = maxExpandedHeightCustom;
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    @VisibleForTesting
    public void updateShelfIconColor() {
        this.mRowEx.getClass();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final boolean usesTransparentBackground() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final float zoomBottomRadius() {
        return this.mRowEx.getZoomBottomRadius();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final float zoomTopRadius() {
        return this.mRowEx.getZoomTopRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableOutlineView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    public final void setChronometerRunning(NotificationContentView notificationContentView, boolean z) {
        if (notificationContentView != null) {
            boolean z2 = z || this.mPinnedStatus.isPinned();
            View contractedChild = notificationContentView.getContractedChild();
            View expandedChild = notificationContentView.getExpandedChild();
            View headsUpChild = notificationContentView.getHeadsUpChild();
            setChronometerRunningForChild(contractedChild, z2);
            setChronometerRunningForChild(expandedChild, z2);
            setChronometerRunningForChild(headsUpChild, z2);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getPinnedHeadsUpHeight() {
        return getPinnedHeadsUpHeight(true);
    }

    public void setUserExpanded(boolean z) {
        setUserExpanded(z, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setActualHeight(int i) {
        setActualHeight(i, !this.mLaunchAnimationRunning || this.mIsHeadsUp);
    }

    public ExpandableNotificationRow(Context context, AttributeSet attributeSet, UserHandle userHandle) {
        this(context, attributeSet, context.getUserId() == userHandle.getIdentifier() ? context : context.createContextAsUser(userHandle, 0));
    }

    public ExpandableNotificationRow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, context);
        throw new UnsupportedOperationException("Insecure constructor");
    }
}
