package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRulesParentViewModelImpl extends HydratedActivatable implements NotificationRulesParentViewModel {
    private final ActivityStarter activityStarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends NotificationRulesParentViewModel.Factory {
        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel.Factory
        /* synthetic */ NotificationRulesParentViewModel create();

        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel.Factory
        NotificationRulesParentViewModelImpl create();
    }

    public NotificationRulesParentViewModelImpl(ActivityStarter activityStarter) {
        super(3, null, false);
        this.activityStarter = activityStarter;
    }

    @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesParentViewModel
    public void launchNotificationRulesActivity(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) NotificationRulesActivity.class));
        this.activityStarter.startActivityDismissingKeyguard(new ActivityStartOptions(intent, true, true, null, 0, null, null, false, null, null, Transitions.TRANSIT_PIP_BOUNDS_CHANGE, null));
    }
}
