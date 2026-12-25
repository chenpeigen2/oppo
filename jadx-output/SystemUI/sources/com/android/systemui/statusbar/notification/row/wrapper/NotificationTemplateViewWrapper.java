package com.android.systemui.statusbar.notification.row.wrapper;

import android.annotation.NonNull;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import android.util.ArraySet;
import android.util.Pools;
import android.view.NotificationHeaderView;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.internal.util.ContrastColorUtil;
import com.android.internal.widget.NotificationActionListLayout;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.UiOffloadThread;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.ImageTransformState;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl;
import com.oplusos.systemui.common.BaseBinder;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationTemplateViewWrapper extends NotificationHeaderViewWrapper {
    public NotificationActionListLayout mActions;
    public View mActionsContainer;
    public final boolean mAllowHideHeader;
    public TextView mAltTitle;
    public boolean mCanHideHeader;

    @NonNull
    final ArraySet<Integer> mCancelledPendingIntents;
    public int mContentHeight;
    public final int mFullHeaderTranslation;
    public float mHeaderTranslation;
    public ImageView mLeftIcon;
    public int mMinHeightHint;
    public ProgressBar mProgressBar;
    public View mRemoteInputHistory;
    public ImageView mRightIcon;
    public View mSmartReplyContainer;
    public OplusNotificationTemplateViewWrapperEx mTemplateViewWrapperEx;
    public TextView mText;
    public TextView mTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 extends ViewTransformationHelper.CustomTransformation {
        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean customTransformTarget(TransformState transformState, TransformState transformState2) {
            int[] laidOutLocationOnScreen = transformState2.getLaidOutLocationOnScreen();
            int[] laidOutLocationOnScreen2 = transformState.getLaidOutLocationOnScreen();
            transformState.setTransformationEndY(((transformState2.getTransformedView().getHeight() + laidOutLocationOnScreen[1]) - laidOutLocationOnScreen2[1]) * 0.33f);
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean initTransformation(TransformState transformState, TransformState transformState2) {
            int[] laidOutLocationOnScreen = transformState2.getLaidOutLocationOnScreen();
            int[] laidOutLocationOnScreen2 = transformState.getLaidOutLocationOnScreen();
            transformState.setTransformationStartY(((transformState2.getTransformedView().getHeight() + laidOutLocationOnScreen[1]) - laidOutLocationOnScreen2[1]) * 0.33f);
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformFrom(TransformState transformState, TransformableView transformableView, float f) {
            if (!(transformableView instanceof HybridNotificationView)) {
                return false;
            }
            TransformState currentState = ((HybridNotificationView) transformableView).mTransformationHelper.getCurrentState(1);
            CrossFadeHelper.fadeIn(transformState.getTransformedView(), f, true);
            if (currentState != null) {
                transformState.transformViewFrom(currentState, 16, this, f);
                currentState.recycle();
            }
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformTo(TransformState transformState, TransformableView transformableView, float f) {
            if (!(transformableView instanceof HybridNotificationView)) {
                return false;
            }
            TransformState currentState = ((HybridNotificationView) transformableView).mTransformationHelper.getCurrentState(1);
            CrossFadeHelper.fadeOut(transformState.getTransformedView(), f, true);
            if (currentState != null) {
                transformState.transformViewTo(currentState, 16, this, f);
                currentState.recycle();
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    final class ActionPendingIntentCancellationHandler implements View.OnAttachStateChangeListener {
        public static UiOffloadThread sUiOffloadThread;
        public AnonymousClass1 mCancelListener;
        public NotificationTemplateViewWrapper$$ExternalSyntheticLambda0 mOnCancelledCallback;
        public PendingIntent mPendingIntent;
        public View mView;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1, reason: invalid class name */
        /* loaded from: classes7.dex */
        public final class AnonymousClass1 implements PendingIntent.CancelListener {
            public /* synthetic */ ActionPendingIntentCancellationHandler this$0;

            public final void onCanceled(PendingIntent pendingIntent) {
                View view = this.this$0.mView;
                NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0();
                notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0.f$0 = this;
                notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0.f$1 = pendingIntent;
                VarHandle.storeStoreFence();
                view.post(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0);
            }
        }

        @NonNull
        private static UiOffloadThread getUiOffloadThread() {
            if (sUiOffloadThread == null) {
                sUiOffloadThread = (UiOffloadThread) Dependency.sDependency.getDependencyInner(UiOffloadThread.class);
            }
            return sUiOffloadThread;
        }

        public static void resetUiOffloadThread() {
            sUiOffloadThread = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            UiOffloadThread uiOffloadThread = getUiOffloadThread();
            NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0(0);
            notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            uiOffloadThread.mExecutorService.submit(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            UiOffloadThread uiOffloadThread = getUiOffloadThread();
            NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0(1);
            notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            uiOffloadThread.mExecutorService.submit(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0);
        }

        public final void remove() {
            this.mView.removeOnAttachStateChangeListener(this);
            if (this.mView.getTag(R.id.pending_intent_listener_tag) == this) {
                this.mView.setTag(R.id.pending_intent_listener_tag, null);
            }
            UiOffloadThread uiOffloadThread = getUiOffloadThread();
            NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0(2);
            notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            uiOffloadThread.mExecutorService.submit(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0);
        }
    }

    public NotificationTemplateViewWrapper(Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        super(context, view, expandableNotificationRow);
        this.mCancelledPendingIntents = new ArraySet<>();
        this.mTemplateViewWrapperEx = (OplusNotificationTemplateViewWrapperEx) makeEx();
        this.mAllowHideHeader = context.getResources().getBoolean(R.bool.heads_up_notification_hides_header);
        this.mTransformationHelper.setCustomTransformation(new AnonymousClass1(), 2);
        this.mFullHeaderTranslation = context.getResources().getDimensionPixelSize(android.R.dimen.preference_screen_header_padding_side_material) - Notification.Builder.getContentMarginTop(context, android.R.dimen.picker_top_margin);
    }

    public final void disableActionView(Button button) {
        if (button.isEnabled()) {
            button.setEnabled(false);
            ColorStateList textColors = button.getTextColors();
            int[] colors = textColors.getColors();
            int[] iArr = new int[colors.length];
            float f = this.mView.getResources().getFloat(android.R.dimen.primary_content_alpha_material_light);
            for (int i = 0; i < colors.length; i++) {
                int i2 = colors[i];
                iArr[i] = ContrastColorUtil.compositeColors(Color.argb((int) (255.0f * f), Color.red(i2), Color.green(i2), Color.blue(i2)), resolveBackgroundColor());
            }
            button.setTextColor(new ColorStateList(textColors.getStates(), iArr));
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomCornerRadius() {
        return super.getBottomCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getBottomRoundness() {
        return super.getBottomRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getBottomRoundnessSources() {
        return super.getBottomRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public int getExtraMeasureHeight() {
        View view = this.mRemoteInputHistory;
        return ((view == null || view.getVisibility() == 8) ? 0 : this.mRow.getContext().getResources().getDimensionPixelSize(R.dimen.remote_input_history_extra_height)) + super.getExtraMeasureHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final int getHeaderTranslation(boolean z) {
        return (z && this.mCanHideHeader) ? this.mFullHeaderTranslation : (int) this.mHeaderTranslation;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getMaxRadius() {
        return super.getMaxRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopCornerRadius() {
        return super.getTopCornerRadius();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float getTopRoundness() {
        return super.getTopRoundness();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ Set getTopRoundnessSources() {
        return super.getTopRoundnessSources();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ float[] getUpdatedRadii() {
        return super.getUpdatedRadii();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public BaseBinder makeEx() {
        if (this.mTemplateViewWrapperEx == null) {
            OplusNotificationTemplateViewWrapperEx oplusNotificationTemplateViewWrapperEx = (OplusNotificationTemplateViewWrapperEx) DependencyEx.sDependency.createNewInstance(OplusNotificationTemplateViewWrapperEx.class);
            this.mTemplateViewWrapperEx = oplusNotificationTemplateViewWrapperEx;
            oplusNotificationTemplateViewWrapperEx.setBase(this);
        }
        return this.mTemplateViewWrapperEx;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void onContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        ImageView imageView;
        ActionPendingIntentCancellationHandler actionPendingIntentCancellationHandler;
        Bitmap bitmap;
        Icon largeIcon;
        Bitmap bitmap2;
        StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter().getSbn();
        ImageView imageView2 = (ImageView) this.mView.findViewById(android.R.id.stateHidden);
        this.mRightIcon = imageView2;
        if (imageView2 != null) {
            Pools.SimplePool simplePool = ImageTransformState.sInstancePool;
            Notification notification = sbn.getNotification();
            if ((!notification.extras.getBoolean("android.showBigPictureWhenCollapsed") || !notification.isStyle(Notification.BigPictureStyle.class) || (largeIcon = Notification.BigPictureStyle.getPictureIcon(notification.extras)) == null) && (largeIcon = notification.getLargeIcon()) == null && (bitmap2 = notification.largeIcon) != null) {
                largeIcon = Icon.createWithBitmap(bitmap2);
            }
            imageView2.setTag(R.id.image_icon_tag, largeIcon);
            ImageView imageView3 = this.mRightIcon;
            Pools.SimplePool simplePool2 = TransformState.sInstancePool;
            imageView3.setTag(R.id.align_transform_end_tag, Boolean.TRUE);
        }
        ImageView imageView4 = (ImageView) this.mView.findViewById(android.R.id.new_app_description);
        this.mLeftIcon = imageView4;
        if (imageView4 != null) {
            Pools.SimplePool simplePool3 = ImageTransformState.sInstancePool;
            Notification notification2 = sbn.getNotification();
            Icon largeIcon2 = notification2.getLargeIcon();
            if (largeIcon2 == null && (bitmap = notification2.largeIcon) != null) {
                largeIcon2 = Icon.createWithBitmap(bitmap);
            }
            imageView4.setTag(R.id.image_icon_tag, largeIcon2);
        }
        this.mTitle = (TextView) this.mView.findViewById(android.R.id.title);
        this.mAltTitle = (TextView) this.mView.findViewById(android.R.id.behind);
        this.mText = (TextView) this.mView.findViewById(android.R.id.vertical_double_arrow);
        View viewFindViewById = this.mView.findViewById(android.R.id.progress);
        if (viewFindViewById instanceof ProgressBar) {
            this.mProgressBar = (ProgressBar) viewFindViewById;
        } else {
            this.mProgressBar = null;
        }
        this.mSmartReplyContainer = this.mView.findViewById(android.R.id.to_org_unit_header);
        this.mActionsContainer = this.mView.findViewById(android.R.id.autofill_button_bar_spacer);
        this.mActions = this.mView.findViewById(android.R.id.auto_fit);
        this.mRemoteInputHistory = this.mView.findViewById(android.R.id.radial);
        NotificationActionListLayout notificationActionListLayout = this.mActions;
        boolean z = false;
        if (notificationActionListLayout != null) {
            int childCount = notificationActionListLayout.getChildCount();
            ArraySet arraySet = new ArraySet(childCount);
            for (int i = 0; i < childCount; i++) {
                Button button = (Button) this.mActions.getChildAt(i);
                PendingIntent pendingIntent = (PendingIntent) button.getTag(android.R.id.rotate);
                if (pendingIntent != null) {
                    int iIdentityHashCode = System.identityHashCode(pendingIntent.getTarget().asBinder());
                    arraySet.add(Integer.valueOf(iIdentityHashCode));
                    if (this.mCancelledPendingIntents.contains(Integer.valueOf(iIdentityHashCode))) {
                        disableActionView(button);
                    }
                }
                if (pendingIntent != null) {
                    NotificationTemplateViewWrapper$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$$ExternalSyntheticLambda0();
                    notificationTemplateViewWrapper$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    ActionPendingIntentCancellationHandler actionPendingIntentCancellationHandler2 = new ActionPendingIntentCancellationHandler();
                    ActionPendingIntentCancellationHandler.AnonymousClass1 anonymousClass1 = new ActionPendingIntentCancellationHandler.AnonymousClass1();
                    anonymousClass1.this$0 = actionPendingIntentCancellationHandler2;
                    VarHandle.storeStoreFence();
                    actionPendingIntentCancellationHandler2.mCancelListener = anonymousClass1;
                    actionPendingIntentCancellationHandler2.mPendingIntent = pendingIntent;
                    actionPendingIntentCancellationHandler2.mView = button;
                    actionPendingIntentCancellationHandler2.mOnCancelledCallback = notificationTemplateViewWrapper$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    button.addOnAttachStateChangeListener(actionPendingIntentCancellationHandler2);
                    actionPendingIntentCancellationHandler = actionPendingIntentCancellationHandler2;
                    if (button.isAttachedToWindow()) {
                        actionPendingIntentCancellationHandler2.onViewAttachedToWindow(button);
                        actionPendingIntentCancellationHandler = actionPendingIntentCancellationHandler2;
                    }
                } else {
                    actionPendingIntentCancellationHandler = null;
                }
                ActionPendingIntentCancellationHandler actionPendingIntentCancellationHandler3 = (ActionPendingIntentCancellationHandler) button.getTag(R.id.pending_intent_listener_tag);
                if (actionPendingIntentCancellationHandler3 != null) {
                    actionPendingIntentCancellationHandler3.remove();
                }
                button.setTag(R.id.pending_intent_listener_tag, actionPendingIntentCancellationHandler);
            }
            this.mCancelledPendingIntents.retainAll(arraySet);
        }
        this.mTemplateViewWrapperEx.onFindViews();
        ((OplusNotificationTemplateViewWrapperExImpl) this.mTemplateViewWrapperEx).resolveNotificationMainContainer();
        super.onContentUpdated(expandableNotificationRow);
        if (this.mAllowHideHeader && this.mNotificationHeader != null && ((imageView = this.mRightIcon) == null || imageView.getVisibility() != 0)) {
            z = true;
        }
        this.mCanHideHeader = z;
        if (expandableNotificationRow.getHeaderVisibleAmount() != 1.0f) {
            setHeaderVisibleAmount(expandableNotificationRow.getHeaderVisibleAmount());
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType) {
        return super.requestBottomRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return super.requestRoundness(f, f2, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType) {
        super.requestRoundnessReset(sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType) {
        return super.requestTopRoundness(f, sourceType);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void setContentHeight(int i, int i2) {
        this.mContentHeight = i;
        this.mMinHeightHint = i2;
        updateActionOffset();
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void setHeaderVisibleAmount(float f) {
        float f2;
        NotificationHeaderView notificationHeaderView;
        super.setHeaderVisibleAmount(f);
        if (!this.mCanHideHeader || (notificationHeaderView = this.mNotificationHeader) == null) {
            f2 = 0.0f;
        } else {
            notificationHeaderView.setAlpha(f);
            f2 = (1.0f - f) * this.mFullHeaderTranslation;
        }
        this.mHeaderTranslation = f2;
        this.mView.setTranslationY(f2);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public boolean shouldClipToRounding(boolean z) {
        View view;
        return (!z || (view = this.mActionsContainer) == null || view.getVisibility() == 8) ? false : true;
    }

    public final void updateActionOffset() {
        if (this.mActionsContainer != null) {
            this.mActionsContainer.setTranslationY((Math.max(this.mContentHeight, this.mMinHeightHint) - this.mView.getHeight()) - getHeaderTranslation(false));
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void updateRadii(float f, float f2, float[] fArr) {
        super.updateRadii(f, f2, fArr);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper
    public void updateTransformedTypes() {
        super.updateTransformedTypes();
        FeatureOption.INSTANCE.getClass();
        boolean zIsExpRegion = FeatureOption.isExpRegion();
        TextView textView = this.mTitle;
        NotificationHeaderViewWrapper.AnonymousClass1 anonymousClass1 = this.mTransformationHelper;
        if (!zIsExpRegion) {
            TextView textView2 = (textView == null || textView.getVisibility() == 8) ? this.mAltTitle : this.mTitle;
            if (textView2 != null) {
                anonymousClass1.addTransformedView(1, textView2);
            }
        } else if (textView != null) {
            anonymousClass1.addTransformedView(1, textView);
        } else {
            TextView textView3 = this.mAltTitle;
            if (textView3 != null && textView3.getVisibility() == 0) {
                anonymousClass1.addTransformedView(1, this.mAltTitle);
            }
        }
        TextView textView4 = this.mText;
        if (textView4 != null) {
            anonymousClass1.addTransformedView(2, textView4);
        }
        ImageView imageView = this.mRightIcon;
        if (imageView != null) {
            anonymousClass1.addTransformedView(3, imageView);
        }
        if (this.mProgressBar != null && !NotificationDecoratedCustomViewWrapper.hasCustomView(this.mView)) {
            anonymousClass1.addTransformedView(4, this.mProgressBar);
        }
        addViewsTransformingToSimilar(this.mLeftIcon);
        addTransformedViews(this.mSmartReplyContainer);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ void requestRoundnessReset(SourceType sourceType, boolean z) {
        super.requestRoundnessReset(sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        return super.requestRoundness(f, f2, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.Roundable
    public /* bridge */ /* synthetic */ boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }
}
