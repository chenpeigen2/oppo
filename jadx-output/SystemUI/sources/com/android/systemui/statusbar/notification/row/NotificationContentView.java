package com.android.systemui.statusbar.notification.row;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.DependencyEx;
import com.android.systemui.LogWindowBase;
import com.android.systemui.R;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationCompactHeadsUpTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationCustomViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.policy.InflatedSmartReplyState;
import com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.statusbar.policy.RemoteInputViewController;
import com.android.systemui.statusbar.policy.RemoteInputViewControllerImpl;
import com.android.systemui.statusbar.policy.SmartReplyConstants;
import com.android.systemui.statusbar.policy.SmartReplyStateInflaterKt;
import com.android.systemui.statusbar.policy.SmartReplyView;
import com.android.systemui.statusbar.policy.dagger.RemoteInputViewSubcomponent;
import com.android.systemui.util.DumpUtilsKt;
import com.oplus.systemui.notification.row.OplusNotificationClickEffect;
import com.oplus.systemui.notification.row.OplusNotificationViewDebug;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationContentView extends FrameLayout implements NotificationFadeAware {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAnimate;
    public int mAnimationStartVisibleType;
    public boolean mBeforeN;
    public int mBottomOverlap;
    public boolean mBubblesEnabledForUser;
    public RemoteInputView mCachedExpandedRemoteInput;
    public RemoteInputViewController mCachedExpandedRemoteInputViewController;
    public RemoteInputView mCachedHeadsUpRemoteInput;
    public RemoteInputViewController mCachedHeadsUpRemoteInputViewController;
    public int mClipBottomAmount;
    public final Rect mClipBounds;
    public boolean mClipToActualHeight;
    public int mClipTopAmount;
    public ExpandableNotificationRow mContainingNotification;
    public boolean mContentAnimating;
    public int mContentHeight;
    public int mContentHeightAtAnimationStart;
    public View mContractedChild;
    public NotificationViewWrapper mContractedWrapper;
    public InflatedSmartReplyState mCurrentSmartReplyState;
    public final AnonymousClass1 mEnableAnimationPredrawListener;
    public View.OnClickListener mExpandClickListener;
    public boolean mExpandable;
    public View mExpandedChild;
    public InflatedSmartReplyViewHolder mExpandedInflatedSmartReplies;
    public RemoteInputView mExpandedRemoteInput;
    public RemoteInputViewController mExpandedRemoteInputController;
    public SmartReplyView mExpandedSmartReplyView;
    public Runnable mExpandedVisibleListener;
    public NotificationViewWrapper mExpandedWrapper;
    public final NotificationContentViewExt mExt;
    public boolean mFocusOnVisibilityChange;
    public boolean mForceSelectNextLayout;
    public boolean mHeadsUpAnimatingAway;
    public View mHeadsUpChild;
    public int mHeadsUpHeight;
    public InflatedSmartReplyViewHolder mHeadsUpInflatedSmartReplies;
    public RemoteInputView mHeadsUpRemoteInput;
    public RemoteInputViewController mHeadsUpRemoteInputController;
    public SmartReplyView mHeadsUpSmartReplyView;
    public NotificationViewWrapper mHeadsUpWrapper;
    public boolean mIsChildInGroup;
    public boolean mIsContentExpandable;
    public boolean mIsHUNCompact;
    public boolean mIsHeadsUp;
    public boolean mLegacy;
    public int mMinContractedHeight;
    public int mMinSingleLineHeight;
    public int mNotificationMaxHeight;
    public final ArrayMap mOnContentViewInactiveListeners;
    public PeopleNotificationIdentifier mPeopleIdentifier;
    public PendingIntent mPreviousExpandedRemoteInputIntent;
    public PendingIntent mPreviousHeadsUpRemoteInputIntent;
    public RemoteInputController mRemoteInputController;
    public RemoteInputViewSubcomponent.Factory mRemoteInputSubcomponentFactory;
    public boolean mRemoteInputVisible;
    public StatusBarNotification mSbn;
    public NotificationViewWrapper mShownWrapper;

    @VisibleForTesting
    protected HybridNotificationView mSingleLineView;
    public int mSingleLineWidthIndention;
    public int mSmallHeight;
    public SmartReplyConstants mSmartReplyConstants;
    public SmartReplyController mSmartReplyController;
    public IStatusBarService mStatusBarService;
    public int mTopOverlap;
    public int mTransformationStartVisibleType;
    public UiEventLogger mUiEventLogger;
    public int mUnrestrictedContentHeight;
    public boolean mUserExpanding;
    public int mVisibleType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.NotificationContentView$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ NotificationContentView this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.row.NotificationContentView$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class RunnableC04731 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$1.this$0.mAnimate = true;
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            NotificationContentView notificationContentView = this.this$0;
            RunnableC04731 runnableC04731 = new RunnableC04731();
            runnableC04731.this$1 = this;
            VarHandle.storeStoreFence();
            notificationContentView.post(runnableC04731);
            this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.NotificationContentView$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ NotificationContentView this$0;
        public /* synthetic */ TransformableView val$hiddenView;

        @Override // java.lang.Runnable
        public final void run() {
            TransformableView transformableView = this.val$hiddenView;
            NotificationContentView notificationContentView = this.this$0;
            if (transformableView != notificationContentView.getTransformableViewForVisibleType(notificationContentView.mVisibleType)) {
                this.val$hiddenView.setVisible(false);
            }
            NotificationContentView notificationContentView2 = this.this$0;
            notificationContentView2.mAnimationStartVisibleType = -1;
            notificationContentView2.notifySubtreeForAccessibilityContentChange();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class RemoteInputViewData {
        public RemoteInputViewController mController;
        public RemoteInputView mView;
    }

    public NotificationContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mClipBounds = new Rect();
        this.mShownWrapper = null;
        this.mVisibleType = -1;
        this.mOnContentViewInactiveListeners = new ArrayMap();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEnableAnimationPredrawListener = anonymousClass1;
        this.mClipToActualHeight = true;
        this.mAnimationStartVisibleType = -1;
        this.mForceSelectNextLayout = true;
        this.mContentHeightAtAnimationStart = -1;
        new HybridGroupManager(getContext());
        this.mMinContractedHeight = getResources().getDimensionPixelSize(R.dimen.min_notification_layout_height);
        this.mMinSingleLineHeight = getResources().getDimensionPixelSize(R.dimen.conversation_single_line_face_pile_size);
        NotificationContentViewExt notificationContentViewExt = (NotificationContentViewExt) DependencyEx.sDependency.createNewInstance(NotificationContentViewExt.class);
        this.mExt = notificationContentViewExt;
        notificationContentViewExt.bindView(this);
    }

    public static void applyExternalSmartReplyState(View view, InflatedSmartReplyState inflatedSmartReplyState) {
        boolean z = inflatedSmartReplyState != null && inflatedSmartReplyState.getHasPhishingAction();
        View viewFindViewById = view.findViewById(android.R.id.search_bar);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
        List<Integer> suppressedActionIndices = inflatedSmartReplyState != null ? inflatedSmartReplyState.getSuppressedActionIndices() : Collections.EMPTY_LIST;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(android.R.id.auto_fit);
        if (viewGroup != null) {
            int i = 0;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                Object tag = childAt.getTag(android.R.id.progress_dialog_message);
                if ((tag instanceof Integer) && suppressedActionIndices.contains(tag)) {
                    childAt.setVisibility(8);
                    i++;
                } else {
                    childAt.setVisibility(0);
                }
            }
            if (i >= viewGroup.getChildCount()) {
                viewGroup.setVisibility(8);
            }
        }
    }

    public static SmartReplyView applySmartReplyView(View view, InflatedSmartReplyState inflatedSmartReplyState, ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder) {
        View viewFindViewById = view.findViewById(android.R.id.to_org_unit_header);
        SmartReplyView smartReplyView = null;
        if (!(viewFindViewById instanceof LinearLayout)) {
            return null;
        }
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        if (!SmartReplyStateInflaterKt.shouldShowSmartReplyView(statusBarNotification, inflatedSmartReplyState)) {
            linearLayout.setVisibility(8);
            return null;
        }
        int childCount = linearLayout.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt.getId() == R.id.smart_reply_view && (childAt instanceof SmartReplyView)) {
                break;
            }
            i++;
        }
        if (i < childCount) {
            linearLayout.removeViewAt(i);
        }
        if (inflatedSmartReplyViewHolder != null && inflatedSmartReplyViewHolder.getSmartReplyView() != null) {
            smartReplyView = inflatedSmartReplyViewHolder.getSmartReplyView();
            linearLayout.addView(smartReplyView, i);
        }
        if (smartReplyView != null) {
            smartReplyView.mSmartReplyContainer = linearLayout;
            smartReplyView.removeAllViews();
            smartReplyView.setBackgroundTintColor(smartReplyView.mDefaultBackgroundColor, false);
            smartReplyView.addPreInflatedButtons(inflatedSmartReplyViewHolder.getSmartSuggestionButtons());
            smartReplyView.setBackgroundTintColor(expandableNotificationRow.getCurrentBackgroundTint(), statusBarNotification.getNotification().isColorized());
            linearLayout.setVisibility(0);
        }
        return smartReplyView;
    }

    public static void dumpChildViewDimensions(IndentingPrintWriter indentingPrintWriter, View view, String str) {
        indentingPrintWriter.print(str.concat(" "));
        NotificationContentView$$ExternalSyntheticLambda1 notificationContentView$$ExternalSyntheticLambda1 = new NotificationContentView$$ExternalSyntheticLambda1(1);
        notificationContentView$$ExternalSyntheticLambda1.f$1 = indentingPrintWriter;
        notificationContentView$$ExternalSyntheticLambda1.f$0 = view;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, notificationContentView$$ExternalSyntheticLambda1);
    }

    @Nullable
    private StatusBarNotification getContainingRowSbn() {
        ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
        if (expandableNotificationRow == null) {
            return null;
        }
        return expandableNotificationRow.getEntryAdapter().getSbn();
    }

    private int getMinContentHeightHint() throws Resources.NotFoundException {
        int viewHeight;
        int i;
        int dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(android.R.dimen.notification_top_pad);
        if (this.mIsChildInGroup && isVisibleOrTransitioning(3)) {
            return dimensionPixelSize;
        }
        if (this.mHeadsUpChild != null && this.mExpandedChild != null) {
            int i2 = this.mTransformationStartVisibleType;
            boolean z = ((i2 == 2 || this.mAnimationStartVisibleType == 2) && this.mVisibleType == 1) || ((i2 == 1 || this.mAnimationStartVisibleType == 1) && this.mVisibleType == 2);
            boolean z2 = !isVisibleOrTransitioning(0) && (this.mIsHeadsUp || this.mHeadsUpAnimatingAway) && this.mContainingNotification.canShowHeadsUp();
            if (z || z2) {
                return Math.min(getViewHeight(2, false), getViewHeight(1, false));
            }
        }
        if (this.mVisibleType == 1 && (i = this.mContentHeightAtAnimationStart) != -1 && this.mExpandedChild != null) {
            return Math.min(i, getViewHeight(1, false));
        }
        if (this.mHeadsUpChild == null || !isVisibleOrTransitioning(2)) {
            viewHeight = this.mExpandedChild != null ? getViewHeight(1, false) : this.mContractedChild != null ? dimensionPixelSize + getViewHeight(0, false) : getMinHeight();
        } else {
            viewHeight = getViewHeight(2, false);
            RemoteInputView remoteInputView = this.mHeadsUpRemoteInput;
            if (remoteInputView != null && remoteInputView.mIsAnimatingAppearance) {
                viewHeight = 0;
            }
        }
        return (this.mExpandedChild == null || !isVisibleOrTransitioning(1)) ? viewHeight : Math.min(viewHeight, getViewHeight(1, false));
    }

    private void setActionsImportanceForAccessibility(int i) {
        View viewFindViewById;
        View viewFindViewById2;
        View view = this.mExpandedChild;
        if (view != null && (viewFindViewById2 = view.findViewById(android.R.id.auto_fit)) != null) {
            viewFindViewById2.setImportantForAccessibility(i);
        }
        View view2 = this.mHeadsUpChild;
        if (view2 == null || (viewFindViewById = view2.findViewById(android.R.id.auto_fit)) == null) {
            return;
        }
        viewFindViewById.setImportantForAccessibility(i);
    }

    private void setVisible(boolean z) {
        if (z) {
            getViewTreeObserver().removeOnPreDrawListener(this.mEnableAnimationPredrawListener);
            getViewTreeObserver().addOnPreDrawListener(this.mEnableAnimationPredrawListener);
        } else {
            getViewTreeObserver().removeOnPreDrawListener(this.mEnableAnimationPredrawListener);
            this.mAnimate = false;
        }
    }

    public final void applyBubbleAction(View view) {
        if (view == null || this.mContainingNotification == null || this.mPeopleIdentifier == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(android.R.id.content_preview_title_layout);
        View viewFindViewById = view.findViewById(android.R.id.autofill_dataset_footer);
        if (imageView == null || viewFindViewById == null) {
            return;
        }
        if (!shouldShowBubbleButton()) {
            imageView.setVisibility(8);
            return;
        }
        boolean zIsBubble = this.mContainingNotification.getEntryAdapter().isBubble();
        Drawable drawable = ((FrameLayout) this).mContext.getDrawable(zIsBubble ? com.android.wm.shell.R.drawable.bubble_ic_stop_bubble : com.android.wm.shell.R.drawable.bubble_ic_create_bubble);
        imageView.setContentDescription(((FrameLayout) this).mContext.getResources().getString(zIsBubble ? R.string.notification_conversation_unbubble : R.string.notification_conversation_bubble));
        imageView.setImageDrawable(drawable);
        imageView.setOnClickListener(this.mContainingNotification.getBubbleClickListener());
        imageView.setVisibility(0);
        viewFindViewById.setVisibility(0);
    }

    public final RemoteInputViewData applyRemoteInput(View view, boolean z, PendingIntent pendingIntent, RemoteInputView remoteInputView, RemoteInputViewController remoteInputViewController, NotificationViewWrapper notificationViewWrapper) {
        RemoteInputViewData remoteInputViewData = new RemoteInputViewData();
        View viewFindViewById = view.findViewById(android.R.id.autofill_button_bar_spacer);
        if (viewFindViewById instanceof FrameLayout) {
            Object obj = RemoteInputView.VIEW_TAG;
            RemoteInputView remoteInputView2 = (RemoteInputView) view.findViewWithTag(obj);
            remoteInputViewData.mView = remoteInputView2;
            if (remoteInputView2 != null) {
                remoteInputView2.onNotificationUpdateOrReset();
                remoteInputViewData.mController = remoteInputViewData.mView.getController();
            }
            if (remoteInputViewData.mView == null && z) {
                FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                if (remoteInputView == null) {
                    RemoteInputEntryAdapter remoteInputEntryAdapter = this.mContainingNotification.getEntryAdapter().getRemoteInputEntryAdapter();
                    Context context = ((FrameLayout) this).mContext;
                    ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
                    RemoteInputController remoteInputController = this.mRemoteInputController;
                    RemoteInputView remoteInputView3 = (RemoteInputView) LayoutInflater.from(context).inflate(R.layout.remote_input, (ViewGroup) frameLayout, false);
                    remoteInputView3.mController = remoteInputController;
                    remoteInputView3.mRow = expandableNotificationRow;
                    remoteInputView3.mRemoteInputEntryAdapter = remoteInputEntryAdapter;
                    StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter().getSbn();
                    remoteInputView3.mSbn = sbn;
                    UserHandle user = sbn.getUser();
                    if (UserHandle.ALL.equals(user)) {
                        user = UserHandle.of(ActivityManager.getCurrentUser());
                    }
                    RemoteInputView.RemoteEditText remoteEditText = remoteInputView3.mEditText;
                    remoteEditText.mUser = user;
                    remoteEditText.setTextOperationUser(user);
                    remoteInputView3.setTag(obj);
                    remoteInputView3.setVisibility(8);
                    frameLayout.addView(remoteInputView3, new FrameLayout.LayoutParams(-1, -1));
                    remoteInputViewData.mView = remoteInputView3;
                    RemoteInputViewController controller = this.mRemoteInputSubcomponentFactory.create(remoteInputView3, this.mRemoteInputController).getController();
                    remoteInputViewData.mController = controller;
                    remoteInputViewData.mView.setController(controller);
                } else {
                    frameLayout.addView(remoteInputView);
                    remoteInputView.dispatchFinishTemporaryDetach();
                    remoteInputView.requestFocus();
                    remoteInputViewData.mView = remoteInputView;
                    remoteInputViewData.mController = remoteInputViewController;
                }
            }
            if (z) {
                remoteInputViewData.mView.setWrapper(notificationViewWrapper);
                RemoteInputView remoteInputView4 = remoteInputViewData.mView;
                NotificationContentView$$ExternalSyntheticLambda0 notificationContentView$$ExternalSyntheticLambda0 = new NotificationContentView$$ExternalSyntheticLambda0();
                notificationContentView$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                remoteInputView4.setOnVisibilityChangedListener(notificationContentView$$ExternalSyntheticLambda0);
                if (pendingIntent != null || remoteInputViewData.mView.isActive()) {
                    Notification.Action[] actionArr = this.mSbn.getNotification().actions;
                    if (pendingIntent != null) {
                        remoteInputViewData.mController.setPendingIntent(pendingIntent);
                    }
                    boolean zUpdatePendingIntentFromActions = remoteInputViewData.mController.updatePendingIntentFromActions(actionArr);
                    RemoteInputViewController remoteInputViewController2 = remoteInputViewData.mController;
                    if (zUpdatePendingIntentFromActions) {
                        if (!((RemoteInputViewControllerImpl) remoteInputViewController2).isActive()) {
                            ((RemoteInputViewControllerImpl) remoteInputViewData.mController).focus();
                        }
                    } else if (((RemoteInputViewControllerImpl) remoteInputViewController2).isActive()) {
                        ((RemoteInputViewControllerImpl) remoteInputViewData.mController).close();
                    }
                }
            }
            if (remoteInputViewData.mView != null) {
                remoteInputViewData.mView.setBackgroundTintColor(this.mContainingNotification.getCurrentBackgroundTint(), this.mSbn.getNotification().isColorized());
            }
        }
        return remoteInputViewData;
    }

    public final int calculateVisibleType() {
        if (!this.mUserExpanding) {
            int intrinsicHeight = this.mContainingNotification.getIntrinsicHeight();
            int iMin = this.mContentHeight;
            if (intrinsicHeight != 0) {
                iMin = Math.min(iMin, intrinsicHeight);
            }
            return getVisualTypeForHeight(iMin);
        }
        int maxContentHeight = (!this.mIsChildInGroup || this.mContainingNotification.isGroupExpanded() || this.mContainingNotification.isExpanded(true)) ? this.mContainingNotification.getMaxContentHeight() : this.mContainingNotification.getShowingLayout().getMinHeight();
        if (maxContentHeight == 0) {
            maxContentHeight = this.mContentHeight;
        }
        int visualTypeForHeight = getVisualTypeForHeight(maxContentHeight);
        boolean z = this.mSingleLineView != null;
        if (this.mIsChildInGroup && !this.mContainingNotification.isParentGroupExpanded() && !z) {
            Log.wtf("NotificationContentView", "calculateVisibleType: SingleLineView is not available!");
        }
        int visualTypeForHeight2 = (this.mIsChildInGroup && !this.mContainingNotification.isParentGroupExpanded() && z) ? 3 : getVisualTypeForHeight(this.mContainingNotification.getCollapsedHeight());
        return this.mTransformationStartVisibleType == visualTypeForHeight2 ? visualTypeForHeight : visualTypeForHeight2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Drawing view failed: ", "NotificationContentView", e);
            try {
                setVisibility(8);
                IStatusBarService iStatusBarService = this.mStatusBarService;
                if (iStatusBarService != null) {
                    iStatusBarService.onNotificationError(this.mSbn.getPackageName(), this.mSbn.getTag(), this.mSbn.getId(), this.mSbn.getUid(), this.mSbn.getInitialPid(), e.getMessage(), this.mSbn.getUser().getIdentifier());
                }
            } catch (RemoteException e2) {
                Log.e("NotificationContentView", "cancelNotification failed: " + e2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        View viewForVisibleType = getViewForVisibleType(this.mVisibleType);
        RemoteInputView remoteInputView = viewForVisibleType == this.mExpandedChild ? this.mExpandedRemoteInput : viewForVisibleType == this.mHeadsUpChild ? this.mHeadsUpRemoteInput : null;
        if (remoteInputView != null && remoteInputView.getVisibility() == 0) {
            int height = this.mUnrestrictedContentHeight - remoteInputView.getHeight();
            if (y <= this.mUnrestrictedContentHeight && y >= height) {
                motionEvent.offsetLocation(0.0f, -height);
                return remoteInputView.dispatchTouchEvent(motionEvent);
            }
        }
        ((OplusNotificationClickEffect) DependencyEx.sDependency.getDependency(OplusNotificationClickEffect.class)).resetClickAnimationIfNeed(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void fireExpandedVisibleListenerIfVisible() {
        if (this.mExpandedVisibleListener == null || this.mExpandedChild == null || !isShown() || this.mExpandedChild.getVisibility() != 0) {
            return;
        }
        Runnable runnable = this.mExpandedVisibleListener;
        this.mExpandedVisibleListener = null;
        runnable.run();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        ViewParent viewParent = ((FrameLayout) this).mParent;
        if (viewParent != null) {
            return viewParent.focusSearch(view, i);
        }
        Log.wtf("NotificationContentView", "NotificationContentView doesn't have parent");
        return null;
    }

    public final void forceUpdateVisibility(int i, View view, TransformableView transformableView) {
        if (view == null) {
            return;
        }
        if (this.mVisibleType == i || this.mTransformationStartVisibleType == i) {
            transformableView.setVisible(true);
        } else {
            view.setVisibility(4);
        }
    }

    public CharSequence getActiveRemoteInputText() {
        RemoteInputView remoteInputView = this.mExpandedRemoteInput;
        if (remoteInputView != null && remoteInputView.isActive()) {
            return this.mExpandedRemoteInput.getText();
        }
        RemoteInputView remoteInputView2 = this.mHeadsUpRemoteInput;
        if (remoteInputView2 == null || !remoteInputView2.isActive()) {
            return null;
        }
        return this.mHeadsUpRemoteInput.getText();
    }

    @NonNull
    public View[] getAllViews() {
        return new View[]{this.mContractedChild, this.mHeadsUpChild, this.mExpandedChild, this.mSingleLineView};
    }

    public int getBackgroundColorForExpansionState() {
        NotificationViewWrapper visibleWrapper = getVisibleWrapper((this.mContainingNotification.isGroupExpanded() || this.mContainingNotification.mIsUserSwipingToExpandRow) ? calculateVisibleType() : getVisibleType());
        if (visibleWrapper != null) {
            return visibleWrapper.getCustomBackgroundColor();
        }
        return 0;
    }

    public int getClipBottomAmount() {
        return this.mClipBottomAmount;
    }

    public Rect getClipRect() {
        return this.mClipBounds;
    }

    public int getClipTopAmount() {
        return this.mClipTopAmount;
    }

    public int getContentHeight() {
        return this.mContentHeight;
    }

    public View getContractedChild() {
        return this.mContractedChild;
    }

    @VisibleForTesting
    public NotificationViewWrapper getContractedWrapper() {
        return this.mContractedWrapper;
    }

    @Nullable
    public InflatedSmartReplyState getCurrentSmartReplyState() {
        return this.mCurrentSmartReplyState;
    }

    public int getExpandHeight() {
        int i;
        if (this.mExpandedChild != null) {
            i = 1;
        } else {
            if (this.mContractedChild == null) {
                return getMinHeight();
            }
            i = 0;
        }
        return getExtraRemoteInputHeight(this.mExpandedRemoteInput) + getViewHeight(i, false);
    }

    public View getExpandedChild() {
        return this.mExpandedChild;
    }

    public RemoteInputView getExpandedRemoteInput() {
        return this.mExpandedRemoteInput;
    }

    @VisibleForTesting
    public NotificationViewWrapper getExpandedWrapper() {
        return this.mExpandedWrapper;
    }

    public final int getExtraRemoteInputHeight(RemoteInputView remoteInputView) {
        if (remoteInputView == null) {
            return 0;
        }
        if (!remoteInputView.isActive()) {
            if (remoteInputView.getVisibility() != 0) {
                return 0;
            }
            RemoteInputController remoteInputController = remoteInputView.mController;
            String key = remoteInputView.mRow.getKey();
            if (remoteInputController.mSpinning.get(key) != remoteInputView.mToken) {
                return 0;
            }
        }
        return getResources().getDimensionPixelSize(android.R.dimen.preference_screen_header_padding_side_material);
    }

    public View getHeadsUpChild() {
        return this.mHeadsUpChild;
    }

    public final int getHeadsUpHeight(boolean z) {
        int i;
        if (this.mHeadsUpChild != null) {
            i = 2;
        } else {
            if (this.mContractedChild == null) {
                return getMinHeight();
            }
            i = 0;
        }
        return getExtraRemoteInputHeight(this.mExpandedRemoteInput) + getExtraRemoteInputHeight(this.mHeadsUpRemoteInput) + getViewHeight(i, z);
    }

    @VisibleForTesting
    public NotificationViewWrapper getHeadsUpWrapper() {
        return this.mHeadsUpWrapper;
    }

    public int getMaxHeight() {
        int viewHeight;
        int extraRemoteInputHeight;
        if (this.mExpandedChild != null) {
            viewHeight = getViewHeight(1, false);
            extraRemoteInputHeight = getExtraRemoteInputHeight(this.mExpandedRemoteInput);
        } else {
            if (!this.mIsHeadsUp || this.mHeadsUpChild == null || !this.mContainingNotification.canShowHeadsUp()) {
                return this.mContractedChild != null ? getViewHeight(0, false) : this.mNotificationMaxHeight;
            }
            viewHeight = getViewHeight(2, false);
            extraRemoteInputHeight = getExtraRemoteInputHeight(this.mHeadsUpRemoteInput);
        }
        return extraRemoteInputHeight + viewHeight;
    }

    public final int getMinHeight(boolean z) {
        return (z || !this.mIsChildInGroup || this.mContainingNotification.isParentGroupExpanded()) ? this.mExt.useHeadsUpForMinHeight(this.mHeadsUpChild, this.mContainingNotification) ? getViewHeight(2, false) : this.mExt.useExpandedForMinHeight(this.mContractedChild, this.mExpandedChild, this.mContainingNotification) ? getViewHeight(1, false) : this.mContractedChild != null ? getViewHeight(0, false) : this.mMinContractedHeight : this.mSingleLineView != null ? getViewHeight(3, false) : this.mMinSingleLineHeight;
    }

    public NotificationViewWrapper getNotificationViewWrapper() {
        NotificationViewWrapper notificationViewWrapper;
        NotificationViewWrapper notificationViewWrapper2;
        NotificationViewWrapper notificationViewWrapper3;
        if (this.mContractedChild != null && (notificationViewWrapper3 = this.mContractedWrapper) != null) {
            return notificationViewWrapper3;
        }
        if (this.mExpandedChild != null && (notificationViewWrapper2 = this.mExpandedWrapper) != null) {
            return notificationViewWrapper2;
        }
        if (this.mHeadsUpChild == null || (notificationViewWrapper = this.mHeadsUpWrapper) == null) {
            return null;
        }
        return notificationViewWrapper;
    }

    public int getOriginalIconColor() {
        NotificationViewWrapper visibleWrapper = getVisibleWrapper(this.mVisibleType);
        if (visibleWrapper != null) {
            return visibleWrapper.getOriginalIconColor();
        }
        return 1;
    }

    public View getShelfTransformationTarget() {
        NotificationViewWrapper visibleWrapper = getVisibleWrapper(this.mVisibleType);
        if (visibleWrapper != null) {
            return visibleWrapper.getShelfTransformationTarget();
        }
        return null;
    }

    public HybridNotificationView getSingleLineView() {
        return this.mSingleLineView;
    }

    public final TransformableView getTransformableViewForVisibleType(int i) {
        return i != 1 ? i != 2 ? i != 3 ? this.mContractedWrapper : this.mSingleLineView : this.mHeadsUpWrapper : this.mExpandedWrapper;
    }

    public int getUnrestrictedContentHeight() {
        return this.mUnrestrictedContentHeight;
    }

    public final View getViewForVisibleType(int i) {
        return i != 1 ? i != 2 ? i != 3 ? this.mContractedChild : this.mSingleLineView : this.mHeadsUpChild : this.mExpandedChild;
    }

    public final int getViewHeight(int i, boolean z) {
        View viewForVisibleType = getViewForVisibleType(i);
        int height = viewForVisibleType.getHeight();
        NotificationViewWrapper notificationViewWrapper = viewForVisibleType == this.mContractedChild ? this.mContractedWrapper : viewForVisibleType == this.mExpandedChild ? this.mExpandedWrapper : viewForVisibleType == this.mHeadsUpChild ? this.mHeadsUpWrapper : null;
        return notificationViewWrapper != null ? notificationViewWrapper.getHeaderTranslation(z) + height : height;
    }

    public int getVisibleType() {
        return this.mVisibleType;
    }

    public final NotificationViewWrapper getVisibleWrapper(int i) {
        if (i == 0) {
            return this.mContractedWrapper;
        }
        if (i == 1) {
            return this.mExpandedWrapper;
        }
        if (i != 2) {
            return null;
        }
        return this.mHeadsUpWrapper;
    }

    @VisibleForTesting
    public int getVisualTypeForHeight(float f) {
        boolean z = this.mExpandedChild == null;
        if (!this.mExt.skipQuickJudgeExpandedWhenHeadsup(this.mIsHeadsUp, this.mHeadsUpAnimatingAway, this.mHeadsUpChild, this.mContainingNotification.canShowHeadsUp()) && !z && f == getViewHeight(1, false)) {
            View view = this.mContractedChild;
            return (view == null || !this.mExt.shouldPreferContractedWhenHeightEqualsExpanded(this.mContainingNotification, view, this.mExpandedChild, this.mIsContentExpandable)) ? 1 : 0;
        }
        boolean zIsChildrenExpandedAnimating = ((OplusExpandableNotificationRowExImpl) this.mContainingNotification.mRowEx).isChildrenExpandedAnimating();
        boolean z2 = this.mSingleLineView != null;
        if (!this.mUserExpanding && this.mIsChildInGroup && !this.mContainingNotification.isParentGroupExpanded() && z2 && !zIsChildrenExpandedAnimating) {
            return 3;
        }
        if (!z && this.mContainingNotification.isPromotedOngoing()) {
            ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
            if (!(expandableNotificationRow.shouldShowPublic() ? false : (expandableNotificationRow.mOnKeyguard && !expandableNotificationRow.mIgnoreLockscreenConstraints) ? !expandableNotificationRow.mSaveSpaceOnLockscreen : true)) {
            }
        }
        if ((!this.mIsHeadsUp && !this.mHeadsUpAnimatingAway) || this.mHeadsUpChild == null || !this.mContainingNotification.canShowHeadsUp()) {
            if (!z && (this.mContractedChild == null || f > getViewHeight(0, false) || (this.mIsChildInGroup && ((!this.mContainingNotification.isGroupExpanded() || ((OplusExpandableNotificationRowExImpl) this.mContainingNotification.mRowEx).isChildrenExpandedAnimating()) && ((!this.mIsChildInGroup || this.mContainingNotification.isGroupExpanded() || !this.mUserExpanding) && this.mContainingNotification.isExpanded(true)))))) {
                if (z) {
                    return -1;
                }
            }
        }
        if (f <= getViewHeight(2, false) || z) {
            return 2;
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @VisibleForTesting
    public boolean isAnimatingVisibleType() {
        return this.mAnimationStartVisibleType != -1;
    }

    public final boolean isVisibleOrTransitioning(int i) {
        return this.mVisibleType == i || this.mTransformationStartVisibleType == i || this.mAnimationStartVisibleType == i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void notifySubtreeAccessibilityStateChanged(View view, View view2, int i) {
        if (isAnimatingVisibleType()) {
            return;
        }
        super.notifySubtreeAccessibilityStateChanged(view, view2, i);
    }

    public final void notifySubtreeForAccessibilityContentChange() {
        ViewParent viewParent = ((FrameLayout) this).mParent;
        if (viewParent != null) {
            viewParent.notifySubtreeAccessibilityStateChanged(this, this, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setVisible(isShown());
    }

    public final void onChildVisibilityChanged(View view, int i, int i2) {
        Runnable runnable;
        super.onChildVisibilityChanged(view, i, i2);
        if ((view != null && isShown() && (view.getVisibility() == 0 || getViewForVisibleType(this.mVisibleType) == view)) || (runnable = (Runnable) this.mOnContentViewInactiveListeners.remove(view)) == null) {
            return;
        }
        runnable.run();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.mEnableAnimationPredrawListener);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mClipToActualHeight) {
            ((OplusNotificationViewDebug) DependencyEx.sDependency.getDependency(OplusNotificationViewDebug.class)).drawBoundaryIfDebug(LogWindowBase.TestPaintBoundary.NcvOnDraw, canvas, this.mClipBounds);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.mExpandedChild;
        int height = view != null ? view.getHeight() : 0;
        super.onLayout(z, i, i2, i3, i4);
        if (height != 0 && this.mExpandedChild.getHeight() != height) {
            this.mContentHeightAtAnimationStart = height;
        }
        updateClipping();
        invalidateOutline();
        selectLayout(false, this.mForceSelectNextLayout);
        this.mForceSelectNextLayout = false;
        updateExpandButtonsDuringLayout(this.mExpandable, true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMax;
        boolean z;
        boolean z2;
        int mode = View.MeasureSpec.getMode(i2);
        boolean z3 = true;
        boolean z4 = mode == 1073741824;
        boolean z5 = mode == Integer.MIN_VALUE;
        int size = View.MeasureSpec.getSize(i);
        int size2 = (z4 || z5) ? View.MeasureSpec.getSize(i2) : 1073741823;
        if (this.mExpandedChild != null) {
            int heightUpperLimit = this.mNotificationMaxHeight;
            SmartReplyView smartReplyView = this.mExpandedSmartReplyView;
            if (smartReplyView != null) {
                heightUpperLimit += smartReplyView.getHeightUpperLimit();
            }
            int extraMeasureHeight = this.mExpandedWrapper.getExtraMeasureHeight() + heightUpperLimit;
            int i3 = this.mExpandedChild.getLayoutParams().height;
            if (i3 >= 0) {
                extraMeasureHeight = Math.min(extraMeasureHeight, i3);
                z2 = true;
            } else {
                z2 = false;
            }
            measureChildWithMargins(this.mExpandedChild, i, 0, View.MeasureSpec.makeMeasureSpec(extraMeasureHeight, z2 ? 1073741824 : Integer.MIN_VALUE), 0);
            iMax = Math.max(0, this.mExpandedChild.getMeasuredHeight());
        } else {
            iMax = 0;
        }
        View view = this.mContractedChild;
        if (view != null) {
            int iMin = this.mSmallHeight;
            int i4 = view.getLayoutParams().height;
            if (i4 >= 0) {
                iMin = Math.min(iMin, i4);
                z = true;
            } else {
                z = false;
            }
            measureChildWithMargins(this.mContractedChild, i, 0, ((this.mBeforeN && (this.mContractedWrapper instanceof NotificationCustomViewWrapper)) || z) ? View.MeasureSpec.makeMeasureSpec(iMin, 1073741824) : View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE), 0);
            int measuredHeight = this.mContractedChild.getMeasuredHeight();
            int i5 = this.mMinContractedHeight;
            if (measuredHeight < i5) {
                measureChildWithMargins(this.mContractedChild, i, 0, View.MeasureSpec.makeMeasureSpec(i5, 1073741824), 0);
            }
            iMax = Math.max(iMax, measuredHeight);
            if (this.mExpandedChild != null && this.mContractedChild.getMeasuredHeight() > this.mExpandedChild.getMeasuredHeight()) {
                measureChildWithMargins(this.mExpandedChild, i, 0, View.MeasureSpec.makeMeasureSpec(this.mContractedChild.getMeasuredHeight(), 1073741824), 0);
            }
            this.mExt.updateTitlePaddingWhenMeasure(this.mContractedChild);
        }
        if (this.mHeadsUpChild != null) {
            int heightUpperLimit2 = this.mHeadsUpHeight;
            SmartReplyView smartReplyView2 = this.mHeadsUpSmartReplyView;
            if (smartReplyView2 != null) {
                heightUpperLimit2 += smartReplyView2.getHeightUpperLimit();
            }
            int extraMeasureHeight2 = this.mHeadsUpWrapper.getExtraMeasureHeight() + heightUpperLimit2;
            int i6 = this.mHeadsUpChild.getLayoutParams().height;
            if (i6 >= 0) {
                extraMeasureHeight2 = Math.min(extraMeasureHeight2, i6);
            } else {
                z3 = false;
            }
            measureChildWithMargins(this.mHeadsUpChild, i, 0, View.MeasureSpec.makeMeasureSpec(extraMeasureHeight2, z3 ? 1073741824 : Integer.MIN_VALUE), 0);
            iMax = Math.max(iMax, this.mHeadsUpChild.getMeasuredHeight());
            this.mExt.updateTitlePaddingWhenMeasure(this.mHeadsUpChild);
        }
        if (this.mSingleLineView != null) {
            this.mSingleLineView.measure((this.mSingleLineWidthIndention == 0 || View.MeasureSpec.getMode(i) == 0) ? i : View.MeasureSpec.makeMeasureSpec(this.mSingleLineView.getPaddingEnd() + (size - this.mSingleLineWidthIndention), 1073741824), View.MeasureSpec.makeMeasureSpec(this.mNotificationMaxHeight, Integer.MIN_VALUE));
            iMax = Math.max(iMax, this.mSingleLineView.getMeasuredHeight());
        }
        setMeasuredDimension(size, Math.min(iMax, size2));
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        view.setTag(R.id.row_tag_for_content_view, this.mContainingNotification);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        updateShownWrapper(this.mVisibleType);
        if (z) {
            fireExpandedVisibleListenerIfVisible();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        setVisible(isShown());
        if (i == 0 || this.mOnContentViewInactiveListeners.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mOnContentViewInactiveListeners.values());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        this.mOnContentViewInactiveListeners.clear();
    }

    public final void performWhenContentInactive(int i, Runnable runnable) {
        View viewForVisibleType;
        View viewForVisibleType2 = getViewForVisibleType(i);
        if (viewForVisibleType2 == null || (viewForVisibleType = getViewForVisibleType(i)) == null || !isShown() || !(viewForVisibleType.getVisibility() == 0 || getViewForVisibleType(this.mVisibleType) == viewForVisibleType)) {
            runnable.run();
        } else {
            this.mOnContentViewInactiveListeners.put(viewForVisibleType2, runnable);
        }
    }

    public final boolean pointInView(float f, float f2, float f3) {
        return f >= (-f3) && f2 >= ((float) Math.max(this.mClipTopAmount, this.mTopOverlap)) - f3 && f < ((float) (((FrameLayout) this).mRight - ((FrameLayout) this).mLeft)) + f3 && f2 < ((float) this.mUnrestrictedContentHeight) + f3;
    }

    public final void removeContentInactiveRunnable(int i) {
        View viewForVisibleType = getViewForVisibleType(i);
        if (viewForVisibleType == null) {
            return;
        }
        this.mOnContentViewInactiveListeners.remove(viewForVisibleType);
    }

    public final void selectLayout(boolean z, boolean z2) {
        boolean z3;
        View expandButton;
        ExpandableNotificationRow notificationParent;
        RemoteInputViewController remoteInputViewController;
        RemoteInputViewController remoteInputViewController2;
        boolean z4;
        ExpandableNotificationRow notificationParent2;
        if (this.mContractedChild == null) {
            return;
        }
        if (!this.mUserExpanding) {
            int iCalculateVisibleType = calculateVisibleType();
            boolean z5 = iCalculateVisibleType != this.mVisibleType;
            if (z5 || z2) {
                View viewForVisibleType = getViewForVisibleType(iCalculateVisibleType);
                if (viewForVisibleType != null) {
                    viewForVisibleType.setVisibility(0);
                    if (iCalculateVisibleType == 2 && this.mHeadsUpRemoteInputController != null && (remoteInputViewController2 = this.mExpandedRemoteInputController) != null && ((RemoteInputViewControllerImpl) remoteInputViewController2).isActive() && !this.mHeadsUpAnimatingAway) {
                        this.mHeadsUpRemoteInputController.stealFocusFrom(this.mExpandedRemoteInputController);
                    }
                    if (iCalculateVisibleType == 1 && this.mExpandedRemoteInputController != null && (remoteInputViewController = this.mHeadsUpRemoteInputController) != null && ((RemoteInputViewControllerImpl) remoteInputViewController).isActive()) {
                        this.mExpandedRemoteInputController.stealFocusFrom(this.mHeadsUpRemoteInputController);
                    }
                    if (this.mContainingNotification != null && this.mPeopleIdentifier != null) {
                        View viewForVisibleType2 = getViewForVisibleType(iCalculateVisibleType);
                        RemoteInputView remoteInputView = viewForVisibleType2 != null ? (RemoteInputView) viewForVisibleType2.findViewWithTag(RemoteInputView.VIEW_TAG) : null;
                        this.mExt.updateActionsButtonVisible(remoteInputView != null ? remoteInputView.getVisibility() == 0 : this.mRemoteInputVisible, viewForVisibleType2);
                    }
                }
                ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
                if (expandableNotificationRow != null && expandableNotificationRow.isChildInGroup() && (notificationParent = this.mContainingNotification.getNotificationParent()) != null && ((OplusExpandableNotificationRowExImpl) notificationParent.mRowEx).isChildrenExpandedAnimating() && (iCalculateVisibleType == 3 || this.mVisibleType == 3)) {
                    Log.d("NotificationContentView", "should not animate to visible type when toggle children expanding");
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z || z3 || ((iCalculateVisibleType != 1 || this.mExpandedChild == null) && ((iCalculateVisibleType != 2 || this.mHeadsUpChild == null) && ((iCalculateVisibleType != 3 || this.mSingleLineView == null) && iCalculateVisibleType != 0)))) {
                    updateViewVisibilities(iCalculateVisibleType);
                } else {
                    TransformableView transformableViewForVisibleType = getTransformableViewForVisibleType(iCalculateVisibleType);
                    TransformableView transformableViewForVisibleType2 = getTransformableViewForVisibleType(this.mVisibleType);
                    if (transformableViewForVisibleType == transformableViewForVisibleType2 || transformableViewForVisibleType2 == null) {
                        transformableViewForVisibleType.setVisible(true);
                    } else {
                        this.mAnimationStartVisibleType = this.mVisibleType;
                        transformableViewForVisibleType.transformFrom(transformableViewForVisibleType2);
                        getViewForVisibleType(iCalculateVisibleType).setVisibility(0);
                        updateShownWrapper(iCalculateVisibleType);
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.this$0 = this;
                        anonymousClass2.val$hiddenView = transformableViewForVisibleType2;
                        VarHandle.storeStoreFence();
                        transformableViewForVisibleType2.transformTo(transformableViewForVisibleType, anonymousClass2);
                        fireExpandedVisibleListenerIfVisible();
                    }
                }
                this.mVisibleType = iCalculateVisibleType;
                if (z5 && this.mFocusOnVisibilityChange) {
                    NotificationViewWrapper visibleWrapper = getVisibleWrapper(iCalculateVisibleType);
                    if (visibleWrapper != null && (expandButton = visibleWrapper.getExpandButton()) != null) {
                        expandButton.requestAccessibilityFocus();
                    }
                    this.mFocusOnVisibilityChange = false;
                }
                NotificationViewWrapper visibleWrapper2 = getVisibleWrapper(iCalculateVisibleType);
                if (visibleWrapper2 != null) {
                    visibleWrapper2.setContentHeight(this.mUnrestrictedContentHeight, getMinContentHeightHint());
                }
                updateBackgroundColor(z);
                return;
            }
            return;
        }
        int iCalculateVisibleType2 = calculateVisibleType();
        ExpandableNotificationRow expandableNotificationRow2 = this.mContainingNotification;
        if (expandableNotificationRow2 == null || !expandableNotificationRow2.isChildInGroup() || (notificationParent2 = this.mContainingNotification.getNotificationParent()) == null || !notificationParent2.mIsUserSwipingToExpandRow) {
            z4 = false;
        } else {
            Log.d("NotificationContentView", "should not animate to visible type when user expanding");
            z4 = true;
        }
        if (getTransformableViewForVisibleType(this.mVisibleType) == null || z4) {
            this.mVisibleType = iCalculateVisibleType2;
            updateViewVisibilities(iCalculateVisibleType2);
            updateBackgroundColor(false);
            return;
        }
        int i = this.mVisibleType;
        if (iCalculateVisibleType2 != i) {
            this.mTransformationStartVisibleType = i;
            TransformableView transformableViewForVisibleType3 = getTransformableViewForVisibleType(iCalculateVisibleType2);
            TransformableView transformableViewForVisibleType4 = getTransformableViewForVisibleType(this.mTransformationStartVisibleType);
            transformableViewForVisibleType3.transformFrom(transformableViewForVisibleType4, 0.0f);
            getViewForVisibleType(iCalculateVisibleType2).setVisibility(0);
            transformableViewForVisibleType4.transformTo(transformableViewForVisibleType3, 0.0f);
            this.mVisibleType = iCalculateVisibleType2;
            updateBackgroundColor(true);
        }
        if (this.mForceSelectNextLayout) {
            forceUpdateVisibility(0, this.mContractedChild, this.mContractedWrapper);
            forceUpdateVisibility(1, this.mExpandedChild, this.mExpandedWrapper);
            forceUpdateVisibility(2, this.mHeadsUpChild, this.mHeadsUpWrapper);
            HybridNotificationView hybridNotificationView = this.mSingleLineView;
            forceUpdateVisibility(3, hybridNotificationView, hybridNotificationView);
            updateShownWrapper(this.mVisibleType);
            fireExpandedVisibleListenerIfVisible();
            this.mAnimationStartVisibleType = -1;
            notifySubtreeForAccessibilityContentChange();
        }
        int i2 = this.mTransformationStartVisibleType;
        if (i2 == -1 || this.mVisibleType == i2 || getViewForVisibleType(i2) == null) {
            updateViewVisibilities(iCalculateVisibleType2);
            updateBackgroundColor(false);
            return;
        }
        TransformableView transformableViewForVisibleType5 = getTransformableViewForVisibleType(this.mVisibleType);
        TransformableView transformableViewForVisibleType6 = getTransformableViewForVisibleType(this.mTransformationStartVisibleType);
        int viewHeight = getViewHeight(this.mTransformationStartVisibleType, false);
        int viewHeight2 = getViewHeight(this.mVisibleType, false);
        int iAbs = Math.abs(this.mContentHeight - viewHeight);
        int iAbs2 = Math.abs(viewHeight2 - viewHeight);
        float fMin = 1.0f;
        if (iAbs2 == 0) {
            StringBuilder sb = new StringBuilder("the total transformation distance is 0\n StartType: ");
            RectList$$ExternalSyntheticOutline0.m(this.mTransformationStartVisibleType, viewHeight, " height: ", "\n VisibleType: ", sb);
            RectList$$ExternalSyntheticOutline0.m(this.mVisibleType, viewHeight2, " height: ", "\n mContentHeight: ", sb);
            sb.append(this.mContentHeight);
            Log.wtf("NotificationContentView", sb.toString());
        } else {
            fMin = Math.min(1.0f, iAbs / iAbs2);
        }
        transformableViewForVisibleType5.transformFrom(transformableViewForVisibleType6, fMin);
        transformableViewForVisibleType6.transformTo(transformableViewForVisibleType5, fMin);
        NotificationViewWrapper visibleWrapper3 = getVisibleWrapper(this.mVisibleType);
        int customBackgroundColor = visibleWrapper3 != null ? visibleWrapper3.getCustomBackgroundColor() : 0;
        NotificationViewWrapper visibleWrapper4 = getVisibleWrapper(this.mTransformationStartVisibleType);
        int customBackgroundColor2 = visibleWrapper4 != null ? visibleWrapper4.getCustomBackgroundColor() : 0;
        if (customBackgroundColor != customBackgroundColor2) {
            if (customBackgroundColor2 == 0) {
                customBackgroundColor2 = this.mContainingNotification.getBackgroundColorWithoutTint();
            }
            if (customBackgroundColor == 0) {
                customBackgroundColor = this.mContainingNotification.getBackgroundColorWithoutTint();
            }
            customBackgroundColor = NotificationUtils.interpolateColors(fMin, customBackgroundColor2, customBackgroundColor);
        }
        ExpandableNotificationRow expandableNotificationRow3 = this.mContainingNotification;
        if (expandableNotificationRow3.getShowingLayout() != this || customBackgroundColor == expandableNotificationRow3.mBgTint) {
            return;
        }
        expandableNotificationRow3.mBgTint = customBackgroundColor;
        expandableNotificationRow3.updateBackgroundTint(false);
    }

    @VisibleForTesting
    public void setAnimationStartVisibleType(int i) {
        this.mAnimationStartVisibleType = i;
    }

    public void setBackgroundTintColor(int i) {
        StatusBarNotification statusBarNotification = this.mSbn;
        boolean z = statusBarNotification != null && statusBarNotification.getNotification().isColorized();
        SmartReplyView smartReplyView = this.mExpandedSmartReplyView;
        if (smartReplyView != null) {
            smartReplyView.setBackgroundTintColor(i, z);
        }
        SmartReplyView smartReplyView2 = this.mHeadsUpSmartReplyView;
        if (smartReplyView2 != null) {
            smartReplyView2.setBackgroundTintColor(i, z);
        }
        RemoteInputView remoteInputView = this.mExpandedRemoteInput;
        if (remoteInputView != null) {
            remoteInputView.setBackgroundTintColor(i, z);
        }
        RemoteInputView remoteInputView2 = this.mHeadsUpRemoteInput;
        if (remoteInputView2 != null) {
            remoteInputView2.setBackgroundTintColor(i, z);
        }
    }

    public void setBottomOverlap(int i) {
        this.mBottomOverlap = i;
        updateClipping();
    }

    public void setBubblesEnabledForUser(boolean z) {
        this.mBubblesEnabledForUser = z;
        applyBubbleAction(this.mExpandedChild);
        applyBubbleAction(this.mHeadsUpChild);
    }

    public void setClipBottomAmount(int i) {
        Rect clipBounds = getClipBounds();
        if (this.mClipBottomAmount == 0 && i == 0 && (clipBounds == null || clipBounds.bottom >= ((int) (this.mUnrestrictedContentHeight - getTranslationY())))) {
            return;
        }
        this.mClipBottomAmount = i;
        updateClipping();
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
        super.setClipChildren(z && !this.mRemoteInputVisible);
    }

    public void setClipToActualHeight(boolean z) {
        this.mClipToActualHeight = z;
        updateClipping();
    }

    public void setClipTopAmount(int i) {
        Rect clipBounds = getClipBounds();
        if (i == 0 && this.mClipTopAmount == 0 && (clipBounds == null || clipBounds.top == 0)) {
            return;
        }
        this.mClipTopAmount = i;
        updateClipping();
    }

    public void setContainingNotification(ExpandableNotificationRow expandableNotificationRow) {
        this.mContainingNotification = expandableNotificationRow;
    }

    public boolean setContentAnimationRunning(boolean z) {
        if (z == this.mContentAnimating) {
            return false;
        }
        NotificationViewWrapper notificationViewWrapper = this.mContractedWrapper;
        if (notificationViewWrapper != null) {
            notificationViewWrapper.setAnimationsRunning(z);
        }
        NotificationViewWrapper notificationViewWrapper2 = this.mExpandedWrapper;
        if (notificationViewWrapper2 != null) {
            notificationViewWrapper2.setAnimationsRunning(z);
        }
        NotificationViewWrapper notificationViewWrapper3 = this.mHeadsUpWrapper;
        if (notificationViewWrapper3 != null) {
            notificationViewWrapper3.setAnimationsRunning(z);
        }
        this.mContentAnimating = z;
        return true;
    }

    public void setContentHeight(int i) {
        this.mUnrestrictedContentHeight = Math.max(i, getMinHeight());
        this.mContentHeight = Math.min(this.mUnrestrictedContentHeight, (this.mContainingNotification.getIntrinsicHeight() - getExtraRemoteInputHeight(this.mExpandedRemoteInput)) - getExtraRemoteInputHeight(this.mHeadsUpRemoteInput));
        selectLayout(this.mAnimate, false);
        if (this.mContractedChild == null) {
            return;
        }
        int minContentHeightHint = getMinContentHeightHint();
        NotificationViewWrapper visibleWrapper = getVisibleWrapper(this.mVisibleType);
        if (visibleWrapper != null) {
            visibleWrapper.setContentHeight(this.mUnrestrictedContentHeight, minContentHeightHint);
        }
        NotificationViewWrapper visibleWrapper2 = getVisibleWrapper(this.mTransformationStartVisibleType);
        if (visibleWrapper2 != null) {
            visibleWrapper2.setContentHeight(this.mUnrestrictedContentHeight, minContentHeightHint);
        }
        updateClipping();
        invalidateOutline();
    }

    public void setContentHeightAnimating(boolean z) {
        if (z) {
            return;
        }
        this.mContentHeightAtAnimationStart = -1;
    }

    public void setContractedChild(@Nullable View view) {
        View view2 = this.mContractedChild;
        if (view2 != null) {
            this.mOnContentViewInactiveListeners.remove(view2);
            this.mContractedChild.animate().cancel();
            removeView(this.mContractedChild);
        }
        if (view != null) {
            addView(view);
            this.mContractedChild = view;
            this.mContractedWrapper = NotificationViewWrapper.wrap(getContext(), view, this.mContainingNotification);
            updateShownWrapper(this.mVisibleType);
            return;
        }
        this.mContractedChild = null;
        this.mContractedWrapper = null;
        if (this.mTransformationStartVisibleType == 0) {
            this.mTransformationStartVisibleType = -1;
        }
    }

    @VisibleForTesting
    public void setContractedWrapper(NotificationViewWrapper notificationViewWrapper) {
        this.mContractedWrapper = notificationViewWrapper;
    }

    public void setExpandClickListener(View.OnClickListener onClickListener) {
        this.mExpandClickListener = onClickListener;
    }

    public void setExpandedChild(@Nullable View view) {
        if (this.mExpandedChild != null) {
            this.mPreviousExpandedRemoteInputIntent = null;
            RemoteInputView remoteInputView = this.mExpandedRemoteInput;
            if (remoteInputView != null) {
                remoteInputView.onNotificationUpdateOrReset();
                if (this.mExpandedRemoteInput.isActive()) {
                    RemoteInputViewController remoteInputViewController = this.mExpandedRemoteInputController;
                    if (remoteInputViewController != null) {
                        this.mPreviousExpandedRemoteInputIntent = remoteInputViewController.getPendingIntent();
                    }
                    RemoteInputView remoteInputView2 = this.mExpandedRemoteInput;
                    this.mCachedExpandedRemoteInput = remoteInputView2;
                    this.mCachedExpandedRemoteInputViewController = this.mExpandedRemoteInputController;
                    remoteInputView2.dispatchStartTemporaryDetach();
                    ((ViewGroup) this.mExpandedRemoteInput.getParent()).removeView(this.mExpandedRemoteInput);
                }
            }
            this.mOnContentViewInactiveListeners.remove(this.mExpandedChild);
            this.mExpandedChild.animate().cancel();
            removeView(this.mExpandedChild);
            this.mExpandedRemoteInput = null;
            RemoteInputViewController remoteInputViewController2 = this.mExpandedRemoteInputController;
            if (remoteInputViewController2 != null) {
                ((RemoteInputViewControllerImpl) remoteInputViewController2).unbind();
            }
            this.mExpandedRemoteInputController = null;
        }
        if (view == null) {
            this.mExpandedChild = null;
            this.mExpandedWrapper = null;
            if (this.mTransformationStartVisibleType == 1) {
                this.mTransformationStartVisibleType = -1;
            }
            if (this.mVisibleType == 1) {
                selectLayout(false, true);
                return;
            }
            return;
        }
        addView(view);
        this.mExpandedChild = view;
        this.mExpandedWrapper = NotificationViewWrapper.wrap(getContext(), view, this.mContainingNotification);
        if (this.mContainingNotification != null) {
            View view2 = this.mExpandedChild;
            if (this.mSbn != null) {
                applyBubbleAction(view2);
            }
        }
        updateShownWrapper(this.mVisibleType);
    }

    public void setExpandedInflatedSmartReplies(@Nullable InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder) {
        this.mExpandedInflatedSmartReplies = inflatedSmartReplyViewHolder;
        if (inflatedSmartReplyViewHolder == null) {
            this.mExpandedSmartReplyView = null;
        }
    }

    @VisibleForTesting
    public void setExpandedWrapper(NotificationViewWrapper notificationViewWrapper) {
        this.mExpandedWrapper = notificationViewWrapper;
    }

    public void setGroupMembershipManager(GroupMembershipManager groupMembershipManager) {
    }

    public void setHeaderVisibleAmount(float f) {
        NotificationViewWrapper notificationViewWrapper = this.mContractedWrapper;
        if (notificationViewWrapper != null) {
            notificationViewWrapper.setHeaderVisibleAmount(f);
        }
        NotificationViewWrapper notificationViewWrapper2 = this.mHeadsUpWrapper;
        if (notificationViewWrapper2 != null) {
            notificationViewWrapper2.setHeaderVisibleAmount(f);
        }
        NotificationViewWrapper notificationViewWrapper3 = this.mExpandedWrapper;
        if (notificationViewWrapper3 != null) {
            notificationViewWrapper3.setHeaderVisibleAmount(f);
        }
    }

    public void setHeadsUp(boolean z) {
        this.mIsHeadsUp = z;
        selectLayout(false, true);
        updateExpandButtonsDuringLayout(this.mExpandable, false);
    }

    public void setHeadsUpAnimatingAway(boolean z) {
        ExpandableNotificationRow expandableNotificationRow;
        this.mHeadsUpAnimatingAway = z;
        NotificationContentViewExt notificationContentViewExt = this.mExt;
        if (notificationContentViewExt != null && (expandableNotificationRow = this.mContainingNotification) != null) {
            notificationContentViewExt.updateExpandButtons(z, expandableNotificationRow.isExpandable());
        }
        selectLayout(false, true);
    }

    public void setHeadsUpChild(@Nullable View view) {
        StatusBarNotification containingRowSbn;
        if (this.mHeadsUpChild != null) {
            this.mPreviousHeadsUpRemoteInputIntent = null;
            RemoteInputView remoteInputView = this.mHeadsUpRemoteInput;
            if (remoteInputView != null) {
                remoteInputView.onNotificationUpdateOrReset();
                if (this.mHeadsUpRemoteInput.isActive()) {
                    RemoteInputViewController remoteInputViewController = this.mHeadsUpRemoteInputController;
                    if (remoteInputViewController != null) {
                        this.mPreviousHeadsUpRemoteInputIntent = remoteInputViewController.getPendingIntent();
                    }
                    RemoteInputView remoteInputView2 = this.mHeadsUpRemoteInput;
                    this.mCachedHeadsUpRemoteInput = remoteInputView2;
                    this.mCachedHeadsUpRemoteInputViewController = this.mHeadsUpRemoteInputController;
                    remoteInputView2.dispatchStartTemporaryDetach();
                    ((ViewGroup) this.mHeadsUpRemoteInput.getParent()).removeView(this.mHeadsUpRemoteInput);
                }
            }
            this.mOnContentViewInactiveListeners.remove(this.mHeadsUpChild);
            this.mHeadsUpChild.animate().cancel();
            removeView(this.mHeadsUpChild);
            this.mHeadsUpRemoteInput = null;
            RemoteInputViewController remoteInputViewController2 = this.mHeadsUpRemoteInputController;
            if (remoteInputViewController2 != null) {
                ((RemoteInputViewControllerImpl) remoteInputViewController2).unbind();
            }
            this.mHeadsUpRemoteInputController = null;
        }
        if (view == null) {
            this.mHeadsUpChild = null;
            this.mHeadsUpWrapper = null;
            this.mIsHUNCompact = false;
            if (this.mTransformationStartVisibleType == 2) {
                this.mTransformationStartVisibleType = -1;
            }
            if (this.mVisibleType == 2) {
                selectLayout(false, true);
                return;
            }
            return;
        }
        addView(view);
        this.mHeadsUpChild = view;
        NotificationViewWrapper notificationViewWrapperWrap = NotificationViewWrapper.wrap(getContext(), view, this.mContainingNotification);
        this.mHeadsUpWrapper = notificationViewWrapperWrap;
        boolean z = notificationViewWrapperWrap instanceof NotificationCompactHeadsUpTemplateViewWrapper;
        this.mIsHUNCompact = z;
        if (z && this.mUiEventLogger != null && (containingRowSbn = getContainingRowSbn()) != null) {
            this.mUiEventLogger.logWithInstanceId(NotificationCompactHeadsUpEvent.NOTIFICATION_COMPACT_HUN_SHOWN, containingRowSbn.getUid(), containingRowSbn.getPackageName(), containingRowSbn.getInstanceId());
        }
        if (this.mContainingNotification != null) {
            View view2 = this.mHeadsUpChild;
            if (this.mSbn != null) {
                applyBubbleAction(view2);
            }
        }
        updateShownWrapper(this.mVisibleType);
    }

    public void setHeadsUpInflatedSmartReplies(@Nullable InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder) {
        this.mHeadsUpInflatedSmartReplies = inflatedSmartReplyViewHolder;
        if (inflatedSmartReplyViewHolder == null) {
            this.mHeadsUpSmartReplyView = null;
        }
    }

    @VisibleForTesting
    public void setHeadsUpWrapper(NotificationViewWrapper notificationViewWrapper) {
        this.mHeadsUpWrapper = notificationViewWrapper;
    }

    public void setInflatedSmartReplyState(@NonNull InflatedSmartReplyState inflatedSmartReplyState) {
        this.mCurrentSmartReplyState = inflatedSmartReplyState;
    }

    public void setIsChildInGroup(boolean z) {
        boolean z2 = this.mIsChildInGroup != z;
        this.mIsChildInGroup = z;
        if (this.mContractedChild != null) {
            this.mContractedWrapper.setIsChildInGroup(z);
        }
        if (this.mExpandedChild != null) {
            this.mExpandedWrapper.setIsChildInGroup(this.mIsChildInGroup);
        }
        if (this.mHeadsUpChild != null) {
            this.mHeadsUpWrapper.setIsChildInGroup(this.mIsChildInGroup);
        }
        if (z2) {
            selectLayout(false, false);
        }
    }

    public void setIsLowPriority(boolean z) {
    }

    public void setLegacy(boolean z) {
        this.mLegacy = z;
        updateLegacy();
    }

    @Override // com.android.systemui.statusbar.notification.NotificationFadeAware
    public void setNotificationFaded(boolean z) {
        NotificationViewWrapper notificationViewWrapper = this.mContractedWrapper;
        if (notificationViewWrapper != null) {
            notificationViewWrapper.setNotificationFaded(z);
        }
        NotificationViewWrapper notificationViewWrapper2 = this.mHeadsUpWrapper;
        if (notificationViewWrapper2 != null) {
            notificationViewWrapper2.setNotificationFaded(z);
        }
        NotificationViewWrapper notificationViewWrapper3 = this.mExpandedWrapper;
        if (notificationViewWrapper3 != null) {
            notificationViewWrapper3.setNotificationFaded(z);
        }
        HybridNotificationView hybridNotificationView = this.mSingleLineView;
        if (hybridNotificationView != null) {
            hybridNotificationView.setNotificationFaded(z);
        }
    }

    public void setNotificationWhen(long j) {
        NotificationViewWrapper notificationViewWrapper = getNotificationViewWrapper();
        if (notificationViewWrapper instanceof NotificationHeaderViewWrapper) {
            ((NotificationHeaderViewWrapper) notificationViewWrapper).setNotificationWhen(j);
        }
    }

    public void setOnExpandedVisibleListener(Runnable runnable) {
        this.mExpandedVisibleListener = runnable;
        fireExpandedVisibleListenerIfVisible();
    }

    public void setRecentlyAudiblyAlerted(boolean z) {
        if (this.mContractedChild != null) {
            this.mContractedWrapper.setRecentlyAudiblyAlerted(z);
        }
        if (this.mExpandedChild != null) {
            this.mExpandedWrapper.setRecentlyAudiblyAlerted(z);
        }
        if (this.mHeadsUpChild != null) {
            this.mHeadsUpWrapper.setRecentlyAudiblyAlerted(z);
        }
    }

    public void setRemoteInputController(RemoteInputController remoteInputController) {
        this.mRemoteInputController = remoteInputController;
    }

    public void setRemoteInputVisible(boolean z) {
        this.mRemoteInputVisible = z;
        setClipChildren(!z);
        setActionsImportanceForAccessibility(z ? 4 : 0);
        if (this.mContainingNotification == null || this.mPeopleIdentifier == null) {
            return;
        }
        this.mExt.updateActionsButtonVisible(z, getViewForVisibleType(this.mVisibleType));
    }

    public void setSingleLineView(@Nullable HybridNotificationView hybridNotificationView) {
        HybridNotificationView hybridNotificationView2 = this.mSingleLineView;
        if (hybridNotificationView2 != null) {
            this.mOnContentViewInactiveListeners.remove(hybridNotificationView2);
            this.mSingleLineView.animate().cancel();
            removeView(this.mSingleLineView);
        }
        if (hybridNotificationView != null) {
            addView(hybridNotificationView);
            this.mSingleLineView = hybridNotificationView;
        } else {
            this.mSingleLineView = null;
            if (this.mTransformationStartVisibleType == 3) {
                this.mTransformationStartVisibleType = -1;
            }
        }
    }

    public void setSingleLineWidthIndention(int i) {
        if (i != this.mSingleLineWidthIndention) {
            this.mSingleLineWidthIndention = i;
            this.mContainingNotification.forceLayout();
            forceLayout();
        }
    }

    public void setTopOverlap(int i) {
        this.mTopOverlap = i;
        updateClipping();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        updateClipping();
    }

    public void setUserExpanding(boolean z) {
        this.mUserExpanding = z;
        if (z) {
            this.mTransformationStartVisibleType = calculateVisibleType();
            Log.i("NotificationContentView", "setUserExpanding mTransformationStartVisibleType " + this.mTransformationStartVisibleType);
            return;
        }
        this.mTransformationStartVisibleType = -1;
        int iCalculateVisibleType = calculateVisibleType();
        this.mVisibleType = iCalculateVisibleType;
        updateViewVisibilities(iCalculateVisibleType);
        updateBackgroundColor(false);
    }

    @VisibleForTesting
    public boolean shouldShowBubbleButton() {
        return this.mBubblesEnabledForUser && (this.mContainingNotification.getEntryAdapter().getPeopleNotificationType() >= 2) && this.mContainingNotification.getEntryAdapter().getSbn().getNotification().getBubbleMetadata() != null;
    }

    public final void updateBackgroundColor(boolean z) {
        NotificationViewWrapper visibleWrapper = getVisibleWrapper(this.mVisibleType);
        int customBackgroundColor = visibleWrapper != null ? visibleWrapper.getCustomBackgroundColor() : 0;
        ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
        if (expandableNotificationRow.getShowingLayout() != this || customBackgroundColor == expandableNotificationRow.mBgTint) {
            return;
        }
        expandableNotificationRow.mBgTint = customBackgroundColor;
        expandableNotificationRow.updateBackgroundTint(z);
    }

    public final void updateClipping() {
        if (!this.mClipToActualHeight) {
            setClipBounds(null);
            return;
        }
        if (this.mExt.isOplusLogic()) {
            this.mExt.updateClipping$1();
            return;
        }
        int iMax = (int) (Math.max(this.mClipTopAmount, this.mTopOverlap) - getTranslationY());
        this.mClipBounds.set(0, iMax, getWidth(), Math.max(iMax, (int) ((this.mUnrestrictedContentHeight - Math.max(this.mClipBottomAmount, this.mBottomOverlap)) - getTranslationY())));
        setClipBounds(this.mClipBounds);
    }

    public final void updateExpandButtonsDuringLayout(boolean z, boolean z2) {
        this.mExpandable = z;
        View view = this.mExpandedChild;
        boolean z3 = false;
        if (view != null && view.getHeight() != 0 && ((this.mIsHeadsUp || this.mHeadsUpAnimatingAway) && this.mHeadsUpChild != null && this.mContainingNotification.canShowHeadsUp() ? !(this.mExpandedChild.getHeight() > this.mHeadsUpChild.getHeight() && this.mExt.isExpandable(this.mContainingNotification, false)) : !(this.mContractedChild != null && this.mExpandedChild.getHeight() > this.mContractedChild.getHeight() && this.mExt.isExpandable(this.mContainingNotification, false)))) {
            z = false;
        }
        if (z2 && this.mIsContentExpandable != z) {
            z3 = true;
        }
        if (this.mExpandedChild != null) {
            this.mExpandedWrapper.updateExpandability(z, this.mExpandClickListener, z3);
        }
        if (this.mContractedChild != null) {
            this.mContractedWrapper.updateExpandability(z, this.mExpandClickListener, z3);
        }
        if (this.mHeadsUpChild != null) {
            this.mHeadsUpWrapper.updateExpandability(z, this.mExpandClickListener, z3);
        }
        this.mIsContentExpandable = z;
    }

    public final void updateLegacy() {
        if (this.mContractedChild != null) {
            this.mContractedWrapper.setLegacy(this.mLegacy);
        }
        if (this.mExpandedChild != null) {
            this.mExpandedWrapper.setLegacy(this.mLegacy);
        }
        if (this.mHeadsUpChild != null) {
            this.mHeadsUpWrapper.setLegacy(this.mLegacy);
        }
    }

    public final void updateShownWrapper(int i) {
        NotificationViewWrapper visibleWrapper = isShown() ? getVisibleWrapper(i) : null;
        NotificationViewWrapper notificationViewWrapper = this.mShownWrapper;
        if (notificationViewWrapper != visibleWrapper) {
            this.mShownWrapper = visibleWrapper;
            if (notificationViewWrapper != null) {
                notificationViewWrapper.onContentShown(false);
            }
            if (visibleWrapper != null) {
                visibleWrapper.onContentShown(true);
            }
        }
    }

    public final void updateViewVisibilities(int i) {
        View view = this.mContractedChild;
        NotificationViewWrapper notificationViewWrapper = this.mContractedWrapper;
        if (view != null) {
            notificationViewWrapper.setVisible(i == 0);
        }
        View view2 = this.mExpandedChild;
        NotificationViewWrapper notificationViewWrapper2 = this.mExpandedWrapper;
        if (view2 != null) {
            notificationViewWrapper2.setVisible(i == 1);
        }
        View view3 = this.mHeadsUpChild;
        NotificationViewWrapper notificationViewWrapper3 = this.mHeadsUpWrapper;
        if (view3 != null) {
            notificationViewWrapper3.setVisible(i == 2);
        }
        HybridNotificationView hybridNotificationView = this.mSingleLineView;
        if (hybridNotificationView != null) {
            hybridNotificationView.setVisible(i == 3);
        }
        updateShownWrapper(i);
        fireExpandedVisibleListenerIfVisible();
        this.mAnimationStartVisibleType = -1;
        notifySubtreeForAccessibilityContentChange();
    }

    public NotificationViewWrapper getVisibleWrapper() {
        return getVisibleWrapper(this.mVisibleType);
    }

    public int getMinHeight() {
        return getMinHeight(false);
    }
}
