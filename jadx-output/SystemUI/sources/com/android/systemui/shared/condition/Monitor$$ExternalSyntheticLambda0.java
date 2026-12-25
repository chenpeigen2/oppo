package com.android.systemui.shared.condition;

import android.util.Log;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Monitor f$0;
    public /* synthetic */ Monitor.Subscription.Token f$1;
    public /* synthetic */ Monitor.SubscriptionState f$2;
    public /* synthetic */ Monitor.Subscription f$3;

    @Override // java.lang.Runnable
    public final void run() {
        Monitor monitor = this.f$0;
        Monitor.Subscription.Token token = this.f$1;
        Monitor.SubscriptionState subscriptionState = this.f$2;
        Monitor.Subscription subscription = this.f$3;
        String str = monitor.mTag;
        if (Log.isLoggable(str, 3)) {
            Log.d(str, "adding subscription");
        }
        monitor.mSubscriptions.put(token, subscriptionState);
        Set<Condition> conditions = subscription.getConditions();
        Monitor$$ExternalSyntheticLambda2 monitor$$ExternalSyntheticLambda2 = new Monitor$$ExternalSyntheticLambda2(0);
        monitor$$ExternalSyntheticLambda2.f$0 = monitor;
        monitor$$ExternalSyntheticLambda2.f$1 = token;
        VarHandle.storeStoreFence();
        conditions.forEach(monitor$$ExternalSyntheticLambda2);
        subscriptionState.onAdded();
        subscriptionState.update(monitor);
    }
}
