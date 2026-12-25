package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.R;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.OplusNotificationDateTimeView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.internal.widget.EmphasizedNotificationButton;
import com.android.internal.widget.MessagingLinearLayout;
import com.android.internal.widget.NotificationActionListLayout;
import com.android.internal.widget.NotificationExpandButton;
import com.android.internal.widget.NotificationProgressBar;
import com.android.systemui.shared.utils.DeviceUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationDecoratedCustomViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationMessagingTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusNotificationTemplateViewWrapperExImpl extends OplusNotificationHeaderViewWrapperExImp implements OplusNotificationTemplateViewWrapperEx {
    public static final String BASE_TAG = "base";
    public static final String BIG_TAG = "big";
    public static final Companion Companion = new Companion();
    public static final String HEADS_UP_TAG = "headsUp";
    public static final String INBOX_TAG = "inbox";
    public static final String MEDIA_TAG = "media";
    private static final String TAG = "OplusNotificationTempla";
    private View actionsContainerLayout;
    public boolean appliedLegacyActionCrush;
    private View conversationText;
    private final Lazy expandButtonMarginTop$delegate;
    private final Lazy iconMargin$delegate;
    private TextView inboxText;
    public boolean isChildInGroup;
    private NotificationActionListLayout mActions;
    private View mActionsContainer;
    private ViewGroup mColumnContainer;
    private ViewGroup mMainContainer;
    private NotificationHeaderView mNotificationHeader;
    private final Lazy notificationActionStandardSize$delegate;
    public int progressBarPaddingEnd;
    public int savedActionListPaddingBottom;
    public int savedActionListPaddingTop;
    private String lastTimeText = "";
    public int savedActionHeight = -2;
    public int savedActionListHeight = -2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusNotificationTemplateViewWrapperExImpl() {
        OplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0 oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0 = new OplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0(0);
        oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationActionStandardSize$delegate = LazyKt__LazyJVMKt.lazy(oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0);
        OplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0 oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda02 = new OplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0(1);
        oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.iconMargin$delegate = LazyKt__LazyJVMKt.lazy(oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda02);
        OplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0 oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda03 = new OplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda0(2);
        oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.expandButtonMarginTop$delegate = LazyKt__LazyJVMKt.lazy(oplusNotificationTemplateViewWrapperExImpl$$ExternalSyntheticLambda03);
    }

    public static void setMarginStart$1(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(i);
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static void setMarginTop(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = i;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public final View getActionsContainerLayout() {
        return this.actionsContainerLayout;
    }

    public final View getConversationText() {
        return this.conversationText;
    }

    public final int getExpandButtonMarginTop() {
        return ((Number) this.expandButtonMarginTop$delegate.getValue()).intValue();
    }

    public final int getIconMargin() {
        return ((Number) this.iconMargin$delegate.getValue()).intValue();
    }

    public final TextView getInboxText() {
        return this.inboxText;
    }

    public final String getLastTimeText() {
        return this.lastTimeText;
    }

    public final NotificationActionListLayout getMActions() {
        return this.mActions;
    }

    public final View getMActionsContainer() {
        return this.mActionsContainer;
    }

    public final ViewGroup getMColumnContainer() {
        return this.mColumnContainer;
    }

    public final ViewGroup getMMainContainer() {
        return this.mMainContainer;
    }

    public final NotificationHeaderView getMNotificationHeader() {
        return this.mNotificationHeader;
    }

    public final float getNotificationActionStandardSize() {
        return ((Number) this.notificationActionStandardSize$delegate.getValue()).floatValue();
    }

    public final int getProgressBarPaddingEnd() {
        return this.progressBarPaddingEnd;
    }

    public void onFindViews() throws Resources.NotFoundException {
        View view;
        View view2;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase();
        if (notificationTemplateViewWrapper != null && (view = notificationTemplateViewWrapper.mView) != null) {
            this.mNotificationHeader = view.findViewById(R.id.progress_percent);
            setMRightIcon((ImageView) view.findViewById(R.id.stateHidden));
            this.mMainContainer = (ViewGroup) view.findViewById(R.id.qwerty);
            this.mColumnContainer = (ViewGroup) view.findViewById(R.id.queryRewriteFromData);
            NotificationTemplateViewWrapper notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) getBase();
            this.conversationText = (notificationTemplateViewWrapper2 == null || (view2 = notificationTemplateViewWrapper2.mView) == null) ? null : view2.findViewById(R.id.title);
            this.mActions = view.findViewById(R.id.auto_fit);
            View viewFindViewById = view.findViewById(R.id.autofill_button_bar_spacer);
            this.mActionsContainer = viewFindViewById;
            this.actionsContainerLayout = viewFindViewById != null ? viewFindViewById.findViewById(R.id.autofill_dataset_footer) : null;
            resolveActionsMargin(this.isChildInGroup);
            this.inboxText = (TextView) view.findViewById(R.id.locale_search_menu);
            View viewFindViewById2 = view.findViewById(R.id.progress);
            if (viewFindViewById2 instanceof ProgressBar) {
                ((ProgressBar) viewFindViewById2).setLayerType(1, null);
            }
        }
        resolveNotificationActionSize();
    }

    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperExImpl, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationViewWrapperEx
    public final void onReinflated() throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        StatusBarNotification sbn;
        Notification notification;
        ExpandableNotificationRow expandableNotificationRow2;
        NotificationEntry entry2;
        ExpandableNotificationRow expandableNotificationRow3;
        NotificationEntry entry3;
        View view;
        ExpandableNotificationRow expandableNotificationRow4;
        NotificationEntry entry4;
        View view2;
        resolveActions();
        resolveTitleAndText();
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase();
        if (notificationTemplateViewWrapper != null && (expandableNotificationRow = notificationTemplateViewWrapper.mRow) != null && (entry = expandableNotificationRow.getEntry()) != null && (sbn = entry.getSbn()) != null && (notification = sbn.getNotification()) != null) {
            NotificationTemplateViewWrapper notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) getBase();
            View viewFindViewById = (notificationTemplateViewWrapper2 == null || (view2 = notificationTemplateViewWrapper2.mView) == null) ? null : view2.findViewById(R.id.progress);
            if (!notification.isColorized()) {
                NotificationTemplateViewWrapper notificationTemplateViewWrapper3 = (NotificationTemplateViewWrapper) getBase();
                if (!Intrinsics.areEqual((notificationTemplateViewWrapper3 == null || (expandableNotificationRow4 = notificationTemplateViewWrapper3.mRow) == null || (entry4 = expandableNotificationRow4.getEntry()) == null) ? null : entry4.getNotificationStyle(), Notification.ProgressStyle.class.getSimpleName())) {
                    NotificationTemplateViewWrapper notificationTemplateViewWrapper4 = (NotificationTemplateViewWrapper) getBase();
                    if (!NotificationDecoratedCustomViewWrapper.hasCustomView(notificationTemplateViewWrapper4 != null ? notificationTemplateViewWrapper4.mView : null) && (viewFindViewById instanceof ProgressBar)) {
                        ProgressBar progressBar = (ProgressBar) viewFindViewById;
                        if (progressBar.getVisibility() == 0) {
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(QSFragmentHelper.getInstance().getActiveColorWithDarkMode(getContext()));
                            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(COUIContextUtil.getAttrColor(getContext(), com.android.systemui.R.attr.couiColorContainer16));
                            progressBar.setProgressBackgroundTintMode(PorterDuff.Mode.SRC);
                            progressBar.setProgressBackgroundTintList(colorStateListValueOf2);
                            progressBar.setProgressTintList(colorStateListValueOf);
                        }
                    }
                }
            }
            NotificationTemplateViewWrapper notificationTemplateViewWrapper5 = (NotificationTemplateViewWrapper) getBase();
            View viewFindViewById2 = (notificationTemplateViewWrapper5 == null || (view = notificationTemplateViewWrapper5.mView) == null) ? null : view.findViewById(R.id.stateHidden);
            if (this.progressBarPaddingEnd == 0) {
                this.progressBarPaddingEnd = getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_progress_bar_padding_end);
            }
            int i = (!(viewFindViewById2 instanceof ImageView) || ((ImageView) viewFindViewById2).getDrawable() == null) ? 0 : this.progressBarPaddingEnd;
            NotificationTemplateViewWrapper notificationTemplateViewWrapper6 = (NotificationTemplateViewWrapper) getBase();
            if (!Intrinsics.areEqual((notificationTemplateViewWrapper6 == null || (expandableNotificationRow3 = notificationTemplateViewWrapper6.mRow) == null || (entry3 = expandableNotificationRow3.getEntry()) == null) ? null : entry3.getNotificationStyle(), Notification.ProgressStyle.class.getSimpleName()) && (viewFindViewById instanceof ProgressBar)) {
                ProgressBar progressBar2 = (ProgressBar) viewFindViewById;
                if (progressBar2.getPaddingEnd() != i) {
                    progressBar2.setPaddingRelative(0, 0, i, 0);
                    updateProgressDrawableBounds(progressBar2);
                }
            }
            NotificationTemplateViewWrapper notificationTemplateViewWrapper7 = (NotificationTemplateViewWrapper) getBase();
            if (Intrinsics.areEqual((notificationTemplateViewWrapper7 == null || (expandableNotificationRow2 = notificationTemplateViewWrapper7.mRow) == null || (entry2 = expandableNotificationRow2.getEntry()) == null) ? null : entry2.getNotificationStyle(), Notification.ProgressStyle.class.getSimpleName()) && (viewFindViewById instanceof NotificationProgressBar)) {
                ViewParent parent = ((NotificationProgressBar) viewFindViewById).getParent();
                LinearLayout linearLayout = parent instanceof LinearLayout ? (LinearLayout) parent : null;
                Object layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.setMarginEnd(i);
                }
                if (linearLayout != null) {
                    linearLayout.setLayoutParams(layoutParams2);
                }
            }
        }
        resolveNotificationActionSize();
    }

    public void resolveActions() throws Resources.NotFoundException {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        StatusBarNotification sbn;
        Notification notification;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper;
        View view;
        ViewGroup viewGroup;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper2;
        ExpandableNotificationRow expandableNotificationRow2;
        NotificationEntry entry2;
        ExpandableNotificationRow row;
        ExpandableNotificationRow expandableNotificationRow3;
        NotificationEntry entry3;
        StatusBarNotification sbn2;
        ExpandableNotificationRow expandableNotificationRow4;
        NotificationEntry entry4;
        StatusBarNotification sbn3;
        ExpandableNotificationRow expandableNotificationRow5;
        NotificationEntry entry5;
        StatusBarNotification sbn4;
        ViewGroup.LayoutParams layoutParams;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper3 = (NotificationTemplateViewWrapper) getBase();
        if (notificationTemplateViewWrapper3 == null || (expandableNotificationRow = notificationTemplateViewWrapper3.mRow) == null || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null || (notification = sbn.getNotification()) == null || (notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase()) == null || (view = notificationTemplateViewWrapper.mView) == null || (viewGroup = (ViewGroup) view.findViewById(R.id.auto_fit)) == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        if (!notification.isColorized() && !(viewGroup.getChildAt(0) instanceof EmphasizedNotificationButton)) {
            if (!this.appliedLegacyActionCrush) {
                View childAt = viewGroup.getChildAt(0);
                this.savedActionHeight = (childAt == null || (layoutParams = childAt.getLayoutParams()) == null) ? -2 : layoutParams.height;
                ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                this.savedActionListHeight = layoutParams2 != null ? layoutParams2.height : -2;
                this.savedActionListPaddingTop = viewGroup.getPaddingTop();
                this.savedActionListPaddingBottom = viewGroup.getPaddingBottom();
            }
            Resources resources = getContext().getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(com.android.systemui.R.dimen.notification_content_action_btn_height);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(com.android.systemui.R.dimen.notification_action_list_height);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(com.android.systemui.R.dimen.action_List_Layout_padding_top);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(com.android.systemui.R.dimen.action_List_Layout_padding_bottom);
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            layoutParams3.height = dimensionPixelSize2;
            viewGroup.setLayoutParams(layoutParams3);
            viewGroup.setPadding(0, dimensionPixelSize3, 0, dimensionPixelSize4);
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = viewGroup.getChildAt(i);
                if (childAt2 instanceof Button) {
                    Drawable drawable = resources.getDrawable(com.android.systemui.R.drawable.notification_action_rounded_bg, getContext().getTheme());
                    if (drawable instanceof GradientDrawable) {
                        ((Button) childAt2).setBackground(drawable);
                    }
                }
                if (childAt2 != null) {
                    childAt2.setPadding(childAt2.getPaddingLeft(), 0, childAt2.getPaddingRight(), 0);
                }
                ViewGroup.LayoutParams layoutParams4 = childAt2 != null ? childAt2.getLayoutParams() : null;
                if (layoutParams4 != null) {
                    layoutParams4.height = dimensionPixelSize;
                }
                if (childAt2 != null) {
                    childAt2.setLayoutParams(layoutParams4);
                }
            }
            this.appliedLegacyActionCrush = true;
            return;
        }
        if (this.appliedLegacyActionCrush) {
            int i2 = this.savedActionHeight;
            int i3 = this.savedActionListHeight;
            int i4 = this.savedActionListPaddingTop;
            int i5 = this.savedActionListPaddingBottom;
            ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.height = i3;
                viewGroup.setLayoutParams(layoutParams5);
            }
            viewGroup.setPadding(0, i4, 0, i5);
            int childCount2 = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt3 = viewGroup.getChildAt(i6);
                if (childAt3 != null) {
                    childAt3.setPadding(childAt3.getPaddingLeft(), 0, childAt3.getPaddingRight(), 0);
                }
                ViewGroup.LayoutParams layoutParams6 = childAt3 != null ? childAt3.getLayoutParams() : null;
                if (layoutParams6 != null) {
                    layoutParams6.height = i2;
                }
                if (childAt3 != null) {
                    childAt3.setLayoutParams(layoutParams6);
                }
            }
            this.appliedLegacyActionCrush = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                StringBuilder sb = new StringBuilder("OplusNotificationTempla-->");
                NotificationTemplateViewWrapper notificationTemplateViewWrapper4 = (NotificationTemplateViewWrapper) getBase();
                sb.append("resolveActions restore actions params, pkg=" + ((notificationTemplateViewWrapper4 == null || (expandableNotificationRow5 = notificationTemplateViewWrapper4.mRow) == null || (entry5 = expandableNotificationRow5.getEntry()) == null || (sbn4 = entry5.getSbn()) == null) ? null : sbn4.getPackageName()));
                Log.d("SystemUi--Notification", sb.toString());
            }
        }
        if ((viewGroup.getChildAt(0) instanceof EmphasizedNotificationButton) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sb2 = new StringBuilder("OplusNotificationTempla-->");
            NotificationTemplateViewWrapper notificationTemplateViewWrapper5 = (NotificationTemplateViewWrapper) getBase();
            sb2.append("resolveActions skip legacy crush for Emphasized buttons, pkg=" + ((notificationTemplateViewWrapper5 == null || (expandableNotificationRow4 = notificationTemplateViewWrapper5.mRow) == null || (entry4 = expandableNotificationRow4.getEntry()) == null || (sbn3 = entry4.getSbn()) == null) ? null : sbn3.getPackageName()));
            Log.d("SystemUi--Notification", sb2.toString());
        }
        if (!notification.isColorized() || notification.color != 0 || (notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) getBase()) == null || (expandableNotificationRow2 = notificationTemplateViewWrapper2.mRow) == null || (entry2 = expandableNotificationRow2.getEntry()) == null || (row = entry2.getRow()) == null || row.getCurrentBackgroundTint() != 0) {
            return;
        }
        NotificationTemplateViewWrapper notificationTemplateViewWrapper6 = (NotificationTemplateViewWrapper) getBase();
        LogUtil.w$default(LogUtil.TAG_COMMON, TAG, FileProvider$$ExternalSyntheticOutline0.m("resolveActions error packageName:", (notificationTemplateViewWrapper6 == null || (expandableNotificationRow3 = notificationTemplateViewWrapper6.mRow) == null || (entry3 = expandableNotificationRow3.getEntry()) == null || (sbn2 = entry3.getSbn()) == null) ? null : sbn2.getPackageName()), null, 8);
    }

    public final void resolveActionsMargin(boolean z) throws Resources.NotFoundException {
        View view;
        View view2;
        View view3;
        View view4;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase();
        View viewFindViewById = null;
        Object tag = (notificationTemplateViewWrapper == null || (view4 = notificationTemplateViewWrapper.mView) == null) ? null : view4.getTag();
        NotificationTemplateViewWrapper notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) getBase();
        if (Intrinsics.areEqual((notificationTemplateViewWrapper2 == null || (view3 = notificationTemplateViewWrapper2.mView) == null) ? null : view3.getTag(), SystemDialogReceiver.REASON_CALL)) {
            View view5 = this.conversationText;
            if (view5 != null) {
                view5.setSelected(true);
                return;
            }
            return;
        }
        int dimensionPixelSize = 0;
        if (!z || (getBase() instanceof NotificationMessagingTemplateViewWrapper)) {
            View view6 = this.actionsContainerLayout;
            if (view6 != null) {
                setMarginStart$1(-getIconMargin(), view6);
            }
            View view7 = this.mActionsContainer;
            if (view7 != null) {
                setMarginStart$1(0, view7);
            }
        } else {
            View view8 = this.actionsContainerLayout;
            if (view8 != null) {
                setMarginStart$1(0, view8);
            }
            View view9 = this.mActionsContainer;
            if (view9 != null) {
                setMarginStart$1(-getIconMargin(), view9);
            }
        }
        if (HEADS_UP_TAG.equals(tag) || GradientCircularProgressIndicator.STATE_PROGRESS.equals(tag)) {
            return;
        }
        NotificationTemplateViewWrapper notificationTemplateViewWrapper3 = (NotificationTemplateViewWrapper) getBase();
        if (notificationTemplateViewWrapper3 != null && (view2 = notificationTemplateViewWrapper3.mView) != null) {
            viewFindViewById = view2.findViewById(R.id.progress);
        }
        NotificationActionListLayout notificationActionListLayout = this.mActions;
        if (notificationActionListLayout != null && notificationActionListLayout.getVisibility() == 0 && (view = this.actionsContainerLayout) != null && view.getVisibility() == 0) {
            int childCount = notificationActionListLayout.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = notificationActionListLayout.getChildAt(i);
                if (childAt == null || childAt.getVisibility() != 0) {
                    i++;
                } else if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                    dimensionPixelSize = getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_actions_container_margin_top);
                }
            }
        }
        View view10 = this.mActionsContainer;
        if (view10 != null) {
            setMarginTop(-dimensionPixelSize, view10);
        }
    }

    public final void resolveNotificationActionSize() {
        NotificationActionListLayout notificationActionListLayout;
        ExpandableNotificationRow expandableNotificationRow;
        DeviceUtils.INSTANCE.getClass();
        if (DeviceUtils.isTablet() || (notificationActionListLayout = this.mActions) == null || notificationActionListLayout.getChildCount() <= 0) {
            return;
        }
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase();
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = (notificationTemplateViewWrapper == null || (expandableNotificationRow = notificationTemplateViewWrapper.mRow) == null) ? null : expandableNotificationRow.mRowEx;
        boolean zIsSplitShadeEnabled = oplusExpandableNotificationRowEx != null ? ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).isSplitShadeEnabled() : false;
        float dimension = getContext().getResources().getDimension(com.android.systemui.R.dimen.notification_action_text_size);
        if (zIsSplitShadeEnabled && dimension > getNotificationActionStandardSize()) {
            dimension = getNotificationActionStandardSize();
        }
        int childCount = notificationActionListLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = notificationActionListLayout.getChildAt(i);
            if (childAt instanceof Button) {
                Button button = (Button) childAt;
                if (button.getTextSize() != dimension) {
                    button.setTextSize(0, dimension);
                }
            }
        }
    }

    public final void resolveNotificationMainContainer() throws Resources.NotFoundException {
        View expandButton;
        View view;
        View view2;
        Resources resources;
        View view3;
        View view4;
        ExpandableNotificationRow expandableNotificationRow;
        ExpandableNotificationRow expandableNotificationRow2;
        MessagingLinearLayout imageMessageContainer;
        ViewGroup viewGroup = this.mMainContainer;
        if (viewGroup != null) {
            MessagingLinearLayout imageMessageContainer2 = getImageMessageContainer();
            boolean z = imageMessageContainer2 != null && imageMessageContainer2.getVisibility() == 0;
            ImageView mRightIcon = getMRightIcon();
            boolean z2 = mRightIcon != null && mRightIcon.getVisibility() == 0;
            if (viewGroup.getVisibility() == 0 && ((z || z2) && (imageMessageContainer = getImageMessageContainer()) != null)) {
                OplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1 oplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1 = new OplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1();
                oplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1.this$0 = this;
                oplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1.$imageMessageContainerVisible = z;
                oplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1.$rightIconVisible = z2;
                oplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1.$it = viewGroup;
                VarHandle.storeStoreFence();
                imageMessageContainer.post(oplusNotificationTemplateViewWrapperExImpl$resolveNotificationMainContainer$1$1);
            }
        }
        if (!this.isChildInGroup) {
            NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase();
            this.isChildInGroup = (notificationTemplateViewWrapper == null || (expandableNotificationRow2 = notificationTemplateViewWrapper.mRow) == null || !expandableNotificationRow2.isChildInGroup()) ? false : true;
        }
        setIsChildInGroup(this.isChildInGroup);
        Resources resources2 = getContext().getResources();
        if (resources2 != null) {
            int dimensionPixelOffset = resources2.getDimensionPixelOffset(com.android.systemui.R.dimen.notification_custom_container_margin_top);
            NotificationTemplateViewWrapper notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) getBase();
            ViewGroup.LayoutParams layoutParams = null;
            NotificationContentView publicLayout = (notificationTemplateViewWrapper2 == null || (expandableNotificationRow = notificationTemplateViewWrapper2.mRow) == null) ? null : expandableNotificationRow.getPublicLayout();
            NotificationTemplateViewWrapper notificationTemplateViewWrapper3 = (NotificationTemplateViewWrapper) getBase();
            boolean zAreEqual = Intrinsics.areEqual(publicLayout, (notificationTemplateViewWrapper3 == null || (view4 = notificationTemplateViewWrapper3.mView) == null) ? null : view4.getParent());
            if (getBase() instanceof NotificationDecoratedCustomViewWrapper) {
                NotificationTemplateViewWrapper notificationTemplateViewWrapper4 = (NotificationTemplateViewWrapper) getBase();
                if (BIG_TAG.equals((notificationTemplateViewWrapper4 == null || (view3 = notificationTemplateViewWrapper4.mView) == null) ? null : view3.getTag()) && !zAreEqual && (resources = getContext().getResources()) != null) {
                    int dimensionPixelOffset2 = resources.getDimensionPixelOffset(com.android.systemui.R.dimen.oplus_notification_headerless_margin_twoline);
                    ViewGroup viewGroup2 = this.mMainContainer;
                    if (viewGroup2 != null) {
                        int i = dimensionPixelOffset2 + dimensionPixelOffset;
                        Resources resources3 = getContext().getResources();
                        setMarginTop(i + (resources3 != null ? resources3.getDimensionPixelOffset(R.dimen.text_edit_floating_toolbar_margin) : 0), viewGroup2);
                    }
                }
            }
            if (getBase() instanceof NotificationDecoratedCustomViewWrapper) {
                NotificationTemplateViewWrapper notificationTemplateViewWrapper5 = (NotificationTemplateViewWrapper) getBase();
                if (!BASE_TAG.equals((notificationTemplateViewWrapper5 == null || (view2 = notificationTemplateViewWrapper5.mView) == null) ? null : view2.getTag())) {
                    NotificationTemplateViewWrapper notificationTemplateViewWrapper6 = (NotificationTemplateViewWrapper) getBase();
                    if (!HEADS_UP_TAG.equals((notificationTemplateViewWrapper6 == null || (view = notificationTemplateViewWrapper6.mView) == null) ? null : view.getTag())) {
                        return;
                    }
                }
                if (zAreEqual) {
                    return;
                }
                ViewGroup viewGroup3 = this.mMainContainer;
                if (viewGroup3 != null) {
                    setMarginTop(dimensionPixelOffset, viewGroup3);
                }
                Resources resources4 = getContext().getResources();
                if (resources4 != null) {
                    int dimensionPixelOffset3 = resources4.getDimensionPixelOffset(com.android.systemui.R.dimen.oplus_notification_headerless_margin_twoline);
                    ImageView mRightIcon2 = getMRightIcon();
                    if (mRightIcon2 == null || mRightIcon2.getVisibility() != 8) {
                        ImageView mRightIcon3 = getMRightIcon();
                        int measuredWidthOrMeasure = dimensionPixelOffset3 + (mRightIcon3 != null ? getMeasuredWidthOrMeasure(mRightIcon3, Boolean.FALSE) : 0);
                        ViewGroup viewGroup4 = this.mMainContainer;
                        if (viewGroup4 != null) {
                            ViewGroup.LayoutParams layoutParams2 = viewGroup4.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.setMarginEnd(measuredWidthOrMeasure);
                            }
                            viewGroup4.setLayoutParams(marginLayoutParams);
                        }
                    }
                }
                NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
                if (notificationHeaderViewWrapper == null || (expandButton = notificationHeaderViewWrapper.getExpandButton()) == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams3 = expandButton.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = -2;
                    layoutParams = layoutParams3;
                }
                expandButton.setLayoutParams(layoutParams);
            }
        }
    }

    public void resolveTitleAndText() {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        StatusBarNotification sbn;
        View view;
        View view2;
        View view3;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase();
        if (notificationTemplateViewWrapper == null || (expandableNotificationRow = notificationTemplateViewWrapper.mRow) == null || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null || sbn.getNotification() == null) {
            return;
        }
        NotificationTemplateViewWrapper notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) getBase();
        TextView textView = null;
        TextView textView2 = (notificationTemplateViewWrapper2 == null || (view3 = notificationTemplateViewWrapper2.mView) == null) ? null : (TextView) view3.findViewById(R.id.title);
        NotificationTemplateViewWrapper notificationTemplateViewWrapper3 = (NotificationTemplateViewWrapper) getBase();
        TextView textView3 = (notificationTemplateViewWrapper3 == null || (view2 = notificationTemplateViewWrapper3.mView) == null) ? null : (TextView) view2.findViewById(R.id.behind);
        NotificationTemplateViewWrapper notificationTemplateViewWrapper4 = (NotificationTemplateViewWrapper) getBase();
        if (notificationTemplateViewWrapper4 != null && (view = notificationTemplateViewWrapper4.mView) != null) {
            textView = (TextView) view.findViewById(R.id.vertical_double_arrow);
        }
        if (textView2 != null) {
            textView2.setElegantTextHeight(false);
        }
        if (textView3 != null) {
            textView3.setElegantTextHeight(false);
        }
        if (textView != null) {
            textView.setElegantTextHeight(false);
        }
    }

    public final void setActionsContainerLayout(View view) {
        this.actionsContainerLayout = view;
    }

    public final void setChildInGroup(boolean z) {
        this.isChildInGroup = z;
    }

    public final void setConversationText(View view) {
        this.conversationText = view;
    }

    public final void setInboxText(TextView textView) {
        this.inboxText = textView;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void setIsChildInGroup(boolean z) {
        super.setIsChildInGroup(z);
        NotificationTemplateViewWrapper notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase();
        NotificationDecoratedCustomViewWrapper.hasCustomView(notificationTemplateViewWrapper != null ? notificationTemplateViewWrapper.mView : null);
    }

    public final void setLastTimeText(String str) {
        this.lastTimeText = str;
    }

    public final void setMActions(NotificationActionListLayout notificationActionListLayout) {
        this.mActions = notificationActionListLayout;
    }

    public final void setMActionsContainer(View view) {
        this.mActionsContainer = view;
    }

    public final void setMColumnContainer(ViewGroup viewGroup) {
        this.mColumnContainer = viewGroup;
    }

    public final void setMMainContainer(ViewGroup viewGroup) {
        this.mMainContainer = viewGroup;
    }

    public final void setMNotificationHeader(NotificationHeaderView notificationHeaderView) {
        this.mNotificationHeader = notificationHeaderView;
    }

    public final void setProgressBarPaddingEnd(int i) {
        this.progressBarPaddingEnd = i;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp
    public final void updateHeaderTopLineMargin() {
        NotificationTemplateViewWrapper notificationTemplateViewWrapper;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper2;
        NotificationExpandButton notificationExpandButton;
        View view;
        super.updateHeaderTopLineMargin();
        NotificationTemplateViewWrapper notificationTemplateViewWrapper3 = (NotificationTemplateViewWrapper) getBase();
        if (Intrinsics.areEqual((notificationTemplateViewWrapper3 == null || (view = notificationTemplateViewWrapper3.mView) == null) ? null : view.getTag(), SystemDialogReceiver.REASON_CALL)) {
            return;
        }
        NotificationTemplateViewWrapper notificationTemplateViewWrapper4 = (NotificationTemplateViewWrapper) getBase();
        if ((notificationTemplateViewWrapper4 != null ? notificationTemplateViewWrapper4.mNotificationHeader : null) != null || (notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) getBase()) == null || notificationTemplateViewWrapper.getExpandButton() == null) {
            return;
        }
        ViewGroup viewGroup = this.mMainContainer;
        TextView textView = viewGroup != null ? (TextView) viewGroup.findViewById(R.id.title) : null;
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || (notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) getBase()) == null || (notificationExpandButton = notificationTemplateViewWrapper2.mExpandButton) == null) {
            return;
        }
        OplusNotificationDateTimeView dateView = getDateView();
        int expandButtonMarginLeft = getExpandButtonMarginLeft() + (getMeasuredWidthOrMeasure(notificationExpandButton, dateView != null ? Boolean.valueOf(dateView.isLayoutRequested()) : null) - marginLayoutParams.getMarginEnd());
        if (textView.getPaddingEnd() != expandButtonMarginLeft) {
            textView.setPaddingRelative(textView.getPaddingStart(), textView.getPaddingTop(), expandButtonMarginLeft, textView.getPaddingBottom());
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public void updateProgressDrawableBounds(ProgressBar progressBar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = ProgressBar.class.getDeclaredMethod("onSizeChanged", cls, cls, cls, cls);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(progressBar, Integer.valueOf(progressBar.getWidth()), Integer.valueOf(progressBar.getHeight()), Integer.valueOf(progressBar.getWidth()), Integer.valueOf(progressBar.getHeight()));
        } catch (Exception e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusNotificationTempla-->".concat("updateProgressDrawableBounds error Exception:" + e));
            }
        }
    }
}
