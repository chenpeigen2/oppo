package com.android.systemui.shared.condition;

import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.shared.condition.Monitor;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Monitor f$0;
    public /* synthetic */ Monitor.Subscription.Token f$1;

    public /* synthetic */ Monitor$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Monitor monitor = this.f$0;
                Monitor.Subscription.Token token = this.f$1;
                Condition condition = (Condition) obj;
                if (!monitor.mConditions.containsKey(condition)) {
                    monitor.mConditions.put(condition, new ArraySet());
                    condition.addCallback(monitor.mConditionCallback);
                }
                ((ArraySet) monitor.mConditions.get(condition)).add(token);
                break;
            default:
                Monitor monitor2 = this.f$0;
                Monitor.Subscription.Token token2 = this.f$1;
                Condition condition2 = (Condition) obj;
                if (!monitor2.mConditions.containsKey(condition2)) {
                    Log.e(monitor2.mTag, "condition not present:" + condition2);
                    break;
                } else {
                    Set set = (Set) monitor2.mConditions.get(condition2);
                    set.remove(token2);
                    if (set.isEmpty()) {
                        condition2.removeCallback(monitor2.mConditionCallback);
                        monitor2.mConditions.remove(condition2);
                        break;
                    }
                }
                break;
        }
    }
}
