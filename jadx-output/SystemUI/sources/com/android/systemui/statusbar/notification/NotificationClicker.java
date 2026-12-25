package com.android.systemui.statusbar.notification;

import android.util.Log;
import android.view.View;
import com.android.systemui.DejankUtils;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationClicker implements View.OnClickListener {
    public final NotificationClickerLogger mLogger;
    public final PowerInteractor mPowerInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public class Builder {
        public final NotificationClickerLogger mLogger;
        public final PowerInteractor mPowerInteractor;

        public Builder(NotificationClickerLogger notificationClickerLogger, PowerInteractor powerInteractor) {
            this.mLogger = notificationClickerLogger;
            this.mPowerInteractor = powerInteractor;
        }

        public NotificationClicker build(NotificationActivityStarter notificationActivityStarter) {
            return new NotificationClicker(this.mLogger, this.mPowerInteractor);
        }
    }

    public NotificationClicker(NotificationClickerLogger notificationClickerLogger, PowerInteractor powerInteractor) {
        this.mLogger = notificationClickerLogger;
        this.mPowerInteractor = powerInteractor;
    }

    public static boolean isMenuVisible(ExpandableNotificationRow expandableNotificationRow) {
        return expandableNotificationRow.getProvider() != null && expandableNotificationRow.getProvider().isMenuVisible();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!(view instanceof ExpandableNotificationRow)) {
            Log.e("NotificationClicker", "NotificationClicker called on a view that is not a notification row.");
            return;
        }
        this.mPowerInteractor.wakeUpIfDozing("NOTIFICATION_CLICK", 4);
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
        this.mLogger.logOnClick(expandableNotificationRow.getLoggingKey());
        if (isMenuVisible(expandableNotificationRow)) {
            this.mLogger.logMenuVisible(expandableNotificationRow.getLoggingKey());
            expandableNotificationRow.animateResetTranslation();
            return;
        }
        if (expandableNotificationRow.isChildInGroup() && isMenuVisible(expandableNotificationRow.getNotificationParent())) {
            this.mLogger.logParentMenuVisible(expandableNotificationRow.getLoggingKey());
            expandableNotificationRow.getNotificationParent().animateResetTranslation();
            return;
        }
        if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.mChildrenExpanded) {
            this.mLogger.logChildrenExpanded(expandableNotificationRow.getLoggingKey());
            return;
        }
        if (expandableNotificationRow.areGutsExposed()) {
            this.mLogger.logGutsExposed(expandableNotificationRow.getLoggingKey());
            return;
        }
        expandableNotificationRow.setJustClicked(true);
        NotificationClicker$$ExternalSyntheticLambda0 notificationClicker$$ExternalSyntheticLambda0 = new NotificationClicker$$ExternalSyntheticLambda0();
        notificationClicker$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        DejankUtils.postAfterTraversal(notificationClicker$$ExternalSyntheticLambda0);
        expandableNotificationRow.getEntryAdapter().onEntryClicked(expandableNotificationRow);
    }
}
