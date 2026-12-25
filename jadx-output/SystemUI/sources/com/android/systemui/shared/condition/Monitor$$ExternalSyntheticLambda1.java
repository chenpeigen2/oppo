package com.android.systemui.shared.condition;

import com.android.systemui.shared.condition.Monitor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ Monitor f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Monitor monitor = this.f$0;
        ((Monitor.SubscriptionState) monitor.mSubscriptions.get((Monitor.Subscription.Token) obj)).update(monitor);
    }
}
