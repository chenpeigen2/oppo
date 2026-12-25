package com.android.wm.shell.common;

import android.os.IBinder;
import android.util.Slog;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface ExternalInterfaceBinder {
    IBinder asBinder();

    default <T> void executeRemoteCallWithTaskPermission(RemoteCallable<T> remoteCallable, String str, Consumer<T> consumer, boolean z) {
        if (remoteCallable == null) {
            return;
        }
        remoteCallable.getContext().enforceCallingPermission("android.permission.MANAGE_ACTIVITY_TASKS", str);
        if (!z) {
            ShellExecutor remoteCallExecutor = remoteCallable.getRemoteCallExecutor();
            ExternalInterfaceBinder$$ExternalSyntheticLambda0 externalInterfaceBinder$$ExternalSyntheticLambda0 = new ExternalInterfaceBinder$$ExternalSyntheticLambda0(1);
            externalInterfaceBinder$$ExternalSyntheticLambda0.f$0 = consumer;
            externalInterfaceBinder$$ExternalSyntheticLambda0.f$1 = remoteCallable;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(externalInterfaceBinder$$ExternalSyntheticLambda0);
            return;
        }
        try {
            ShellExecutor remoteCallExecutor2 = remoteCallable.getRemoteCallExecutor();
            ExternalInterfaceBinder$$ExternalSyntheticLambda0 externalInterfaceBinder$$ExternalSyntheticLambda02 = new ExternalInterfaceBinder$$ExternalSyntheticLambda0(0);
            externalInterfaceBinder$$ExternalSyntheticLambda02.f$0 = consumer;
            externalInterfaceBinder$$ExternalSyntheticLambda02.f$1 = remoteCallable;
            VarHandle.storeStoreFence();
            remoteCallExecutor2.executeBlocking(externalInterfaceBinder$$ExternalSyntheticLambda02);
        } catch (InterruptedException e) {
            Slog.e("ExternalInterfaceBinder", "Remote call failed", e);
        }
    }

    void invalidate();

    default <T> void executeRemoteCallWithTaskPermission(RemoteCallable<T> remoteCallable, String str, Consumer<T> consumer) {
        executeRemoteCallWithTaskPermission(remoteCallable, str, consumer, false);
    }
}
