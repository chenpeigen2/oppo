package com.oplus.systemui.statusbar.phone;

import android.content.Intent;
import android.os.AsyncTask;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ boolean $animate;
    public /* synthetic */ int $appUid;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ LaunchableView $view;
    public /* synthetic */ OplusStatusBarNotificationActivityStarterExImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        LaunchableView launchableView = this.$view;
        OplusStatusBarNotificationActivityStarterExImpl oplusStatusBarNotificationActivityStarterExImpl = this.this$0;
        boolean z = this.$animate;
        Intent intent = this.$intent;
        int i = this.$appUid;
        OplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1 oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1 = new OplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1();
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1.$view = launchableView;
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1.this$0 = oplusStatusBarNotificationActivityStarterExImpl;
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1.$animate = z;
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1.$intent = intent;
        oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1.$appUid = i;
        VarHandle.storeStoreFence();
        AsyncTask.execute(oplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1);
        return true;
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return this.$animate;
    }
}
