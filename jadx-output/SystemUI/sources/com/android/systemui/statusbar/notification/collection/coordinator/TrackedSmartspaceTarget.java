package com.android.systemui.statusbar.notification.collection.coordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TrackedSmartspaceTarget {
    public long alertExceptionExpires;
    private Runnable cancelTimeoutRunnable;
    private final String key;
    public boolean shouldFilter;

    public TrackedSmartspaceTarget(String str) {
        this.key = str;
    }

    public final long getAlertExceptionExpires() {
        return this.alertExceptionExpires;
    }

    public final Runnable getCancelTimeoutRunnable() {
        return this.cancelTimeoutRunnable;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getShouldFilter() {
        return this.shouldFilter;
    }

    public final void setAlertExceptionExpires(long j) {
        this.alertExceptionExpires = j;
    }

    public final void setCancelTimeoutRunnable(Runnable runnable) {
        this.cancelTimeoutRunnable = runnable;
    }

    public final void setShouldFilter(boolean z) {
        this.shouldFilter = z;
    }
}
