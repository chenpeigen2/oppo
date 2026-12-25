package com.android.wm.shell.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Slog;
import com.android.wm.shell.common.RemoteCallable;
import java.lang.invoke.VarHandle;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SingleInstanceRemoteListener<C extends RemoteCallable, L extends IInterface> {
    private static final String TAG = "SingleInstanceRemoteListener";
    private final C mCallableController;
    L mListener;
    private final IBinder.DeathRecipient mListenerDeathRecipient = new AnonymousClass1();
    private final Consumer<C> mOnRegisterCallback;
    private final Consumer<C> mOnUnregisterCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.common.SingleInstanceRemoteListener$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IBinder.DeathRecipient {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$binderDied$0(RemoteCallable remoteCallable) {
            SingleInstanceRemoteListener singleInstanceRemoteListener = SingleInstanceRemoteListener.this;
            singleInstanceRemoteListener.mListener = null;
            singleInstanceRemoteListener.mOnUnregisterCallback.accept(remoteCallable);
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            RemoteCallable remoteCallable = SingleInstanceRemoteListener.this.mCallableController;
            ShellExecutor remoteCallExecutor = SingleInstanceRemoteListener.this.mCallableController.getRemoteCallExecutor();
            SingleInstanceRemoteListener$1$$ExternalSyntheticLambda0 singleInstanceRemoteListener$1$$ExternalSyntheticLambda0 = new SingleInstanceRemoteListener$1$$ExternalSyntheticLambda0();
            singleInstanceRemoteListener$1$$ExternalSyntheticLambda0.f$0 = this;
            singleInstanceRemoteListener$1$$ExternalSyntheticLambda0.f$1 = remoteCallable;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(singleInstanceRemoteListener$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface RemoteCall<L> {
        void accept(L l);
    }

    public SingleInstanceRemoteListener(C c, Consumer<C> consumer, Consumer<C> consumer2) {
        this.mCallableController = c;
        this.mOnRegisterCallback = consumer;
        this.mOnUnregisterCallback = consumer2;
    }

    public void call(RemoteCall<L> remoteCall) {
        L l = this.mListener;
        if (l == null) {
            Slog.e(TAG, "Failed remote call on null listener");
            return;
        }
        try {
            remoteCall.accept(l);
        } catch (RemoteException e) {
            Slog.e(TAG, "Failed remote call", e);
        }
    }

    public void register(L l) {
        L l2 = this.mListener;
        if (l2 != null) {
            l2.asBinder().unlinkToDeath(this.mListenerDeathRecipient, 0);
        }
        if (l != null) {
            try {
                l.asBinder().linkToDeath(this.mListenerDeathRecipient, 0);
            } catch (RemoteException unused) {
                Slog.e(TAG, "Failed to link to death");
                return;
            }
        }
        this.mListener = l;
        this.mOnRegisterCallback.accept(this.mCallableController);
    }

    public void unregister() {
        L l = this.mListener;
        if (l != null) {
            try {
                l.asBinder().unlinkToDeath(this.mListenerDeathRecipient, 0);
            } catch (NoSuchElementException e) {
                Slog.e(TAG, "unregister...unlink to death" + e);
            }
        }
        this.mListener = null;
        this.mOnUnregisterCallback.accept(this.mCallableController);
    }
}
