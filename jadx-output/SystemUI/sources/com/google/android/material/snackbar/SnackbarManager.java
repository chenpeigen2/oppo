package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SnackbarManager {
    public static SnackbarManager snackbarManager;
    public Object lock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.snackbar.SnackbarManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements Handler.Callback {
        public /* synthetic */ SnackbarManager this$0;

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            SnackbarManager snackbarManager = this.this$0;
            if (message.obj != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            synchronized (snackbarManager.lock) {
                throw null;
            }
        }
    }

    public static SnackbarManager getInstance() {
        if (snackbarManager == null) {
            SnackbarManager snackbarManager2 = new SnackbarManager();
            snackbarManager2.lock = new Object();
            Looper mainLooper = Looper.getMainLooper();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = snackbarManager2;
            VarHandle.storeStoreFence();
            new Handler(mainLooper, anonymousClass1);
            VarHandle.storeStoreFence();
            snackbarManager = snackbarManager2;
        }
        return snackbarManager;
    }
}
