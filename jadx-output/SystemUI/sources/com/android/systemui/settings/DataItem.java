package com.android.systemui.settings;

import com.android.systemui.settings.UserTracker;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DataItem {
    private final WeakReference<UserTracker.Callback> callback;
    private final Executor executor;

    public DataItem(WeakReference<UserTracker.Callback> weakReference, Executor executor) {
        this.callback = weakReference;
        this.executor = executor;
    }

    public final WeakReference<UserTracker.Callback> component1() {
        return this.callback;
    }

    public final Executor component2() {
        return this.executor;
    }

    public final DataItem copy(WeakReference<UserTracker.Callback> weakReference, Executor executor) {
        return new DataItem(weakReference, executor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataItem)) {
            return false;
        }
        DataItem dataItem = (DataItem) obj;
        return Intrinsics.areEqual(this.callback, dataItem.callback) && Intrinsics.areEqual(this.executor, dataItem.executor);
    }

    public final WeakReference<UserTracker.Callback> getCallback() {
        return this.callback;
    }

    public final Executor getExecutor() {
        return this.executor;
    }

    public final int hashCode() {
        return this.executor.hashCode() + (this.callback.hashCode() * 31);
    }

    public final boolean sameOrEmpty(UserTracker.Callback callback) {
        UserTracker.Callback callback2 = this.callback.get();
        if (callback2 != null) {
            return callback2.equals(callback);
        }
        return true;
    }

    public String toString() {
        return "DataItem(callback=" + this.callback + ", executor=" + this.executor + ")";
    }
}
