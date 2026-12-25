package com.android.systemui.statusbar.notification.row.wrapper;

import android.annotation.Nullable;
import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.util.ContrastColorUtil;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.MessagingLayout;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplusos.systemui.common.BaseBinder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotificationViewWrapper implements TransformableView {
    public int mBackgroundColor;
    public final ExpandableNotificationRow mRow;
    public final View mView;
    public OplusNotificationViewWrapperEx mViewWrapperEx;

    public NotificationViewWrapper(Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        new Rect();
        this.mBackgroundColor = 0;
        this.mView = view;
        this.mRow = expandableNotificationRow;
        OplusNotificationViewWrapperEx oplusNotificationViewWrapperEx = (OplusNotificationViewWrapperEx) makeEx();
        this.mViewWrapperEx = oplusNotificationViewWrapperEx;
        oplusNotificationViewWrapperEx.bindContext(context);
        onReinflated();
    }

    public static int getBackgroundColor(View view) {
        if (view == null) {
            return 0;
        }
        Drawable background = view.getBackground();
        if (background instanceof ColorDrawable) {
            return ((ColorDrawable) background).getColor();
        }
        return 0;
    }

    public static void invertViewLuminosity(View view) {
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix.setRGB2YUV();
        colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        colorMatrix.postConcat(colorMatrix2);
        colorMatrix2.setYUV2RGB();
        colorMatrix.postConcat(colorMatrix2);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        view.setLayerType(2, paint);
    }

    public static NotificationViewWrapper wrap(Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        if (view.getId() != 16909714) {
            if (view instanceof NotificationHeaderView) {
                return new NotificationHeaderViewWrapper(context, view, expandableNotificationRow);
            }
            if ((view instanceof ComposeView) && expandableNotificationRow.mIsBundle) {
                return new BundleHeaderViewWrapper(context, view, expandableNotificationRow);
            }
            NotificationCustomViewWrapper notificationCustomViewWrapper = new NotificationCustomViewWrapper(context, view, expandableNotificationRow);
            notificationCustomViewWrapper.mLegacyColor = expandableNotificationRow.getContext().getColor(R.color.notification_legacy_background_color);
            return notificationCustomViewWrapper;
        }
        if ("bigPicture".equals(view.getTag())) {
            return new NotificationBigPictureTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if ("bigText".equals(view.getTag())) {
            return new NotificationBigTextTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if ("media".equals(view.getTag()) || "bigMediaNarrow".equals(view.getTag())) {
            return new NotificationMediaTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if ("messaging".equals(view.getTag())) {
            NotificationMessagingTemplateViewWrapper notificationMessagingTemplateViewWrapper = new NotificationMessagingTemplateViewWrapper(context, view, expandableNotificationRow);
            notificationMessagingTemplateViewWrapper.mTitle = notificationMessagingTemplateViewWrapper.mView.findViewById(android.R.id.title);
            notificationMessagingTemplateViewWrapper.mTitleInHeader = notificationMessagingTemplateViewWrapper.mView.findViewById(android.R.id.keyguard_message_area);
            notificationMessagingTemplateViewWrapper.mMessagingLayout = (MessagingLayout) view;
            notificationMessagingTemplateViewWrapper.mMinHeightWithActions = NotificationUtils.getFontScaledHeight(R.dimen.notification_messaging_actions_min_height, context);
            VarHandle.storeStoreFence();
            return notificationMessagingTemplateViewWrapper;
        }
        if ("conversation".equals(view.getTag())) {
            return new NotificationConversationTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if (SystemDialogReceiver.REASON_CALL.equals(view.getTag())) {
            return new NotificationCallTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if ("compactHUN".equals(view.getTag())) {
            return new NotificationCompactHeadsUpTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if ("compactMessagingHUN".equals(view.getTag())) {
            return new NotificationCompactMessagingTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if (GradientCircularProgressIndicator.STATE_PROGRESS.equals(view.getTag())) {
            return new NotificationProgressTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if ("metric".equals(view.getTag())) {
            return new NotificationMetricTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        if (!expandableNotificationRow.getEntryAdapter().getSbn().getNotification().isStyle(Notification.DecoratedCustomViewStyle.class) && !NotificationDecoratedCustomViewWrapper.hasCustomView(view)) {
            return new NotificationTemplateViewWrapper(context, view, expandableNotificationRow);
        }
        return new NotificationDecoratedCustomViewWrapper(context, view, expandableNotificationRow);
    }

    @VisibleForTesting
    public boolean childrenNeedInversion(int i, ViewGroup viewGroup) {
        if (viewGroup != null) {
            int backgroundColor = getBackgroundColor(viewGroup);
            if (Color.alpha(backgroundColor) != 255) {
                backgroundColor = ColorUtils.setAlphaComponent(ContrastColorUtil.compositeColors(backgroundColor, i), 255);
            }
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof TextView) {
                    if (ColorUtils.calculateContrast(((TextView) childAt).getCurrentTextColor(), backgroundColor) < 3.0d) {
                        return true;
                    }
                } else if ((childAt instanceof ViewGroup) && childrenNeedInversion(backgroundColor, (ViewGroup) childAt)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public TransformState getCurrentState(int i) {
        return null;
    }

    public int getCustomBackgroundColor() {
        if (this.mRow.mIsSummaryWithChildren) {
            return 0;
        }
        return this.mBackgroundColor;
    }

    @Nullable
    public View getExpandButton() {
        return null;
    }

    public int getExtraMeasureHeight() {
        return 0;
    }

    public int getHeaderTranslation(boolean z) {
        return 0;
    }

    @Nullable
    public CachingIconView getIcon() {
        return null;
    }

    public int getMinLayoutHeight() {
        return 0;
    }

    public NotificationHeaderView getNotificationHeader() {
        return null;
    }

    public int getOriginalIconColor() {
        return 1;
    }

    @Nullable
    public View getShelfTransformationTarget() {
        return null;
    }

    public BaseBinder makeEx() {
        if (this.mViewWrapperEx == null) {
            OplusNotificationViewWrapperEx oplusNotificationViewWrapperEx = (OplusNotificationViewWrapperEx) DependencyEx.sDependency.createNewInstance(OplusNotificationViewWrapperEx.class);
            this.mViewWrapperEx = oplusNotificationViewWrapperEx;
            oplusNotificationViewWrapperEx.setBase(this);
        }
        return this.mViewWrapperEx;
    }

    public final boolean needsInversion(int i, View view) {
        if (view == null || (this.mView.getResources().getConfiguration().uiMode & 48) != 32 || this.mRow.getEntryAdapter().getTargetSdk() >= 29) {
            return false;
        }
        int backgroundColor = getBackgroundColor(view);
        if (backgroundColor != 0) {
            i = backgroundColor;
        }
        if (i == 0) {
            i = resolveBackgroundColor();
        }
        float[] fArr = {0.0f, 0.0f, 0.0f};
        ColorUtils.colorToHSL(i, fArr);
        float f = fArr[1];
        if (f != 0.0f) {
            return false;
        }
        if (f == 0.0f && fArr[2] > 0.5d) {
            return true;
        }
        if (view instanceof ViewGroup) {
            return childrenNeedInversion(i, (ViewGroup) view);
        }
        return false;
    }

    public void onContentShown(boolean z) {
    }

    public void onContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
    }

    public void onReinflated() {
        if (!(this instanceof NotificationCustomViewWrapper)) {
            this.mBackgroundColor = 0;
        }
        int backgroundColor = getBackgroundColor(this.mView);
        if (backgroundColor != 0) {
            this.mBackgroundColor = backgroundColor;
            this.mView.setBackground(new ColorDrawable(0));
        }
        this.mViewWrapperEx.onReinflated();
    }

    public final int resolveBackgroundColor() {
        int customBackgroundColor = getCustomBackgroundColor();
        return customBackgroundColor != 0 ? customBackgroundColor : this.mView.getContext().getColor(android.R.color.safe_mode_text);
    }

    public void setAnimationsRunning(boolean z) {
    }

    public void setContentHeight(int i, int i2) {
    }

    public void setExpanded(boolean z) {
    }

    public void setHeaderVisibleAmount(float f) {
    }

    public void setIsChildInGroup(boolean z) {
    }

    public void setLegacy(boolean z) {
    }

    public void setNotificationFaded(boolean z) {
        NotificationFadeAware.setLayerTypeForFaded(getIcon(), z);
        NotificationFadeAware.setLayerTypeForFaded(getExpandButton(), z);
    }

    public void setRecentlyAudiblyAlerted(boolean z) {
    }

    public void setRemoteInputVisible(boolean z) {
    }

    public void setRemoved() {
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void setVisible(boolean z) {
        this.mView.animate().cancel();
        this.mView.setVisibility(z ? 0 : 4);
    }

    public boolean shouldClipToRounding(boolean z) {
        return this instanceof NotificationCustomViewWrapper;
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformFrom(TransformableView transformableView) {
        CrossFadeHelper.fadeIn(210L, this.mView);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformTo(TransformableView transformableView, Runnable runnable) {
        CrossFadeHelper.fadeOut(this.mView, 210L, runnable);
    }

    public void updateExpandability(boolean z, View.OnClickListener onClickListener, boolean z2) {
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformFrom(TransformableView transformableView, float f) {
        CrossFadeHelper.fadeIn(this.mView, f, true);
    }

    @Override // com.android.systemui.statusbar.TransformableView
    public void transformTo(TransformableView transformableView, float f) {
        CrossFadeHelper.fadeOut(this.mView, f, true);
    }
}
