package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.PluginLifecycleManager;
import com.android.systemui.shared.clocks.ClockRegistry;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ClockRegistry$pluginListener$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PluginLifecycleManager f$0;
    public /* synthetic */ List f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        PluginLifecycleManager pluginLifecycleManager = this.f$0;
        List list = this.f$1;
        Map.Entry entry = (Map.Entry) obj;
        if (Intrinsics.areEqual(((ClockRegistry.ClockInfo) entry.getValue()).getManager(), pluginLifecycleManager)) {
            list.add(entry.getValue());
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
