package com.android.systemui.statusbar.phone;

import android.app.TaskStackBuilder;
import android.view.RemoteAnimationAdapter;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ StatusBarNotificationActivityStarter.AnonymousClass3 f$0;
    public /* synthetic */ TaskStackBuilder f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Integer.valueOf(this.f$1.startActivities(ActivityStarterUtilsKt.createActivityOptions(this.f$2, (RemoteAnimationAdapter) obj), this.f$0.this$0.mUserTracker.getUserHandle()));
    }
}
