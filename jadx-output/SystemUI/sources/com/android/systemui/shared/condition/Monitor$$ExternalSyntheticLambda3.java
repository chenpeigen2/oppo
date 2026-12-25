package com.android.systemui.shared.condition;

import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ Monitor$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Monitor monitor = (Monitor) this.f$0;
                Monitor.Subscription.Token token = (Monitor.Subscription.Token) this.f$1;
                String str = monitor.mTag;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "removing subscription");
                }
                if (!monitor.mSubscriptions.containsKey(token)) {
                    Log.e(str, "subscription not present:" + token);
                    break;
                } else {
                    Monitor.SubscriptionState subscriptionState = (Monitor.SubscriptionState) monitor.mSubscriptions.remove(token);
                    Set<Condition> conditions = subscriptionState.getConditions();
                    Monitor$$ExternalSyntheticLambda2 monitor$$ExternalSyntheticLambda2 = new Monitor$$ExternalSyntheticLambda2(1);
                    monitor$$ExternalSyntheticLambda2.f$0 = monitor;
                    monitor$$ExternalSyntheticLambda2.f$1 = token;
                    VarHandle.storeStoreFence();
                    conditions.forEach(monitor$$ExternalSyntheticLambda2);
                    subscriptionState.onRemoved(monitor);
                    break;
                }
            default:
                Monitor.AnonymousClass1 anonymousClass1 = (Monitor.AnonymousClass1) this.f$0;
                Condition condition = (Condition) this.f$1;
                Monitor monitor2 = anonymousClass1.this$0;
                TableLogBuffer tableLogBuffer = monitor2.mLogBuffer;
                if (tableLogBuffer != null) {
                    tableLogBuffer.logChange("", condition.getTag(), condition.getState());
                }
                ArraySet arraySet = (ArraySet) monitor2.mConditions.get(condition);
                if (arraySet != null) {
                    Stream stream = arraySet.stream();
                    Monitor$$ExternalSyntheticLambda1 monitor$$ExternalSyntheticLambda1 = new Monitor$$ExternalSyntheticLambda1();
                    monitor$$ExternalSyntheticLambda1.f$0 = monitor2;
                    VarHandle.storeStoreFence();
                    stream.forEach(monitor$$ExternalSyntheticLambda1);
                    break;
                }
                break;
        }
    }
}
