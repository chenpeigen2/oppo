package com.android.systemui.qs;

import android.provider.DeviceConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FgsManagerControllerImpl$init$1$2 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ FgsManagerControllerImpl this$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        this.this$0.get_showFooterDot().setValue(Boolean.valueOf(properties.getBoolean("task_manager_show_footer_dot", ((Boolean) this.this$0.get_showFooterDot().getValue()).booleanValue())));
        FgsManagerControllerImpl fgsManagerControllerImpl = this.this$0;
        fgsManagerControllerImpl.showStopBtnForUserAllowlistedApps = properties.getBoolean("show_stop_button_for_user_allowlisted_apps", fgsManagerControllerImpl.showStopBtnForUserAllowlistedApps);
        FgsManagerControllerImpl fgsManagerControllerImpl2 = this.this$0;
        boolean z = fgsManagerControllerImpl2.showUserVisibleJobs;
        fgsManagerControllerImpl2.showUserVisibleJobs = properties.getBoolean("task_manager_show_user_visible_jobs", z);
        FgsManagerControllerImpl fgsManagerControllerImpl3 = this.this$0;
        if (fgsManagerControllerImpl3.showUserVisibleJobs != z) {
            FgsManagerControllerImpl.access$onShowUserVisibleJobsFlagChanged(fgsManagerControllerImpl3);
        }
        FgsManagerControllerImpl fgsManagerControllerImpl4 = this.this$0;
        fgsManagerControllerImpl4.informJobSchedulerOfPendingAppStop = properties.getBoolean("show_stop_button_for_user_allowlisted_apps", fgsManagerControllerImpl4.informJobSchedulerOfPendingAppStop);
    }
}
