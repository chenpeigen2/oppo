package com.android.systemui.broadcast;

import android.content.BroadcastReceiver;
import com.android.systemui.broadcast.ActionReceiver;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ActionReceiver$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ BroadcastReceiver f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BroadcastReceiver broadcastReceiver = this.f$0;
        ActionReceiver.Companion companion = ActionReceiver.Companion;
        return Boolean.valueOf(Intrinsics.areEqual(((ReceiverData) obj).getReceiver(), broadcastReceiver));
    }
}
