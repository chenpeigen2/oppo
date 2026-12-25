package com.android.systemui.flags;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RestartDozeListener$storeSleepState$1 implements Runnable {
    public /* synthetic */ boolean $sleeping;
    public /* synthetic */ RestartDozeListener this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.settings.putBool(RestartDozeListener.Companion.getRESTART_SLEEP_KEY(), this.$sleeping);
    }
}
