package com.oplus.systemui.statusbar.notification.row.wrapper;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationCallTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationCallTemplateViewWrapperEx;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusNotificationCallTemplateViewWrapperExImpl extends OplusNotificationTemplateViewWrapperExImpl implements OplusNotificationCallTemplateViewWrapperEx {
    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl, com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx
    public final void onFindViews() throws Resources.NotFoundException {
        View mActionsContainer;
        View view;
        super.onFindViews();
        NotificationCallTemplateViewWrapper notificationCallTemplateViewWrapper = (NotificationCallTemplateViewWrapper) getBase();
        if (!Intrinsics.areEqual((notificationCallTemplateViewWrapper == null || (view = notificationCallTemplateViewWrapper.mView) == null) ? null : view.getTag(), SystemDialogReceiver.REASON_CALL) || (mActionsContainer = getMActionsContainer()) == null || mActionsContainer.getVisibility() == 8) {
            return;
        }
        ViewParent parent = mActionsContainer.getParent();
        if ((parent instanceof LinearLayout ? (LinearLayout) parent : null) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = mActionsContainer.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.gravity = 16;
        layoutParams2.height = -1;
        layoutParams2.topMargin = 0;
        layoutParams2.bottomMargin = 0;
        mActionsContainer.setLayoutParams(layoutParams2);
        View actionsContainerLayout = getActionsContainerLayout();
        if (actionsContainerLayout != null) {
            ViewGroup.LayoutParams layoutParams3 = actionsContainerLayout.getLayoutParams();
            FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.gravity = 16;
                layoutParams4.height = -1;
                actionsContainerLayout.setLayoutParams(layoutParams4);
                if (actionsContainerLayout instanceof LinearLayout) {
                    LinearLayout linearLayout = (LinearLayout) actionsContainerLayout;
                    if (linearLayout.getGravity() != 8388629) {
                        linearLayout.setGravity(8388629);
                    }
                }
            }
        }
    }

    @Override // com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperExImpl
    public final void resolveActions() {
    }
}
