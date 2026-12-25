package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.collection.provider.DebugModeFilterProvider;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DebugModeFilterProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DebugModeFilterProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DebugModeFilterProvider debugModeFilterProvider = this.f$0;
        DebugModeFilterProvider.NotifFilterCommand notifFilterCommand = new DebugModeFilterProvider.NotifFilterCommand();
        notifFilterCommand.this$0 = debugModeFilterProvider;
        VarHandle.storeStoreFence();
        return notifFilterCommand;
    }
}
