package com.oplus.systemui.statusbar.notification.row;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.row.NotificationSnooze;
import com.android.systemui.statusbar.notification.row.NotificationSnoozeExt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationSnoozeExtImp extends NotificationSnoozeExt {
    public NotificationSnoozeExtImp(Context context) {
        super(context);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationSnoozeExt
    public void expandAnimationEnd(ViewGroup viewGroup, boolean z, boolean z2) {
        NotificationSnooze snooze = getSnooze();
        if (z || z2) {
            return;
        }
        snooze.mSnoozeOptionContainer.setVisibility(4);
        snooze.mSnoozeOptionContainer.setAlpha(0.0f);
        snooze.mSnoozeView.setPadding(getSnoozeViewCollapsedPadding(), getSnoozeViewCollapsedPadding(), getSnoozeViewCollapsedPadding(), getSnoozeViewCollapsedPadding());
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationSnoozeExt
    public final boolean initRes() {
        setSnoozeViewCollapsedPadding(getContext().getResources().getDimensionPixelSize(R.dimen.notification_info_content_padding_collapsed));
        setSnoozeViewExpandedPadding(getContext().getResources().getDimensionPixelSize(R.dimen.notification_info_content_padding_expanded));
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationSnoozeExt
    public final void onExpandAnimationStart(boolean z, boolean z2) {
        if (z || z2) {
            return;
        }
        getSnooze().mSnoozeView.setPadding(getSnoozeViewCollapsedPadding(), getSnoozeViewCollapsedPadding(), getSnoozeViewCollapsedPadding(), getSnoozeViewCollapsedPadding());
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationSnoozeExt
    public void playTogether(AnimatorSet animatorSet, ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
        animatorSet.playTogether(objectAnimator2);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationSnoozeExt
    public ObjectAnimator setDividerAnimIfNeed(View view, boolean z) {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationSnoozeExt
    public final boolean showSnoozeOptions(boolean z) {
        NotificationGuts.OnHeightChangedListener onHeightChangedListener;
        NotificationSnooze snooze = getSnooze();
        if (snooze.mExpanded == z) {
            return true;
        }
        snooze.mExpanded = z;
        snooze.animateSnoozeOptions(z);
        NotificationGuts notificationGuts = snooze.mGutsContainer;
        if (notificationGuts == null || (onHeightChangedListener = notificationGuts.mHeightListener) == null) {
            return true;
        }
        NotificationGutsManager$$ExternalSyntheticLambda0 notificationGutsManager$$ExternalSyntheticLambda0 = (NotificationGutsManager$$ExternalSyntheticLambda0) onHeightChangedListener;
        NotificationGutsManager notificationGutsManager = notificationGutsManager$$ExternalSyntheticLambda0.f$0;
        ExpandableNotificationRow expandableNotificationRow = notificationGutsManager$$ExternalSyntheticLambda0.f$1;
        notificationGutsManager.mListContainer.onHeightChanged(expandableNotificationRow, expandableNotificationRow.isShown(), "NGM.initializeSnoozeView");
        return true;
    }
}
