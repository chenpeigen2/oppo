package com.oplus.systemui.statusbar.phone;

import android.app.TaskStackBuilder;
import android.content.Intent;
import android.os.UserHandle;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.statusbar.phone.ActivityStarterUtilsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusStatusBarNotificationActivityStarterExImpl$startLaunchableViewIntent$onDismissAction$1$onDismiss$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OplusStatusBarNotificationActivityStarterExImpl f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusStatusBarNotificationActivityStarterExImpl oplusStatusBarNotificationActivityStarterExImpl = this.f$0;
        Intent intent = this.f$1;
        int i = this.f$2;
        return Integer.valueOf(TaskStackBuilder.create(oplusStatusBarNotificationActivityStarterExImpl.context).addNextIntentWithParentStack(intent).startActivities(ActivityStarterUtilsKt.createActivityOptions(oplusStatusBarNotificationActivityStarterExImpl.displayId, (RemoteAnimationAdapter) obj), new UserHandle(UserHandle.getUserId(i))));
    }
}
