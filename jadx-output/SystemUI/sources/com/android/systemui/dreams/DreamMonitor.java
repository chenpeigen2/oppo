package com.android.systemui.dreams;

import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.dreams.callbacks.DreamStatusBarStateCallback;
import com.android.systemui.dreams.conditions.DreamCondition;
import com.android.systemui.flags.RestartDozeListener;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.util.condition.ConditionalCoreStartable;
import java.lang.invoke.VarHandle;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DreamMonitor extends ConditionalCoreStartable {
    public final DreamStatusBarStateCallback mCallback;
    public final Monitor mConditionMonitor;
    public final DreamCondition mDreamCondition;
    public final RestartDozeListener mRestartDozeListener;

    public DreamMonitor(Monitor monitor, DreamCondition dreamCondition, DreamStatusBarStateCallback dreamStatusBarStateCallback, RestartDozeListener restartDozeListener) {
        super(monitor);
        this.mConditionMonitor = monitor;
        this.mDreamCondition = dreamCondition;
        this.mCallback = dreamStatusBarStateCallback;
        this.mRestartDozeListener = restartDozeListener;
    }

    @Override // com.android.systemui.util.condition.ConditionalCoreStartable
    public final void onStart() {
        if (Log.isLoggable("DreamMonitor", 3)) {
            Log.d("DreamMonitor", "started");
        }
        ArraySet arraySet = new ArraySet();
        arraySet.add(this.mDreamCondition);
        Monitor.Subscription subscription = new Monitor.Subscription();
        subscription.mConditions = Collections.unmodifiableSet(arraySet);
        subscription.mCallback = this.mCallback;
        subscription.mNestedSubscription = null;
        VarHandle.storeStoreFence();
        Monitor monitor = this.mConditionMonitor;
        monitor.addSubscription(subscription, monitor.mPreconditions);
        RestartDozeListener restartDozeListener = this.mRestartDozeListener;
        restartDozeListener.init();
        restartDozeListener.maybeRestartSleep();
    }
}
