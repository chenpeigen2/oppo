package com.android.keyguard;

import android.os.PowerManager;
import android.os.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserActivityNotifier {
    private final PowerManager powerManager;
    private final Executor uiBgExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.UserActivityNotifier$notifyUserActivity$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $event;
        public /* synthetic */ long $timeOfActivity;
        public /* synthetic */ UserActivityNotifier this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.powerManager.userActivity(this.$timeOfActivity, this.$event, 0);
        }
    }

    public UserActivityNotifier(Executor executor, PowerManager powerManager) {
        this.uiBgExecutor = executor;
        this.powerManager = powerManager;
    }

    public static /* synthetic */ void notifyUserActivity$default(UserActivityNotifier userActivityNotifier, long j, int i) {
        if ((i & 1) != 0) {
            j = SystemClock.uptimeMillis();
        }
        userActivityNotifier.notifyUserActivity((i & 2) != 0 ? 0 : 2, j);
    }

    public final void notifyUserActivity(int i, long j) {
        Executor executor = this.uiBgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$timeOfActivity = j;
        anonymousClass1.$event = i;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
