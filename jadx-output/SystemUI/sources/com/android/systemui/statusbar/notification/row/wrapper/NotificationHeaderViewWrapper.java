package com.android.systemui.statusbar.notification.row.wrapper;

import android.app.Notification;
import android.content.Context;
import android.util.ArraySet;
import android.util.Pools;
import android.view.NotificationHeaderView;
import android.view.NotificationTopLineView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.OplusNotificationDateTimeView;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.NotificationCloseButton;
import com.android.internal.widget.NotificationExpandButton;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.ImageTransformState;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp;
import com.oplusos.systemui.common.BaseBinder;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.Stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationHeaderViewWrapper extends NotificationViewWrapper implements Roundable {
    public static final Interpolator LOW_PRIORITY_HEADER_CLOSE = new PathInterpolator(0.4f, 0.0f, 0.7f, 1.0f);
    public View mAltExpandTarget;
    public TextView mAppNameText;
    public View mAudiblyAlertedIcon;
    public NotificationCloseButton mCloseButton;
    public NotificationExpandButton mExpandButton;
    public TextView mHeaderText;
    public OplusNotificationHeaderViewWrapperEx mHeaderViewWrapperEx;
    public final AnonymousClass3 mHoverListener;
    public CachingIconView mIcon;
    public View mIconContainer;
    public boolean mIsLowPriority;
    public NotificationHeaderView mNotificationHeader;
    public NotificationTopLineView mNotificationTopLine;
    public final RoundableState mRoundableState;
    public RoundnessChangedListener mRoundnessChangedListener;
    public boolean mTransformLowPriorityTitle;
    public final AnonymousClass1 mTransformationHelper;
    public ImageView mWorkProfileImage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper$1, reason: invalid class name */
    public final class AnonymousClass1 extends ViewTransformationHelper {
        public AnonymousClass1() {
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper, com.android.systemui.statusbar.TransformableView
        public final TransformState getCurrentState(int i) {
            TransformState currentState = NotificationHeaderViewWrapper.this.mHeaderViewWrapperEx.getCurrentState(i, this);
            return currentState != null ? currentState : super.getCurrentState(i);
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper
        public final void resetTransformedView(View view) {
            if (NotificationHeaderViewWrapper.this.mHeaderViewWrapperEx.resetTransformedView(view, this)) {
                return;
            }
            super.resetTransformedView(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 extends ViewTransformationHelper.CustomTransformation {
        public /* synthetic */ NotificationHeaderViewWrapper this$0;

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final Interpolator getCustomInterpolator(int i, boolean z) {
            boolean z2 = this.this$0.mView instanceof NotificationHeaderView;
            if (i == 16) {
                return ((!z2 || z) && (z2 || !z)) ? NotificationHeaderViewWrapper.LOW_PRIORITY_HEADER_CLOSE : Interpolators.LINEAR_OUT_SLOW_IN;
            }
            return null;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformFrom(TransformState transformState, TransformableView transformableView, float f) {
            TransformState currentState;
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.this$0;
            if (!notificationHeaderViewWrapper.mIsLowPriority || !notificationHeaderViewWrapper.mTransformLowPriorityTitle || (currentState = transformableView.getCurrentState(1)) == null) {
                return false;
            }
            CrossFadeHelper.fadeIn(transformState.getTransformedView(), f, true);
            transformState.transformViewFrom(currentState, 17, this, f);
            currentState.recycle();
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformTo(TransformState transformState, TransformableView transformableView, float f) {
            TransformState currentState;
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.this$0;
            if (!notificationHeaderViewWrapper.mIsLowPriority || !notificationHeaderViewWrapper.mTransformLowPriorityTitle || (currentState = transformableView.getCurrentState(1)) == null) {
                return false;
            }
            CrossFadeHelper.fadeOut(transformState.getTransformedView(), f, true);
            transformState.transformViewTo(currentState, 17, this, f);
            currentState.recycle();
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface RoundnessChangedListener {
        void applyRoundnessAndInvalidate();
    }

    public NotificationHeaderViewWrapper(Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        super(context, view, expandableNotificationRow);
        VarHandle.storeStoreFence();
        this.mRoundableState = new RoundableState(this.mView, this, context.getResources().getDimension(R.dimen.notification_corner_radius));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.mTransformationHelper = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        anonymousClass1.setCustomTransformation(anonymousClass2, 1);
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx != null) {
            oplusNotificationHeaderViewWrapperEx.initBind(expandableNotificationRow);
        }
        View.OnClickListener dismissButtonOnClickListener = expandableNotificationRow.getDismissButtonOnClickListener();
        NotificationCloseButton notificationCloseButton = this.mCloseButton;
        if (notificationCloseButton == null || dismissButtonOnClickListener == null) {
            return;
        }
        notificationCloseButton.setOnClickListener(dismissButtonOnClickListener);
    }

    public final void addRemainingTransformTypes$1() {
        int id;
        View view = this.mView;
        AnonymousClass1 anonymousClass1 = this.mTransformationHelper;
        int size = anonymousClass1.mTransformedViews.size();
        for (int i = 0; i < size; i++) {
            for (View view2 = (View) anonymousClass1.mTransformedViews.valueAt(i); view2 != null && view2 != view.getParent(); view2 = (View) view2.getParent()) {
                view2.setTag(R.id.contains_transformed_view, Boolean.TRUE);
            }
        }
        Stack stack = new Stack();
        stack.push(view);
        while (!stack.isEmpty()) {
            View view3 = (View) stack.pop();
            if (((Boolean) view3.getTag(R.id.contains_transformed_view)) != null || (id = view3.getId()) == -1) {
                view3.setTag(R.id.contains_transformed_view, null);
                if ((view3 instanceof ViewGroup) && !anonymousClass1.mTransformedViews.containsValue(view3)) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                        stack.push(viewGroup.getChildAt(i2));
                    }
                }
            } else {
                anonymousClass1.addTransformedView(id, view3);
            }
        }
    }

    public final void addTransformedViews(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                this.mTransformationHelper.addTransformedView(view);
            }
        }
    }

    public final void addViewsTransformingToSimilar(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                this.mTransformationHelper.addViewTransformingToSimilar(view);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final void applyRoundnessAndInvalidate() {
        RoundnessChangedListener roundnessChangedListener = this.mRoundnessChangedListener;
        if (roundnessChangedListener != null) {
            roundnessChangedListener.applyRoundnessAndInvalidate();
        }
        super.applyRoundnessAndInvalidate();
    }

    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public int getClipHeight() {
        return this.mView.getHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper, com.android.systemui.statusbar.TransformableView
    public final TransformState getCurrentState(int i) {
        return this.mTransformationHelper.getCurrentState(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public View getExpandButton() {
        return this.mExpandButton;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public CachingIconView getIcon() {
        return this.mIcon;
    }

    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public NotificationHeaderView getNotificationHeader() {
        return this.mNotificationHeader;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public int getOriginalIconColor() {
        CachingIconView cachingIconView = this.mIcon;
        if (cachingIconView == null) {
            return 1;
        }
        return cachingIconView.getOriginalIconColor();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public RoundableState getRoundableState() {
        return this.mRoundableState;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public View getShelfTransformationTarget() {
        return this.mIcon;
    }

    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public BaseBinder makeEx() {
        if (this.mHeaderViewWrapperEx == null) {
            OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = (OplusNotificationHeaderViewWrapperEx) DependencyEx.sDependency.createNewInstance(OplusNotificationHeaderViewWrapperEx.class);
            this.mHeaderViewWrapperEx = oplusNotificationHeaderViewWrapperEx;
            oplusNotificationHeaderViewWrapperEx.setBase(this);
        }
        return this.mHeaderViewWrapperEx;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void onContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx == null || !oplusNotificationHeaderViewWrapperEx.proxyOnContentUpdated(expandableNotificationRow)) {
            this.mIsLowPriority = expandableNotificationRow.getEntryAdapter().isAmbient();
            this.mTransformLowPriorityTitle = (expandableNotificationRow.isChildInGroup() || expandableNotificationRow.mIsSummaryWithChildren) ? false : true;
            AnonymousClass1 anonymousClass1 = this.mTransformationHelper;
            ArraySet<View> allTransformingViews = anonymousClass1.getAllTransformingViews();
            resolveHeaderViews();
            updateTransformedTypes();
            addRemainingTransformTypes$1();
            updateCropToPaddingForImageViews();
            Notification notification = expandableNotificationRow.getEntryAdapter().getSbn().getNotification();
            CachingIconView cachingIconView = this.mIcon;
            if (cachingIconView != null) {
                Pools.SimplePool simplePool = ImageTransformState.sInstancePool;
                cachingIconView.setTag(R.id.image_icon_tag, notification.getSmallIcon());
            }
            ArraySet<View> allTransformingViews2 = anonymousClass1.getAllTransformingViews();
            for (int i = 0; i < allTransformingViews.size(); i++) {
                View viewValueAt = allTransformingViews.valueAt(i);
                if (!allTransformingViews2.contains(viewValueAt)) {
                    anonymousClass1.resetTransformedView(viewValueAt);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void onReinflated() {
        NotificationEntry entry;
        ExpandableNotificationRow expandableNotificationRow;
        NotificationChildrenContainer childrenContainer;
        NotificationChildrenContainerExt ext;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        super.onReinflated();
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx != null) {
            ((OplusNotificationHeaderViewWrapperExImp) oplusNotificationHeaderViewWrapperEx).cleanOldResource();
        }
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx2 = (OplusNotificationHeaderViewWrapperEx) makeEx();
        this.mHeaderViewWrapperEx = oplusNotificationHeaderViewWrapperEx2;
        oplusNotificationHeaderViewWrapperEx2.bindContext(this.mViewWrapperEx.getBindContext());
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) ((OplusNotificationHeaderViewWrapperExImp) this.mHeaderViewWrapperEx).getBase();
        if (notificationHeaderViewWrapper != null) {
            ExpandableNotificationRow expandableNotificationRow2 = notificationHeaderViewWrapper.mRow;
            notificationHeaderViewWrapper.resolveHeaderViews();
            if (expandableNotificationRow2 != null && (oplusExpandableNotificationRowEx = expandableNotificationRow2.mRowEx) != null) {
                ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).onNotificationUpdated(false);
            }
            if (expandableNotificationRow2 == null || (entry = expandableNotificationRow2.getEntry()) == null || (expandableNotificationRow = entry.row) == null || !expandableNotificationRow.mIsSummaryWithChildren || (childrenContainer = expandableNotificationRow2.getChildrenContainer()) == null || (ext = childrenContainer.getExt()) == null) {
                return;
            }
            ext.flushIcon(childrenContainer);
        }
    }

    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    public final void resolveHeaderViews() {
        this.mIcon = this.mView.findViewById(android.R.id.icon);
        this.mHeaderText = (TextView) this.mView.findViewById(android.R.id.keyguard);
        this.mAppNameText = (TextView) this.mView.findViewById(android.R.id.centerInside);
        this.mExpandButton = this.mView.findViewById(android.R.id.handwriting);
        this.mAltExpandTarget = this.mView.findViewById(android.R.id.bevel);
        this.mIconContainer = this.mView.findViewById(android.R.id.find_next);
        this.mWorkProfileImage = (ImageView) this.mView.findViewById(android.R.id.setup);
        this.mNotificationHeader = this.mView.findViewById(android.R.id.progress_percent);
        this.mNotificationTopLine = this.mView.findViewById(android.R.id.reconfigurable);
        this.mAudiblyAlertedIcon = this.mView.findViewById(android.R.id.autofill_save_title);
        this.mCloseButton = this.mView.findViewById(android.R.id.divider);
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx != null) {
            oplusNotificationHeaderViewWrapperEx.resolveHeaderViewsPlus();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void setExpanded(boolean z) {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationExpandButton notificationExpandButton = this.mExpandButton;
        if (notificationExpandButton == null || (expandableNotificationRow = this.mRow) == null || expandableNotificationRow.mIsSummaryWithChildren) {
            return;
        }
        notificationExpandButton.setExpanded(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void setIsChildInGroup(boolean z) {
        super.setIsChildInGroup(z);
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx != null) {
            oplusNotificationHeaderViewWrapperEx.setIsChildInGroup(false);
        }
        this.mTransformLowPriorityTitle = !z;
    }

    public void setNotificationWhen(long j) {
        OplusNotificationDateTimeView oplusNotificationDateTimeViewFindViewById = this.mView.findViewById(android.R.id.zoomControls);
        if (oplusNotificationDateTimeViewFindViewById instanceof OplusNotificationDateTimeView) {
            oplusNotificationDateTimeViewFindViewById.setTime(j);
        }
    }

    public void setOnRoundnessChangedListener(RoundnessChangedListener roundnessChangedListener) {
        this.mRoundnessChangedListener = roundnessChangedListener;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void setRecentlyAudiblyAlerted(boolean z) {
        View view = this.mAudiblyAlertedIcon;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void setRemoved() {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper;
        ExpandableNotificationRow expandableNotificationRow;
        String packageName;
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx == null || (notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) ((OplusNotificationHeaderViewWrapperExImp) oplusNotificationHeaderViewWrapperEx).getBase()) == null || (expandableNotificationRow = notificationHeaderViewWrapper.mRow) == null || (packageName = expandableNotificationRow.getEntry().getSbn().getPackageName()) == null) {
            return;
        }
        ((NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class)).removeHeaderIconBadgeDrawable(expandableNotificationRow.getEntry().getKey() + "|" + packageName);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper, com.android.systemui.statusbar.TransformableView
    public void setVisible(boolean z) {
        super.setVisible(z);
        this.mTransformationHelper.setVisible(z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper, com.android.systemui.statusbar.TransformableView
    public final void transformFrom(TransformableView transformableView) {
        this.mTransformationHelper.transformFrom(transformableView);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper, com.android.systemui.statusbar.TransformableView
    public final void transformTo(TransformableView transformableView, Runnable runnable) {
        this.mTransformationHelper.transformTo(transformableView, runnable);
    }

    public final void updateCropToPaddingForImageViews() {
        Stack stack = new Stack();
        stack.push(this.mView);
        while (!stack.isEmpty()) {
            View view = (View) stack.pop();
            if ((view instanceof ImageView) && view.getId() != 16909028) {
                ((ImageView) view).setCropToPadding(true);
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    stack.push(viewGroup.getChildAt(i));
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void updateExpandability(boolean z, View.OnClickListener onClickListener, boolean z2) {
        NotificationExpandButton notificationExpandButton;
        NotificationExpandButton notificationExpandButton2;
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx;
        View viewFindViewById;
        NotificationExpandButton notificationExpandButton3 = this.mExpandButton;
        if (notificationExpandButton3 != null && (viewFindViewById = notificationExpandButton3.findViewById(android.R.id.hard_keyboard_switch)) != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx2 = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx2 != null) {
            oplusNotificationHeaderViewWrapperEx2.setUpdateExpandability(z);
        }
        View view = this.mAltExpandTarget;
        if (view != null && (oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx) != null) {
            oplusNotificationHeaderViewWrapperEx.bindAltExpandTarget(view);
        }
        View view2 = this.mIconContainer;
        if (view2 != null) {
            view2.setOnClickListener(z ? onClickListener : null);
        }
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx3 = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx3 != null && (notificationExpandButton2 = this.mExpandButton) != null) {
            oplusNotificationHeaderViewWrapperEx3.bindExpandButton(notificationExpandButton2, z, onClickListener);
        }
        if (!z2 || (notificationExpandButton = this.mExpandButton) == null || notificationExpandButton.getParent() == null) {
            return;
        }
        this.mExpandButton.getParent().requestLayout();
    }

    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    public void updateTransformedTypes() {
        TextView textView;
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = this.mHeaderViewWrapperEx;
        if (oplusNotificationHeaderViewWrapperEx != null) {
            ((OplusNotificationHeaderViewWrapperExImp) oplusNotificationHeaderViewWrapperEx).proxyUpdateTransformedTypes();
            return;
        }
        AnonymousClass1 anonymousClass1 = this.mTransformationHelper;
        anonymousClass1.mTransformedViews.clear();
        anonymousClass1.mKeysTransformingToSimilar.clear();
        anonymousClass1.addTransformedView(0, this.mIcon);
        anonymousClass1.addTransformedView(6, this.mExpandButton);
        if (this.mIsLowPriority && (textView = this.mHeaderText) != null) {
            anonymousClass1.addTransformedView(1, textView);
        }
        addViewsTransformingToSimilar(this.mWorkProfileImage, this.mAudiblyAlertedIcon);
    }

    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper, com.android.systemui.statusbar.TransformableView
    public final void transformFrom(TransformableView transformableView, float f) {
        this.mTransformationHelper.transformFrom(transformableView, f);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper, com.android.systemui.statusbar.TransformableView
    public final void transformTo(TransformableView transformableView, float f) {
        this.mTransformationHelper.transformTo(transformableView, f);
    }
}
