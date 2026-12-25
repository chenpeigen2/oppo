package com.android.systemui.statusbar.notification.stack;

import android.app.Notification;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.notification.stackednotification.NotificationGroupSplitEx;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.NotificationGroupingUtil;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.HybridGroupManager;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.android.systemui.statusbar.notification.row.wrapper.BundleHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationChildrenContainer extends ViewGroup implements NotificationFadeAware, Roundable {
    public static final AnimationProperties ALPHA_FADE_IN;
    public static final SourceType FROM_PARENT;

    @VisibleForTesting
    static final int NUMBER_OF_CHILDREN_BUNDLE_COLLAPSED = 0;

    @VisibleForTesting
    static final int NUMBER_OF_CHILDREN_BUNDLE_EXPANDED = 50;

    @VisibleForTesting
    static final int NUMBER_OF_CHILDREN_BUNDLE_SYSTEM_EXPANDED = 30;

    @VisibleForTesting
    public static final int NUMBER_OF_CHILDREN_WHEN_COLLAPSED = 3;

    @VisibleForTesting
    static final int NUMBER_OF_CHILDREN_WHEN_COLLAPSED_BUNDLED = 5;

    @VisibleForTesting
    static final int NUMBER_OF_CHILDREN_WHEN_SYSTEM_EXPANDED = 2;
    public int mActualHeight;
    public int mAdditionalExpandedHeaderMargin;
    public final List mAttachedChildren;
    public ComposeView mBundleHeaderView;
    public BundleHeaderViewModel mBundleHeaderViewModel;
    public BundleHeaderViewWrapper mBundleHeaderWrapper;
    public Path mChildClipPath;
    public int mChildPadding;
    public boolean mChildrenExpanded;
    public int mClipBottomAmount;
    public float mCollapsedBottomPadding;
    public int mCollapsedHeaderMargin;
    public ExpandableNotificationRow mContainingNotification;
    public boolean mContainingNotificationIsFaded;
    public ViewGroup mCurrentHeader;
    public int mCurrentHeaderTranslation;
    public float mDividerAlpha;
    public int mDividerHeight;
    public final List mDividers;
    public boolean mEnableShadowOnChildNotifications;
    public ViewState mExpandButtonViewState;
    public final ArrayMap mExpandedClipRect;
    public final NotificationChildrenContainerExt mExt;
    public NotificationHeaderView mGroupHeader;
    public NotificationHeaderViewWrapper mGroupHeaderWrapper;
    public ViewState mGroupOverFlowState;
    public NotificationGroupingUtil mGroupingUtil;
    public View.OnClickListener mHeaderClickListener;
    public int mHeaderHeight;
    public final Path mHeaderPath;
    public ViewState mHeaderViewState;
    public float mHeaderVisibleAmount;
    public boolean mHideDividersDuringExpand;
    public final HybridGroupManager mHybridGroupManager;
    public boolean mIsMinimized;
    public boolean mIsUserSwipingToExpandRow;
    public NotificationChildrenContainerLogger mLogger;
    public int mMinSingleLineHeight;
    public NotificationHeaderView mMinimizedGroupHeader;
    public NotificationHeaderViewWrapper mMinimizedGroupHeaderWrapper;
    public boolean mNeverAppliedGroupState;
    public TextView mOverflowNumber;
    public final NotificationChildrenContainerOverlayEx mOverlayEx;
    public int mRealHeight;
    public final RoundableState mRoundableState;
    public boolean mShowDividersWhenExpanded;
    public boolean mShowGroupCountInExpander;
    public ViewState mTopLineViewState;
    public int mTranslationForHeader;
    public int mUntruncatedChildCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ NotificationChildrenContainer this$0;
        public /* synthetic */ View val$removedOverflowNumber;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.removeTransientView(this.val$removedOverflowNumber);
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateAlpha = true;
        anonymousClass1.mAnimationFilter = animationFilter;
        VarHandle.storeStoreFence();
        ALPHA_FADE_IN = anonymousClass1.setDuration(200L);
        FROM_PARENT = SourceType.from("FromParent(NCC)");
    }

    public NotificationChildrenContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDividers = new ArrayList();
        this.mAttachedChildren = new ArrayList();
        this.mChildClipPath = null;
        this.mHeaderPath = new Path();
        this.mCurrentHeaderTranslation = 0;
        this.mHeaderVisibleAmount = 1.0f;
        this.mContainingNotificationIsFaded = false;
        this.mExpandedClipRect = new ArrayMap();
        NotificationChildrenContainerExt notificationChildrenContainerExt = (NotificationChildrenContainerExt) DependencyEx.sDependency.createNewInstance(NotificationChildrenContainerExt.class);
        this.mExt = notificationChildrenContainerExt;
        notificationChildrenContainerExt.bind(this);
        NotificationChildrenContainerOverlayEx notificationChildrenContainerOverlayEx = (NotificationChildrenContainerOverlayEx) DependencyEx.sDependency.createNewInstance(NotificationChildrenContainerOverlayEx.class);
        this.mOverlayEx = notificationChildrenContainerOverlayEx;
        notificationChildrenContainerOverlayEx.bind(this);
        this.mHybridGroupManager = new HybridGroupManager(getContext());
        this.mRoundableState = new RoundableState(this, this, 0.0f);
        initDimens$1$1();
        setClipChildren(false);
    }

    private int getAdditionalExpandedHeaderMargin() {
        return this.mAdditionalExpandedHeaderMargin;
    }

    private int getCollapsedHeaderMargin() {
        return isBundle() ? getHeaderHeight() : this.mCollapsedHeaderMargin;
    }

    private int getNumberOfChildrenWhenCollapsed() {
        if (isBundle()) {
            return 0;
        }
        return getContainingNotification().getEntryAdapter().isBundled() ? 5 : 3;
    }

    private int getNumberOfChildrenWhenExpanded() {
        return isBundle() ? 50 : 8;
    }

    private int getNumberOfChildrenWhenSystemExpanded() {
        return isBundle() ? 30 : 2;
    }

    private int getVisibleChildrenExpandHeight() {
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation + getAdditionalExpandedHeaderMargin() + this.mDividerHeight;
        int size = ((ArrayList) this.mAttachedChildren).size();
        int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
        int i = 0;
        for (int i2 = 0; i2 < size && i < maxAllowedVisibleChildren; i2++) {
            collapsedHeaderMargin = (int) (collapsedHeaderMargin + (((ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2)).isExpanded(true) ? r6.getMaxExpandHeight() : r6.getShowingLayout().getMinHeight(true)));
            i++;
        }
        return collapsedHeaderMargin;
    }

    private void setExpandButtonNumber(NotificationViewWrapper notificationViewWrapper) {
        this.mExt.setExpandButtonDefaultState(this.mChildrenExpanded);
        this.mExt.setExpandButtonLabelState(this.mContainingNotification, this.mChildrenExpanded);
        this.mExt.setExpandButtonNumber(this.mUntruncatedChildCount);
    }

    public final void addTransientView(View view, int i) {
        NotificationChildrenContainerLogger notificationChildrenContainerLogger = this.mLogger;
        if (notificationChildrenContainerLogger != null && (view instanceof ExpandableNotificationRow)) {
            notificationChildrenContainerLogger.addTransientRow(((ExpandableNotificationRow) view).getLoggingKey(), getContainingNotification().getLoggingKey(), i);
        }
        super.addTransientView(view, i);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final void applyRoundnessAndInvalidate() {
        if (getRoundableHeaderWrapper() != null) {
            getRoundableHeaderWrapper().requestTopRoundness(getTopRoundness(), FROM_PARENT, false);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mMinimizedGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.requestTopRoundness(getTopRoundness(), FROM_PARENT, false);
        }
        boolean z = true;
        for (int size = ((ArrayList) this.mAttachedChildren).size() - 1; size >= 0; size--) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(size);
            if (expandableNotificationRow.getVisibility() != 8) {
                expandableNotificationRow.requestRoundnessReset(NotificationSectionsManager.Companion.getGROUPING_DISABLED_SECTION());
                expandableNotificationRow.requestRoundness(0.0f, z ? getBottomRoundness() : 0.0f, FROM_PARENT, false);
                z = false;
            }
        }
        super.applyRoundnessAndInvalidate();
    }

    public final void applyState() {
        int size = ((ArrayList) this.mAttachedChildren).size();
        ViewState viewState = new ViewState(true);
        float groupExpandFraction = this.mIsUserSwipingToExpandRow ? getGroupExpandFraction() : 0.0f;
        boolean z = this.mExt.needShowDivider(((ViewGroup) this).mContext) && ((this.mChildrenExpanded && this.mShowDividersWhenExpanded) || ((!showingAsLowPriority() && (this.mIsUserSwipingToExpandRow || this.mContainingNotification.isGroupExpansionChanging())) && !this.mHideDividersDuringExpand));
        for (int i = 0; i < size; i++) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
            ExpandableViewState viewState2 = expandableNotificationRow.getViewState();
            viewState2.applyToView(expandableNotificationRow);
            View view = (View) ((ArrayList) this.mDividers).get(i);
            viewState.initFrom(view);
            viewState.setYTranslation(viewState2.getYTranslation() - this.mDividerHeight, "NotificationChildrenContainer.applyState.divider");
            float fInterpolate = (!this.mChildrenExpanded || viewState2.getAlpha() == 0.0f) ? 0.0f : this.mDividerAlpha;
            if (this.mIsUserSwipingToExpandRow && !showingAsLowPriority() && viewState2.getAlpha() != 0.0f) {
                fInterpolate = NotificationUtils.interpolate(0.0f, this.mDividerAlpha, Math.min(viewState2.getAlpha(), groupExpandFraction));
            }
            viewState.hidden = !z;
            viewState.setAlpha(fInterpolate, "divider");
            viewState.applyToView(view);
            expandableNotificationRow.setFakeShadowIntensity(0.0f, 0.0f, 0, 0);
        }
        ViewState viewState3 = this.mGroupOverFlowState;
        if (viewState3 != null) {
            viewState3.applyToView(this.mOverflowNumber);
            this.mNeverAppliedGroupState = false;
        }
        ViewState viewState4 = this.mHeaderViewState;
        if (viewState4 != null) {
            viewState4.applyToView(this.mGroupHeader);
        }
        showingAsLowPriority();
        updateChildrenClipping();
    }

    @VisibleForTesting
    public boolean childNeedsExpandedClipPath(ExpandableNotificationRow expandableNotificationRow) {
        return isBundle() && this.mChildrenExpanded && expandableNotificationRow.mIsSummaryWithChildren;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        float translationX;
        RectF rectF;
        Path path = this.mChildClipPath;
        boolean z2 = true;
        if (path != null) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                translationX = expandableNotificationRow.getTranslation();
                rectF = (RectF) this.mExpandedClipRect.get(expandableNotificationRow.getKey());
            } else {
                translationX = view.getTranslationX();
                rectF = null;
            }
            canvas.save();
            if (translationX != 0.0f) {
                path.offset(translationX, 0.0f);
                canvas.clipPath(path);
                path.offset(-translationX, 0.0f);
            } else {
                if (rectF != null) {
                    Path path2 = new Path(path);
                    path2.addRect(rectF, Path.Direction.CW);
                    path = path2;
                }
                canvas.clipPath(path);
            }
            z = true;
        } else {
            z = false;
        }
        if (((view instanceof NotificationHeaderView) || (isBundle() && (view instanceof ComposeView))) && getRoundableHeaderWrapper().hasRoundedCorner()) {
            float[] updatedRadii = getRoundableHeaderWrapper().getUpdatedRadii();
            this.mHeaderPath.reset();
            this.mHeaderPath.addRoundRect(view.getLeft(), view.getTranslationY() + view.getTop(), view.getRight(), view.getTranslationY() + view.getBottom(), updatedRadii, Path.Direction.CW);
            if (z) {
                z2 = z;
            } else {
                canvas.save();
            }
            canvas.clipPath(this.mHeaderPath);
            z = z2;
        }
        if (!z) {
            return super.drawChild(canvas, view, j);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return zDrawChild;
    }

    public List<ExpandableNotificationRow> getAttachedChildren() {
        return this.mAttachedChildren;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    public String getBundleHeaderDescription() {
        BundleHeaderViewModel bundleHeaderViewModel = this.mBundleHeaderViewModel;
        if (bundleHeaderViewModel != null) {
            return bundleHeaderViewModel.getHeaderContentDescription();
        }
        return null;
    }

    public float getChildRenderingStartPosition() {
        return getHeaderHeight() + this.mDividerHeight;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public int getClipHeight() {
        return Math.max(this.mActualHeight - this.mClipBottomAmount, 0);
    }

    public int getCollapsedHeight() {
        return getMinHeight(getMaxAllowedVisibleChildren(true), this.mCurrentHeaderTranslation, false);
    }

    public int getCollapsedHeightWithoutHeader() {
        return getMinHeight(getMaxAllowedVisibleChildren(true), 0, false);
    }

    public ExpandableNotificationRow getContainingNotification() {
        return this.mContainingNotification;
    }

    @VisibleForTesting
    public RectF getExpandedClipRect(ExpandableNotificationRow expandableNotificationRow) {
        float width = getWidth() / 2.0f;
        RectF rectF = new RectF();
        rectF.left = -width;
        rectF.top = 0.0f;
        rectF.bottom = this.mContainingNotification.getActualHeight();
        rectF.right = expandableNotificationRow.getWidth() + width;
        return rectF;
    }

    public NotificationChildrenContainerExt getExt() {
        return this.mExt;
    }

    public float getGroupExpandFraction() {
        int maxContentHeight = showingAsLowPriority() ? getMaxContentHeight() : getVisibleChildrenExpandHeight();
        int collapsedHeight = getCollapsedHeight();
        return Math.max(0.0f, Math.min(1.0f, (this.mActualHeight - collapsedHeight) / (maxContentHeight - collapsedHeight)));
    }

    public NotificationHeaderView getGroupHeader() {
        return this.mGroupHeader;
    }

    public int getHeaderHeight() {
        return isBundle() ? this.mBundleHeaderView.getMeasuredHeight() : this.mHeaderHeight;
    }

    public int getIntrinsicHeight() {
        int expandedBottomPadding;
        int iInterpolate;
        float maxAllowedVisibleChildren = getMaxAllowedVisibleChildren();
        if (showingAsLowPriority()) {
            return getHeaderHeight();
        }
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation;
        int size = ((ArrayList) this.mAttachedChildren).size();
        float groupExpandFraction = this.mIsUserSwipingToExpandRow ? getGroupExpandFraction() : 0.0f;
        int groupTopMargin = this.mExt.getGroupTopMargin(this.mIsUserSwipingToExpandRow, this.mChildrenExpanded, groupExpandFraction, collapsedHeaderMargin, size == 1, true, this);
        boolean z = this.mChildrenExpanded;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < size && i < maxAllowedVisibleChildren; i2++) {
            boolean z3 = this.mIsUserSwipingToExpandRow;
            if (z2) {
                iInterpolate = z3 ? (int) (NotificationUtils.interpolate(0.0f, getAdditionalExpandedHeaderMargin() + this.mDividerHeight, groupExpandFraction) + groupTopMargin) : groupTopMargin + (z ? getAdditionalExpandedHeaderMargin() + this.mDividerHeight : 0);
                z2 = false;
            } else if (z3) {
                iInterpolate = (int) (NotificationUtils.interpolate(this.mChildPadding, this.mDividerHeight, groupExpandFraction) + groupTopMargin);
            } else {
                iInterpolate = groupTopMargin + (z ? this.mDividerHeight : this.mChildPadding);
            }
            groupTopMargin = iInterpolate + ((ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2)).getIntrinsicHeight();
            i++;
        }
        int collapsedBottomPadding = this.mExt.getCollapsedBottomPadding(getResources(), (int) this.mCollapsedBottomPadding, ((ArrayList) this.mAttachedChildren).size() == 1);
        if (this.mIsUserSwipingToExpandRow) {
            expandedBottomPadding = (int) (NotificationUtils.interpolate(collapsedBottomPadding, 0.0f, groupExpandFraction) + groupTopMargin);
        } else if (z) {
            expandedBottomPadding = groupTopMargin + this.mExt.getExpandedBottomPadding(this.mDividerHeight, ((ArrayList) this.mAttachedChildren).size() == 1);
        } else {
            expandedBottomPadding = groupTopMargin + collapsedBottomPadding;
        }
        return this.mExt.updateIntrinsicHeight(this, getHeaderHeight(), this.mDividerHeight, expandedBottomPadding, size);
    }

    @VisibleForTesting
    public int getMaxAllowedVisibleChildren(boolean z) {
        if (!z && ((this.mChildrenExpanded || this.mContainingNotification.mIsUserSwipingToExpandRow) && !showingAsLowPriority())) {
            return getNumberOfChildrenWhenExpanded();
        }
        if (!z && ((OplusExpandableNotificationRowExImpl) this.mContainingNotification.mRowEx).isChildrenExpandedAnimating()) {
            return 8;
        }
        if (this.mExt.isOplusLogic()) {
            return 3;
        }
        if (!this.mIsMinimized) {
            ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
            if ((expandableNotificationRow.mOnKeyguard || !expandableNotificationRow.isExpanded(false)) && (!this.mContainingNotification.isHeadsUpState() || !this.mContainingNotification.canShowHeadsUp())) {
                return getNumberOfChildrenWhenCollapsed();
            }
        }
        return getNumberOfChildrenWhenSystemExpanded();
    }

    public int getMaxContentHeight() {
        if (showingAsLowPriority()) {
            return getMinHeight(2, this.mCurrentHeaderTranslation, true);
        }
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation + getAdditionalExpandedHeaderMargin();
        int size = ((ArrayList) this.mAttachedChildren).size();
        int i = 0;
        for (int i2 = 0; i2 < size && i < 8; i2++) {
            collapsedHeaderMargin = (int) (collapsedHeaderMargin + (((ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2)).isExpanded(true) ? r5.getMaxExpandHeight() : r5.getShowingLayout().getMinHeight(true)));
            i++;
        }
        return i > 0 ? (i * this.mDividerHeight) + collapsedHeaderMargin : collapsedHeaderMargin;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    public final int getMinHeight(int i, int i2, boolean z) {
        int maxExpandHeight;
        if (!z && showingAsLowPriority()) {
            return getHeaderHeight();
        }
        int groupTopPaddingWhenCollapsed = this.mExt.getGroupTopPaddingWhenCollapsed(getCollapsedHeaderMargin() + i2, ((ArrayList) this.mAttachedChildren).size() == 1, this);
        int size = ((ArrayList) this.mAttachedChildren).size();
        int i3 = 0;
        boolean z2 = true;
        for (int i4 = 0; i4 < size && i3 < i; i4++) {
            if (z2) {
                z2 = false;
            } else {
                groupTopPaddingWhenCollapsed += this.mChildPadding;
            }
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i4);
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                maxExpandHeight = expandableNotificationRow.isExpanded(true) ? expandableNotificationRow.getMaxExpandHeight() : expandableNotificationRow.getShowingLayout().getMinHeight(true);
            } else if (expandableNotificationRow.getSingleLineView() != null) {
                groupTopPaddingWhenCollapsed = this.mExt.getMinExpandHeight(expandableNotificationRow.getSingleLineView(), this.mMinSingleLineHeight) + groupTopPaddingWhenCollapsed;
                i3++;
            } else {
                maxExpandHeight = this.mMinSingleLineHeight;
            }
            groupTopPaddingWhenCollapsed += maxExpandHeight;
            i3++;
        }
        return this.mExt.getCollapsedBottomPadding(getResources(), (int) this.mCollapsedBottomPadding, ((ArrayList) this.mAttachedChildren).size() == 1) + groupTopPaddingWhenCollapsed;
    }

    public NotificationViewWrapper getMinimizedGroupHeaderWrapper() {
        return this.mMinimizedGroupHeaderWrapper;
    }

    public NotificationHeaderView getMinimizedNotificationHeader() {
        return this.mMinimizedGroupHeader;
    }

    public int getNotificationChildCount() {
        return ((ArrayList) this.mAttachedChildren).size();
    }

    public NotificationHeaderViewWrapper getNotificationHeaderWrapper() {
        return this.mGroupHeaderWrapper;
    }

    public NotificationViewWrapper getNotificationViewWrapper() {
        return this.mGroupHeaderWrapper;
    }

    public final int getPositionInLinearLayout(ExpandableNotificationRow expandableNotificationRow) {
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation + getAdditionalExpandedHeaderMargin();
        for (int i = 0; i < ((ArrayList) this.mAttachedChildren).size(); i++) {
            ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
            boolean z = expandableNotificationRow2.getVisibility() != 8;
            if (z) {
                collapsedHeaderMargin += this.mDividerHeight;
            }
            if (expandableNotificationRow2 == expandableNotificationRow) {
                return collapsedHeaderMargin;
            }
            if (z) {
                collapsedHeaderMargin = expandableNotificationRow2.getIntrinsicHeight() + collapsedHeaderMargin;
            }
        }
        return 0;
    }

    public Roundable getRoundableHeaderWrapper() {
        return isBundle() ? this.mBundleHeaderWrapper : this.mGroupHeaderWrapper;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public RoundableState getRoundableState() {
        return this.mRoundableState;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    public int getUntruncatedChildCount() {
        return this.mUntruncatedChildCount;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    public NotificationViewWrapper getVisibleWrapper() {
        return showingAsLowPriority() ? this.mMinimizedGroupHeaderWrapper : this.mGroupHeaderWrapper;
    }

    public final NotificationHeaderViewWrapper getWrapperForView$1(View view) {
        return view == this.mGroupHeader ? this.mGroupHeaderWrapper : this.mMinimizedGroupHeaderWrapper;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final View inflateDivider() {
        View viewInflate = LayoutInflater.from(((ViewGroup) this).mContext).inflate(R.layout.notification_children_divider, (ViewGroup) this, false);
        viewInflate.setAlpha(0.0f);
        return viewInflate;
    }

    public final void initDimens$1$1() {
        Resources resources = getResources();
        this.mChildPadding = resources.getDimensionPixelOffset(R.dimen.notification_children_padding);
        this.mDividerHeight = resources.getDimensionPixelOffset(R.dimen.notification_children_container_divider_height);
        this.mDividerAlpha = resources.getFloat(R.dimen.notification_divider_alpha);
        this.mCollapsedHeaderMargin = resources.getDimensionPixelOffset(R.dimen.notification_children_container_margin_top);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.notification_children_container_top_padding);
        this.mAdditionalExpandedHeaderMargin = dimensionPixelOffset;
        this.mHeaderHeight = this.mCollapsedHeaderMargin + dimensionPixelOffset;
        this.mCollapsedBottomPadding = resources.getDimensionPixelOffset(R.dimen.notification_children_collapsed_bottom_padding);
        this.mEnableShadowOnChildNotifications = resources.getBoolean(R.bool.config_enableShadowOnChildNotifications);
        this.mShowGroupCountInExpander = resources.getBoolean(R.bool.config_showNotificationGroupCountInExpander);
        this.mShowDividersWhenExpanded = resources.getBoolean(R.bool.config_showDividersWhenGroupNotificationExpanded);
        this.mHideDividersDuringExpand = resources.getBoolean(R.bool.config_hideDividersDuringExpand);
        this.mTranslationForHeader = resources.getDimensionPixelOffset(android.R.dimen.preference_screen_header_padding_side_material) - getCollapsedHeaderMargin();
        HybridGroupManager hybridGroupManager = this.mHybridGroupManager;
        Resources resources2 = hybridGroupManager.mContext.getResources();
        hybridGroupManager.mOverflowNumberSize = resources2.getDimensionPixelSize(R.dimen.group_overflow_number_size);
        hybridGroupManager.mOverflowNumberPadding = resources2.getDimensionPixelSize(R.dimen.group_overflow_number_padding);
        this.mMinSingleLineHeight = getResources().getDimensionPixelSize(R.dimen.conversation_single_line_face_pile_size);
        if (this.mBundleHeaderView != null) {
            Resources resources3 = getResources();
            this.mCollapsedHeaderMargin = getHeaderHeight();
            this.mAdditionalExpandedHeaderMargin = 0;
            this.mCollapsedBottomPadding = 0.0f;
            this.mDividerHeight = resources3.getDimensionPixelOffset(R.dimen.bundle_children_container_divider_height);
        }
        this.mExt.initDimens(resources);
        this.mOverlayEx.initDimens(resources);
    }

    public final ViewState initStateForGroupHeader(ViewState viewState) {
        if (viewState == null) {
            viewState = new ViewState(true);
        }
        viewState.initFrom(this.mGroupHeader);
        viewState.hidden = false;
        return viewState;
    }

    public final boolean isBundle() {
        return this.mBundleHeaderView != null;
    }

    @VisibleForTesting
    public boolean isUserSwipingToExpandRow() {
        return this.mIsUserSwipingToExpandRow;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateGroupOverflow();
        BundleHeaderViewWrapper bundleHeaderViewWrapper = this.mBundleHeaderWrapper;
        if (bundleHeaderViewWrapper != null) {
            bundleHeaderViewWrapper.recalculateRadius();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMin = Math.min(((ArrayList) this.mAttachedChildren).size(), getNumberOfChildrenWhenExpanded());
        for (int i5 = 0; i5 < iMin; i5++) {
            View view = (View) ((ArrayList) this.mAttachedChildren).get(i5);
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            ((View) ((ArrayList) this.mDividers).get(i5)).layout(0, 0, getWidth(), this.mDividerHeight);
        }
        if (this.mOverflowNumber != null) {
            int width = getLayoutDirection() == 1 ? 0 : getWidth() - this.mOverflowNumber.getMeasuredWidth();
            int measuredWidth = this.mOverflowNumber.getMeasuredWidth() + width;
            TextView textView = this.mOverflowNumber;
            textView.layout(width, 0, measuredWidth, textView.getMeasuredHeight());
        }
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            notificationHeaderView.layout(0, 0, notificationHeaderView.getMeasuredWidth(), this.mGroupHeader.getMeasuredHeight());
        }
        NotificationHeaderView notificationHeaderView2 = this.mMinimizedGroupHeader;
        if (notificationHeaderView2 != null) {
            notificationHeaderView2.layout(0, 0, notificationHeaderView2.getMeasuredWidth(), this.mMinimizedGroupHeader.getMeasuredHeight());
        }
        ComposeView composeView = this.mBundleHeaderView;
        if (composeView != null) {
            composeView.layout(0, 0, composeView.getMeasuredWidth(), this.mBundleHeaderView.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        Trace.beginSection("NotificationChildrenContainer#onMeasure");
        int mode = View.MeasureSpec.getMode(i2);
        boolean z = mode == 1073741824;
        boolean z2 = mode == Integer.MIN_VALUE;
        int size = View.MeasureSpec.getSize(i2);
        if (z || z2) {
            i2 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        }
        int size2 = View.MeasureSpec.getSize(i);
        TextView textView2 = this.mOverflowNumber;
        if (textView2 != null) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE), i2);
        }
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            notificationHeaderView.measure(size2, 0);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mDividerHeight, 1073741824);
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + getAdditionalExpandedHeaderMargin();
        int iMin = Math.min(((ArrayList) this.mAttachedChildren).size(), getNumberOfChildrenWhenExpanded());
        int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
        int i3 = iMin > maxAllowedVisibleChildren ? maxAllowedVisibleChildren - 1 : -1;
        int i4 = 0;
        while (i4 < iMin) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i4);
            expandableNotificationRow.setSingleLineWidthIndention((i4 != i3 || (textView = this.mOverflowNumber) == null) ? 0 : textView.getMeasuredWidth());
            this.mExt.updateSingleLinePadding(expandableNotificationRow, i4);
            expandableNotificationRow.measure(i, i2);
            ((View) ((ArrayList) this.mDividers).get(i4)).measure(i, iMakeMeasureSpec);
            if (expandableNotificationRow.getVisibility() != 8) {
                collapsedHeaderMargin = expandableNotificationRow.getMeasuredHeight() + this.mDividerHeight + collapsedHeaderMargin;
            }
            i4++;
        }
        this.mRealHeight = collapsedHeaderMargin;
        if (mode != 0) {
            collapsedHeaderMargin = Math.min(collapsedHeaderMargin, size);
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeaderHeight(), 1073741824);
        NotificationHeaderView notificationHeaderView2 = this.mGroupHeader;
        if (notificationHeaderView2 != null) {
            notificationHeaderView2.measure(i, View.MeasureSpec.makeMeasureSpec(this.mExt.getScaleHeaderHeight(getHeaderHeight()), 1073741824));
        }
        NotificationHeaderView notificationHeaderView3 = this.mMinimizedGroupHeader;
        if (notificationHeaderView3 != null) {
            notificationHeaderView3.measure(i, iMakeMeasureSpec2);
        }
        ComposeView composeView = this.mBundleHeaderView;
        if (composeView != null) {
            composeView.measure(i, View.MeasureSpec.makeMeasureSpec(getHeaderHeight(), 0));
        }
        this.mExt.measureOplusExpandHeader(this, i, iMakeMeasureSpec2);
        this.mOverlayEx.measureGroupOverlay(size2, getCollapsedHeight());
        setMeasuredDimension(size2, collapsedHeaderMargin);
        Trace.endSection();
    }

    public final void onNotificationUpdated() {
        if (this.mShowGroupCountInExpander) {
            return;
        }
        int color = ((ViewGroup) this).mContext.getColor(android.R.color.profile_badge_2);
        HybridGroupManager hybridGroupManager = this.mHybridGroupManager;
        TextView textView = this.mOverflowNumber;
        hybridGroupManager.mOverflowNumberColor = color;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }

    public final boolean pointInView(float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (((ViewGroup) this).mRight - ((ViewGroup) this).mLeft)) + f3 && f2 < ((float) this.mRealHeight) + f3;
    }

    @VisibleForTesting
    public void recreateLowPriorityHeader(Notification.Builder builder) {
        StatusBarNotification sbn = this.mContainingNotification.getEntryAdapter().getSbn();
        if (sbn == null) {
            return;
        }
        if (!this.mIsMinimized) {
            removeView(this.mMinimizedGroupHeader);
            this.mMinimizedGroupHeader = null;
            this.mMinimizedGroupHeaderWrapper = null;
            return;
        }
        if (builder == null) {
            builder = Notification.Builder.recoverBuilder(getContext(), sbn.getNotification());
        }
        RemoteViews remoteViewsMakeLowPriorityContentView = builder.makeLowPriorityContentView(true);
        if (this.mMinimizedGroupHeader == null) {
            View view = (NotificationHeaderView) remoteViewsMakeLowPriorityContentView.apply(getContext(), this);
            this.mMinimizedGroupHeader = view;
            this.mExt.applyCollapsedGroupHeaderExpandButton(view);
            this.mMinimizedGroupHeader.setOnClickListener(this.mHeaderClickListener);
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) NotificationViewWrapper.wrap(getContext(), this.mMinimizedGroupHeader, this.mContainingNotification);
            this.mMinimizedGroupHeaderWrapper = notificationHeaderViewWrapper;
            NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda0 = new NotificationChildrenContainer$$ExternalSyntheticLambda0();
            notificationChildrenContainer$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            notificationHeaderViewWrapper.setOnRoundnessChangedListener(notificationChildrenContainer$$ExternalSyntheticLambda0);
            addView((View) this.mMinimizedGroupHeader, 0);
            invalidate();
        } else {
            remoteViewsMakeLowPriorityContentView.reapply(getContext(), this.mMinimizedGroupHeader);
            this.mExt.applyCollapsedGroupHeaderExpandButton(this.mMinimizedGroupHeader);
        }
        this.mMinimizedGroupHeaderWrapper.onContentUpdated(this.mContainingNotification);
        resetHeaderVisibilityIfNeeded(this.mMinimizedGroupHeader, showingAsLowPriority() ? this.mMinimizedGroupHeader : this.mGroupHeader);
    }

    public final void removeNotification(ExpandableNotificationRow expandableNotificationRow) {
        int iIndexOf = this.mAttachedChildren.indexOf(expandableNotificationRow);
        this.mAttachedChildren.remove(expandableNotificationRow);
        removeView(expandableNotificationRow);
        removeView((View) this.mDividers.remove(iIndexOf));
        expandableNotificationRow.setSystemChildExpanded(false);
        expandableNotificationRow.setNotificationFaded(false);
        expandableNotificationRow.setUserSwipingToExpandRow(false);
        if (!expandableNotificationRow.mRemoved) {
            NotificationGroupingUtil notificationGroupingUtil = this.mGroupingUtil;
            notificationGroupingUtil.getClass();
            if (expandableNotificationRow.getNotificationViewWrapper() != null) {
                for (int i = 0; i < notificationGroupingUtil.mProcessors.size(); i++) {
                    NotificationGroupingUtil.Processor processor = (NotificationGroupingUtil.Processor) notificationGroupingUtil.mProcessors.get(i);
                    processor.getClass();
                    if (expandableNotificationRow.mIsSummaryWithChildren) {
                        processor.applyToView(expandableNotificationRow.getNotificationViewWrapper().getNotificationHeader());
                    } else {
                        processor.applyToView(expandableNotificationRow.getPrivateLayout().getContractedChild());
                        processor.applyToView(expandableNotificationRow.getPrivateLayout().getHeadsUpChild());
                        processor.applyToView(expandableNotificationRow.getPrivateLayout().getExpandedChild());
                    }
                }
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    notificationGroupingUtil.sanitizeTopLine(expandableNotificationRow.getNotificationViewWrapper().getNotificationHeader(), expandableNotificationRow);
                } else {
                    NotificationContentView privateLayout = expandableNotificationRow.getPrivateLayout();
                    View contractedChild = privateLayout.getContractedChild();
                    if (contractedChild != null) {
                        notificationGroupingUtil.sanitizeTopLine((ViewGroup) contractedChild.findViewById(android.R.id.reconfigurable), expandableNotificationRow);
                    }
                    View headsUpChild = privateLayout.getHeadsUpChild();
                    if (headsUpChild != null) {
                        notificationGroupingUtil.sanitizeTopLine((ViewGroup) headsUpChild.findViewById(android.R.id.reconfigurable), expandableNotificationRow);
                    }
                    View expandedChild = privateLayout.getExpandedChild();
                    if (expandedChild != null) {
                        notificationGroupingUtil.sanitizeTopLine((ViewGroup) expandedChild.findViewById(android.R.id.reconfigurable), expandableNotificationRow);
                    }
                }
            }
        }
        expandableNotificationRow.requestRoundnessReset(FROM_PARENT, false);
        applyRoundnessAndInvalidate();
        this.mExt.onRemoveNotification(expandableNotificationRow);
    }

    public void removeTransientView(View view) {
        NotificationChildrenContainerLogger notificationChildrenContainerLogger = this.mLogger;
        if (notificationChildrenContainerLogger != null && (view instanceof ExpandableNotificationRow)) {
            notificationChildrenContainerLogger.removeTransientRow(((ExpandableNotificationRow) view).getLoggingKey(), getContainingNotification().getLoggingKey());
        }
        super.removeTransientView(view);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public final void resetHeaderVisibilityIfNeeded(View view, View view2) {
        if (view == null) {
            return;
        }
        if (view != this.mCurrentHeader && view != view2) {
            getWrapperForView$1(view).setVisible(false);
            view.setVisibility(4);
        }
        if (view != view2 || view.getVisibility() == 0) {
            return;
        }
        getWrapperForView$1(view).setVisible(true);
        view.setVisibility(0);
    }

    public void setActualHeight(int i) {
        if (this.mIsUserSwipingToExpandRow) {
            this.mActualHeight = i;
            float groupExpandFraction = getGroupExpandFraction();
            boolean zShowingAsLowPriority = showingAsLowPriority();
            if (this.mIsUserSwipingToExpandRow && showingAsLowPriority()) {
                float groupExpandFraction2 = getGroupExpandFraction();
                this.mGroupHeaderWrapper.transformFrom(this.mMinimizedGroupHeaderWrapper, groupExpandFraction2);
                this.mGroupHeader.setVisibility(0);
                this.mMinimizedGroupHeaderWrapper.transformTo(this.mGroupHeaderWrapper, groupExpandFraction2);
            }
            int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
            int size = ((ArrayList) this.mAttachedChildren).size();
            for (int i2 = 0; i2 < size; i2++) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2);
                float minHeight = zShowingAsLowPriority ? expandableNotificationRow.getShowingLayout().getMinHeight(false) : expandableNotificationRow.isExpanded(true) ? expandableNotificationRow.getMaxExpandHeight() : expandableNotificationRow.getShowingLayout().getMinHeight(true);
                if (i2 < maxAllowedVisibleChildren) {
                    expandableNotificationRow.setFinalActualHeight((int) NotificationUtils.interpolate(expandableNotificationRow.getShowingLayout().getMinHeight(false), minHeight, groupExpandFraction));
                } else {
                    expandableNotificationRow.setFinalActualHeight((int) minHeight);
                }
            }
        }
    }

    public void setBundleHeaderOnClickListener(View.OnClickListener onClickListener) {
        this.mBundleHeaderView.setOnClickListener(onClickListener);
    }

    public void setBundleHeaderView(ComposeView composeView) {
        Resources resources = getResources();
        this.mCollapsedHeaderMargin = getHeaderHeight();
        this.mAdditionalExpandedHeaderMargin = 0;
        this.mCollapsedBottomPadding = 0.0f;
        this.mDividerHeight = resources.getDimensionPixelOffset(R.dimen.bundle_children_container_divider_height);
        this.mBundleHeaderView = composeView;
        addView(composeView);
        BundleHeaderViewWrapper bundleHeaderViewWrapper = (BundleHeaderViewWrapper) NotificationViewWrapper.wrap(getContext(), this.mBundleHeaderView, this.mContainingNotification);
        this.mBundleHeaderWrapper = bundleHeaderViewWrapper;
        NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda0 = new NotificationChildrenContainer$$ExternalSyntheticLambda0();
        notificationChildrenContainer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        bundleHeaderViewWrapper.setOnRoundnessChangedListener(notificationChildrenContainer$$ExternalSyntheticLambda0);
        invalidate();
    }

    public void setBundleHeaderViewModel(BundleHeaderViewModel bundleHeaderViewModel) {
        this.mBundleHeaderViewModel = bundleHeaderViewModel;
        setChildrenExpanded(this.mContainingNotification.isGroupExpanded());
        invalidate();
    }

    public void setChildClipPath(Path path) {
        this.mChildClipPath = path;
        invalidate();
    }

    public void setChildrenExpanded(boolean z) {
        if (!z) {
            this.mActualHeight = 0;
        }
        boolean z2 = this.mChildrenExpanded != z;
        this.mChildrenExpanded = z;
        this.mExt.setExpandButtonDefaultState(z);
        this.mExt.setExpandButtonLabelState(this.mContainingNotification, this.mChildrenExpanded);
        if (this.mChildrenExpanded || this.mIsUserSwipingToExpandRow) {
            this.mExt.childResetRoundness(this.mAttachedChildren);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.setExpanded(z);
        }
        BundleHeaderViewModel bundleHeaderViewModel = this.mBundleHeaderViewModel;
        if (bundleHeaderViewModel != null) {
            bundleHeaderViewModel.setExpansionState(z);
        }
        int size = ((ArrayList) this.mAttachedChildren).size();
        for (int i = 0; i < size; i++) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
            if (!expandableNotificationRow.mIsSummaryWithChildren) {
                expandableNotificationRow.setChildrenExpanded(z);
            }
        }
        updateHeaderTouchability();
        if (this.mGroupHeader != null && z2) {
            this.mExt.updateChildrenContainerHeaderText();
        }
        ((NotificationGroupSplitEx) DependencyEx.sDependency.getDependency(NotificationGroupSplitEx.class)).onChildrenExpanded(z, getContainingNotification());
        this.mOverlayEx.onChildrenExpanded();
    }

    public void setClipBottomAmount(int i) {
        if (this.mClipBottomAmount == 0 && i == 0) {
            return;
        }
        this.mClipBottomAmount = i;
        updateChildrenClipping();
    }

    public void setCollapsedHeaderVisibleAmount(float f) {
        this.mHeaderVisibleAmount = f;
    }

    public void setContainingNotification(ExpandableNotificationRow expandableNotificationRow) {
        this.mContainingNotification = expandableNotificationRow;
        this.mGroupingUtil = new NotificationGroupingUtil(expandableNotificationRow);
    }

    public void setContentAlpha(float f) {
        if (this.mGroupHeader != null) {
            for (int i = 0; i < this.mGroupHeader.getChildCount(); i++) {
                this.mGroupHeader.getChildAt(i).setAlpha(f);
            }
        }
        Iterator<ExpandableNotificationRow> it = getAttachedChildren().iterator();
        while (it.hasNext()) {
            it.next().setContentAlpha(f);
        }
    }

    public void setHeaderClickListener(View.OnClickListener onClickListener) {
        this.mHeaderClickListener = onClickListener;
    }

    public void setHeaderVisibleAmount(float f) {
        if (this.mExt.isOplusLogic()) {
            return;
        }
        this.mHeaderVisibleAmount = f;
        this.mCurrentHeaderTranslation = (int) ((1.0f - f) * this.mTranslationForHeader);
    }

    public void setIsMinimized(boolean z) {
        this.mIsMinimized = z;
        if (this.mContainingNotification != null) {
            updateHeaderVisibility(false);
        }
        if (this.mIsUserSwipingToExpandRow) {
            setUserSwipingToExpandRow(true);
        }
    }

    public void setLogger(NotificationChildrenContainerLogger notificationChildrenContainerLogger) {
        this.mLogger = notificationChildrenContainerLogger;
    }

    @Override // com.android.systemui.statusbar.notification.NotificationFadeAware
    public void setNotificationFaded(boolean z) {
        this.mContainingNotificationIsFaded = z;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.setNotificationFaded(z);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = this.mMinimizedGroupHeaderWrapper;
        if (notificationHeaderViewWrapper2 != null) {
            notificationHeaderViewWrapper2.setNotificationFaded(z);
        }
        Iterator it = this.mAttachedChildren.iterator();
        while (it.hasNext()) {
            ((ExpandableNotificationRow) it.next()).setNotificationFaded(z);
        }
    }

    public void setNotificationGroupWhen(long j) {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.setNotificationWhen(j);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = this.mMinimizedGroupHeaderWrapper;
        if (notificationHeaderViewWrapper2 != null) {
            notificationHeaderViewWrapper2.setNotificationWhen(j);
        }
    }

    public void setOnKeyguard(boolean z) {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public void setRecentlyAudiblyAlerted(boolean z) {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.setRecentlyAudiblyAlerted(z);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = this.mMinimizedGroupHeaderWrapper;
        if (notificationHeaderViewWrapper2 != null) {
            notificationHeaderViewWrapper2.setRecentlyAudiblyAlerted(z);
        }
    }

    public void setUntruncatedChildCount(int i) {
        this.mUntruncatedChildCount = i;
        updateGroupOverflow();
    }

    public void setUserSwipingToExpandRow(boolean z) {
        this.mIsUserSwipingToExpandRow = z;
        if (!z) {
            updateHeaderVisibility(false);
        }
        int size = ((ArrayList) this.mAttachedChildren).size();
        for (int i = 0; i < size; i++) {
            ((ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i)).setUserSwipingToExpandRow(z && !showingAsLowPriority());
        }
        updateHeaderTouchability();
        this.mOverlayEx.setUserLocked(z);
    }

    public final boolean showingAsLowPriority() {
        return this.mIsMinimized && !this.mContainingNotification.isExpanded(false);
    }

    public final void startAnimationToState(AnimationProperties animationProperties) {
        int size = ((ArrayList) this.mAttachedChildren).size();
        ViewState viewState = new ViewState(true);
        float groupExpandFraction = getGroupExpandFraction();
        boolean z = this.mExt.needShowDivider(((ViewGroup) this).mContext) && ((this.mChildrenExpanded && this.mShowDividersWhenExpanded) || ((!showingAsLowPriority() && (this.mIsUserSwipingToExpandRow || this.mContainingNotification.isGroupExpansionChanging())) && !this.mHideDividersDuringExpand));
        for (int i = size - 1; i >= 0; i--) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
            ExpandableViewState viewState2 = expandableNotificationRow.getViewState();
            boolean z2 = animationProperties.getAnimationFilter().animateHeight;
            ((NotificationGroupSplitEx) DependencyEx.sDependency.getDependency(NotificationGroupSplitEx.class)).initGroupChildCustomDelay(expandableNotificationRow, animationProperties, i);
            ((NotificationGroupSplitEx) DependencyEx.sDependency.getDependency(NotificationGroupSplitEx.class)).initGroupChildCustomAnimType(expandableNotificationRow, animationProperties, i);
            viewState2.animateTo(expandableNotificationRow, animationProperties);
            AnimationFilter animationFilter = animationProperties.getAnimationFilter();
            animationFilter.animateHeight = z2 | animationFilter.animateHeight;
            if (i >= ((ArrayList) this.mDividers).size()) {
                break;
            }
            View view = (View) ((ArrayList) this.mDividers).get(i);
            viewState.initFrom(view);
            viewState.setYTranslation(viewState2.getYTranslation() - this.mDividerHeight, "NotificationChildrenContainer.startAnimationToState.divider");
            float fInterpolate = (!this.mChildrenExpanded || viewState2.getAlpha() == 0.0f) ? 0.0f : this.mDividerAlpha;
            if (this.mIsUserSwipingToExpandRow && !showingAsLowPriority() && viewState2.getAlpha() != 0.0f) {
                fInterpolate = NotificationUtils.interpolate(0.0f, this.mDividerAlpha, Math.min(viewState2.getAlpha(), groupExpandFraction));
            }
            viewState.hidden = !z;
            viewState.setAlpha(fInterpolate, "divider");
            viewState.animateTo(view, animationProperties);
            expandableNotificationRow.setFakeShadowIntensity(0.0f, 0.0f, 0, 0);
        }
        if (this.mOverflowNumber != null) {
            if (this.mNeverAppliedGroupState) {
                float alpha = this.mGroupOverFlowState.getAlpha();
                String alphaReason = this.mGroupOverFlowState.getAlphaReason();
                this.mGroupOverFlowState.setAlpha(0.0f, "group overflow init");
                this.mGroupOverFlowState.applyToView(this.mOverflowNumber);
                this.mGroupOverFlowState.setAlpha(alpha, alphaReason);
                this.mNeverAppliedGroupState = false;
            }
            this.mGroupOverFlowState.animateTo(this.mOverflowNumber, animationProperties);
        }
        if (this.mGroupHeader == null || this.mCurrentHeader != null) {
        }
        updateChildrenClipping();
    }

    public final void updateChildrenClipping() {
        boolean z;
        int i;
        ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
        if (expandableNotificationRow.mChildIsExpanding || this.mExt.needSkipChildrenClipping(expandableNotificationRow)) {
            return;
        }
        boolean zIsStackState = this.mExt.isStackState();
        boolean z2 = this.mContainingNotification.getVisibility() == 0;
        int size = ((ArrayList) this.mAttachedChildren).size();
        int actualHeight = this.mContainingNotification.getActualHeight() - this.mClipBottomAmount;
        for (int i2 = 0; i2 < size; i2++) {
            ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2);
            if (expandableNotificationRow2.getVisibility() != 8) {
                float translationY = expandableNotificationRow2.getTranslationY();
                float actualHeight2 = expandableNotificationRow2.getActualHeight() + translationY;
                float f = actualHeight;
                if (translationY > f) {
                    i = 0;
                    z = false;
                } else if (actualHeight2 > f) {
                    i = (int) (actualHeight2 - f);
                    z = true;
                } else {
                    z = true;
                    i = 0;
                }
                int iFixChildClipBottomAmount = this.mExt.fixChildClipBottomAmount(i, expandableNotificationRow2, this.mContainingNotification);
                if (z != (expandableNotificationRow2.getVisibility() == 0) && !zIsStackState && z2) {
                    expandableNotificationRow2.setVisibility(z ? 0 : 4);
                }
                expandableNotificationRow2.setClipBottomAmount(iFixChildClipBottomAmount);
                expandableNotificationRow2.getViewState().clipBottomAmount = iFixChildClipBottomAmount;
            }
        }
    }

    public final void updateGroupOverflow() {
        if (this.mShowGroupCountInExpander) {
            setExpandButtonNumber(this.mGroupHeaderWrapper);
            setExpandButtonNumber(this.mMinimizedGroupHeaderWrapper);
            return;
        }
        int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
        int i = this.mUntruncatedChildCount;
        if (i <= maxAllowedVisibleChildren) {
            View view = this.mOverflowNumber;
            if (view != null) {
                removeView(view);
                if (isShown() && isAttachedToWindow()) {
                    View view2 = this.mOverflowNumber;
                    addTransientView(view2, getTransientViewCount());
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = this;
                    anonymousClass2.val$removedOverflowNumber = view2;
                    VarHandle.storeStoreFence();
                    CrossFadeHelper.fadeOut(view2, 210L, anonymousClass2);
                }
                this.mOverflowNumber = null;
                this.mGroupOverFlowState = null;
                return;
            }
            return;
        }
        int i2 = i - maxAllowedVisibleChildren;
        HybridGroupManager hybridGroupManager = this.mHybridGroupManager;
        TextView textView = this.mOverflowNumber;
        if (textView == null) {
            textView = (TextView) ((LayoutInflater) hybridGroupManager.mContext.getSystemService(LayoutInflater.class)).inflate(R.layout.hybrid_overflow_number, (ViewGroup) this, false);
            addView(textView);
            textView.setTextColor(hybridGroupManager.mOverflowNumberColor);
        }
        String string = hybridGroupManager.mContext.getResources().getString(R.string.notification_group_overflow_indicator, Integer.valueOf(i2));
        if (!string.equals(textView.getText())) {
            textView.setText(string);
        }
        textView.setContentDescription(PluralMessageFormaterKt.icuMessageFormat(hybridGroupManager.mContext.getResources(), R.string.notification_group_overflow_description, i2));
        textView.setTextSize(0, hybridGroupManager.mOverflowNumberSize);
        textView.setPaddingRelative(textView.getPaddingStart(), textView.getPaddingTop(), hybridGroupManager.mOverflowNumberPadding, textView.getPaddingBottom());
        textView.setTextColor(hybridGroupManager.mOverflowNumberColor);
        this.mOverflowNumber = textView;
        if (this.mGroupOverFlowState == null) {
            this.mGroupOverFlowState = new ViewState(true);
            this.mNeverAppliedGroupState = true;
        }
    }

    public final void updateHeaderForExpansion(boolean z) {
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            if (z && this.mExt == null) {
                ColorDrawable colorDrawable = new ColorDrawable();
                colorDrawable.setColor(this.mContainingNotification.calculateBgColor(true, true));
                this.mGroupHeader.setHeaderBackgroundDrawable(colorDrawable);
            } else {
                notificationHeaderView.setHeaderBackgroundDrawable((Drawable) null);
            }
        }
        BundleHeaderViewModel bundleHeaderViewModel = this.mBundleHeaderViewModel;
        if (bundleHeaderViewModel != null) {
            if (!z) {
                bundleHeaderViewModel.setBackgroundDrawable(null);
                return;
            }
            ColorDrawable colorDrawable2 = new ColorDrawable();
            colorDrawable2.setColor(this.mContainingNotification.calculateBgColor(true, true));
            this.mBundleHeaderViewModel.setBackgroundDrawable(colorDrawable2);
        }
    }

    public final void updateHeaderTouchability() {
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            notificationHeaderView.setAcceptAllTouches(this.mChildrenExpanded || this.mIsUserSwipingToExpandRow);
        }
    }

    public final void updateHeaderVisibility(boolean z) {
        if (isBundle()) {
            return;
        }
        NotificationHeaderView notificationHeaderView = this.mCurrentHeader;
        NotificationHeaderView notificationHeaderView2 = showingAsLowPriority() ? this.mMinimizedGroupHeader : this.mGroupHeader;
        if (notificationHeaderView == notificationHeaderView2 || notificationHeaderView2 == null) {
            return;
        }
        if (z) {
            if (notificationHeaderView != null) {
                notificationHeaderView.setVisibility(0);
                notificationHeaderView2.setVisibility(0);
                TransformableView wrapperForView$1 = getWrapperForView$1(notificationHeaderView2);
                TransformableView wrapperForView$12 = getWrapperForView$1(notificationHeaderView);
                wrapperForView$1.transformFrom(wrapperForView$12);
                NotificationChildrenContainer$$ExternalSyntheticLambda3 notificationChildrenContainer$$ExternalSyntheticLambda3 = new NotificationChildrenContainer$$ExternalSyntheticLambda3();
                notificationChildrenContainer$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                wrapperForView$12.transformTo(wrapperForView$1, notificationChildrenContainer$$ExternalSyntheticLambda3);
                float f = notificationHeaderView2 == this.mGroupHeader ? 1.0f : 0.0f;
                float f2 = 1.0f - f;
                int size = ((ArrayList) this.mAttachedChildren).size();
                for (int i = 0; i < size && i < 2; i++) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
                    expandableNotificationRow.setAlpha(f2);
                    ViewState viewState = new ViewState(true);
                    viewState.initFrom(expandableNotificationRow);
                    viewState.setAlpha(f, "child alpha animation");
                    AnimationProperties animationProperties = ALPHA_FADE_IN;
                    animationProperties.setDelay(i * 50);
                    viewState.animateTo(expandableNotificationRow, animationProperties);
                }
            } else {
                z = false;
            }
        }
        if (!z) {
            getWrapperForView$1(notificationHeaderView2).setVisible(true);
            notificationHeaderView2.setVisibility(0);
            if (notificationHeaderView != null) {
                NotificationHeaderViewWrapper wrapperForView$13 = getWrapperForView$1(notificationHeaderView);
                if (wrapperForView$13 != null) {
                    wrapperForView$13.setVisible(false);
                }
                notificationHeaderView.setVisibility(4);
            }
        }
        resetHeaderVisibilityIfNeeded(this.mGroupHeader, notificationHeaderView2);
        resetHeaderVisibilityIfNeeded(this.mMinimizedGroupHeader, notificationHeaderView2);
        this.mCurrentHeader = notificationHeaderView2;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    public final void updateState(ExpandableViewState expandableViewState) {
        float groupExpandFraction;
        float expandButtonTranslation;
        float topLineTranslation;
        int additionalExpandedHeaderMargin;
        boolean z;
        float f;
        ExpandableViewState expandableViewState2 = expandableViewState;
        int size = ((ArrayList) this.mAttachedChildren).size();
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation;
        int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren();
        int i = maxAllowedVisibleChildren - 1;
        int i2 = 1;
        boolean z2 = this.mIsUserSwipingToExpandRow && !showingAsLowPriority();
        if (this.mIsUserSwipingToExpandRow) {
            groupExpandFraction = getGroupExpandFraction();
            maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
        } else {
            groupExpandFraction = 0.0f;
        }
        boolean z3 = this.mChildrenExpanded && !this.mContainingNotification.isGroupExpansionChanging();
        this.mExpandedClipRect.clear();
        int i3 = maxAllowedVisibleChildren;
        boolean z4 = z2;
        int groupTopMargin = this.mExt.getGroupTopMargin(z4, this.mChildrenExpanded, groupExpandFraction, collapsedHeaderMargin, size == 1, true, this);
        float f2 = 0.0f;
        boolean z5 = z4;
        int i4 = i3;
        int firstYPosition = this.mExt.getFirstYPosition(z5, groupExpandFraction, this.mChildrenExpanded, ((OplusExpandableNotificationRowExImpl) getContainingNotification().mRowEx).isChildrenExpandedAnimating(), groupTopMargin);
        StackedNotificationEx stackedNotificationEx = (StackedNotificationEx) DependencyEx.sDependency.getDependency(StackedNotificationEx.class);
        boolean z6 = true;
        int i5 = 0;
        while (i5 < size) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i5);
            expandableNotificationRow.updateChildrenStates();
            if (z6) {
                if (z5) {
                    additionalExpandedHeaderMargin = (int) (NotificationUtils.interpolate(f2, getAdditionalExpandedHeaderMargin() + this.mDividerHeight, groupExpandFraction) + firstYPosition);
                } else {
                    additionalExpandedHeaderMargin = firstYPosition + (this.mChildrenExpanded ? getAdditionalExpandedHeaderMargin() + this.mDividerHeight : 0);
                }
                z = false;
            } else {
                if (z5) {
                    additionalExpandedHeaderMargin = (int) (NotificationUtils.interpolate(this.mChildPadding, this.mDividerHeight, groupExpandFraction) + firstYPosition);
                } else {
                    additionalExpandedHeaderMargin = firstYPosition + (this.mChildrenExpanded ? this.mDividerHeight : ((OplusExpandableNotificationRowExImpl) expandableNotificationRow.mRowEx).isChildrenExpandedAnimating() ? 0 : this.mChildPadding);
                }
                z = z6;
            }
            ExpandableViewState viewState = expandableNotificationRow.getViewState();
            int intrinsicHeight = expandableNotificationRow.getIntrinsicHeight();
            viewState.height = intrinsicHeight;
            if (size == i2 && this.mChildrenExpanded) {
                viewState.setYTranslation(f2, "NotificationChildrenContainer.updateState.childCount=1");
            } else {
                viewState.setYTranslation(additionalExpandedHeaderMargin, "NotificationChildrenContainer.updateState.childCount!=1");
            }
            viewState.hidden = false;
            if (expandableNotificationRow.mExpandAnimationRunning || this.mContainingNotification.mChildIsExpanding) {
                f = 0.0f;
                viewState.setZTranslation(expandableNotificationRow.getTranslationZ());
            } else if (z3 && this.mEnableShadowOnChildNotifications) {
                viewState.setZTranslation(expandableViewState2.getZTranslation());
                f = 0.0f;
            } else {
                f = 0.0f;
                viewState.setZTranslation(0.0f);
            }
            viewState.hideSensitive = expandableViewState2.hideSensitive;
            viewState.clipTopAmount = 0;
            viewState.setAlpha(f, "ncc updateState");
            if (i5 < i4) {
                viewState.setAlpha(showingAsLowPriority() ? groupExpandFraction : 1.0f, "ncc overflow");
            } else if (groupExpandFraction == 1.0f && i5 <= i) {
                viewState.setAlpha(Math.max(0.0f, Math.min(1.0f, (this.mActualHeight - viewState.getYTranslation()) / viewState.height)), "ncc alpha");
            }
            viewState.location = expandableViewState2.location;
            viewState.inShelf = expandableViewState2.inShelf;
            if (!this.mChildrenExpanded && ((OplusExpandableNotificationRowExImpl) expandableNotificationRow.mRowEx).isChildrenExpandedAnimating()) {
                intrinsicHeight = 0;
            }
            int i6 = additionalExpandedHeaderMargin + intrinsicHeight;
            int i7 = z5 ? (int) (i6 * groupExpandFraction) : i6;
            if (childNeedsExpandedClipPath(expandableNotificationRow)) {
                this.mExpandedClipRect.put(expandableNotificationRow.getKey(), getExpandedClipRect(expandableNotificationRow));
            }
            stackedNotificationEx.updateStackedStateForChildren(expandableNotificationRow, viewState, expandableViewState2, i5);
            ExpandableViewState expandableViewState3 = expandableViewState2;
            boolean z7 = z5;
            this.mOverlayEx.updateGroupChildStateEx(expandableNotificationRow, expandableViewState3, i5, z7, groupExpandFraction, groupTopMargin);
            i5++;
            z5 = z7;
            i4 = i4;
            f2 = 0.0f;
            z6 = z;
            expandableViewState2 = expandableViewState3;
            firstYPosition = i7;
            i2 = 1;
        }
        ExpandableViewState expandableViewState4 = expandableViewState2;
        float f3 = f2;
        this.mOverlayEx.updateNotifParentStateEx(expandableViewState4, z5, groupExpandFraction);
        if (this.mOverflowNumber != null) {
            ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(Math.min(getMaxAllowedVisibleChildren(true), size) - 1);
            this.mGroupOverFlowState.copyFrom(expandableNotificationRow2.getViewState());
            if (this.mChildrenExpanded) {
                ViewState viewState2 = this.mGroupOverFlowState;
                viewState2.setYTranslation(viewState2.getYTranslation() + getCollapsedHeaderMargin(), "NotificationChildrenContainer.updateState.overflow.collapsed");
                this.mGroupOverFlowState.setAlpha(f3, "group overflow");
            } else {
                HybridNotificationView singleLineView = expandableNotificationRow2.getSingleLineView();
                if (singleLineView != null) {
                    TextView textView = singleLineView.getTextView();
                    if (textView.getVisibility() == 8) {
                        textView = singleLineView.getTitleView();
                    }
                    if (textView.getVisibility() != 8) {
                        singleLineView = textView;
                    }
                    this.mGroupOverFlowState.setAlpha(singleLineView.getAlpha(), "group overflow");
                    float yTranslation = this.mGroupOverFlowState.getYTranslation();
                    expandableNotificationRow2.getLocationOnScreen(NotificationUtils.sLocationBase);
                    singleLineView.getLocationOnScreen(NotificationUtils.sLocationOffset);
                    this.mGroupOverFlowState.setYTranslation(yTranslation + (r0[1] - r4[1]), "NotificationChildrenContainer.updateState.overflow");
                }
            }
        }
        if (this.mGroupHeader != null) {
            ViewState viewStateInitStateForGroupHeader = initStateForGroupHeader(this.mHeaderViewState);
            this.mHeaderViewState = viewStateInitStateForGroupHeader;
            if (this.mContainingNotification.mChildIsExpanding) {
                viewStateInitStateForGroupHeader.setZTranslation(this.mGroupHeader.getTranslationZ());
            } else if (z3) {
                viewStateInitStateForGroupHeader.setZTranslation(expandableViewState4.getZTranslation());
            } else {
                viewStateInitStateForGroupHeader.setZTranslation(f3);
            }
            this.mHeaderViewState.setYTranslation(this.mCurrentHeaderTranslation, "NotificationChildrenContainer.updateState.header");
            this.mHeaderViewState.setAlpha(this.mHeaderVisibleAmount, "header visible amount");
            if (this.mIsUserSwipingToExpandRow) {
                topLineTranslation = this.mGroupHeader.getTopLineTranslation() * groupExpandFraction;
                expandButtonTranslation = this.mGroupHeader.getExpandButtonTranslation() * groupExpandFraction;
            } else if (this.mChildrenExpanded) {
                topLineTranslation = this.mGroupHeader.getTopLineTranslation();
                expandButtonTranslation = this.mGroupHeader.getExpandButtonTranslation();
            } else {
                expandButtonTranslation = f3;
                topLineTranslation = expandButtonTranslation;
            }
            ViewState viewStateInitStateForGroupHeader2 = initStateForGroupHeader(this.mTopLineViewState);
            this.mTopLineViewState = viewStateInitStateForGroupHeader2;
            viewStateInitStateForGroupHeader2.setYTranslation(topLineTranslation, "NotificationChildrenContainer.updateState.topLine");
            ViewState viewStateInitStateForGroupHeader3 = initStateForGroupHeader(this.mExpandButtonViewState);
            this.mExpandButtonViewState = viewStateInitStateForGroupHeader3;
            viewStateInitStateForGroupHeader3.setYTranslation(expandButtonTranslation, "NotificationChildrenContainer.updateState.expandButton");
        }
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }

    @VisibleForTesting
    public int getMaxAllowedVisibleChildren() {
        return getMaxAllowedVisibleChildren(false);
    }

    public NotificationChildrenContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NotificationChildrenContainer(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public NotificationChildrenContainer(Context context) {
        this(context, null);
    }

    public int getMinHeight() {
        return getMinHeight(getNumberOfChildrenWhenCollapsed(), this.mCurrentHeaderTranslation, false);
    }
}
