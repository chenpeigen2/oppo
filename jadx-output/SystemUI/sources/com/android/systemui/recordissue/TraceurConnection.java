package com.android.systemui.recordissue;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.settings.UserContextProvider;
import com.android.traceur.TraceConfig;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TraceurConnection extends UserAwareConnection {
    private final Looper bgLooper;
    private final List<Runnable> onBound;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Provider {
        private final Looper bgLooper;
        private final UserContextProvider userContextProvider;

        public Provider(UserContextProvider userContextProvider, Looper looper) {
            this.userContextProvider = userContextProvider;
            this.bgLooper = looper;
        }

        public final TraceurConnection create() {
            return new TraceurConnection(this.userContextProvider, this.bgLooper);
        }
    }

    public TraceurConnection(UserContextProvider userContextProvider, Looper looper) {
        super(userContextProvider, new Intent().setClassName("com.android.traceur", "com.android.traceur.BindableTraceService"));
        this.bgLooper = looper;
        this.onBound = new CopyOnWriteArrayList(new ArrayList());
    }

    public static Object sendMessage$default(TraceurConnection traceurConnection, int i, Bundle bundle, Messenger messenger, int i2) throws RemoteException {
        if ((i2 & 2) != 0) {
            bundle = new Bundle();
        }
        if ((i2 & 4) != 0) {
            messenger = null;
        }
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            Messenger binder = traceurConnection.getBinder();
            if (binder != null) {
                binder.send(messageObtain);
                return Unit.INSTANCE;
            }
            List<Runnable> list = traceurConnection.onBound;
            TraceurConnection$sendMessage$1 traceurConnection$sendMessage$1 = new TraceurConnection$sendMessage$1();
            traceurConnection$sendMessage$1.this$0 = traceurConnection;
            traceurConnection$sendMessage$1.$msg = messageObtain;
            VarHandle.storeStoreFence();
            return Boolean.valueOf(list.add(traceurConnection$sendMessage$1));
        } catch (Exception e) {
            return Integer.valueOf(Log.e("TraceurConnection", "failed to notify Traceur", e));
        }
    }

    public final List<Runnable> getOnBound() {
        return this.onBound;
    }

    public final Object getTags(IssueRecordingState issueRecordingState) {
        return sendMessage$default(this, 3, null, new Messenger(new TagsHandler(this.bgLooper, issueRecordingState)), 2);
    }

    @Override // com.android.systemui.recordissue.UserAwareConnection, android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        super.onServiceConnected(componentName, iBinder);
        Iterator<T> it = this.onBound.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.onBound.clear();
    }

    public final void shareTraces(List<? extends Uri> list) throws RemoteException {
        sendMessage$default(this, 2, null, new Messenger(new ShareFilesHandler(list, getUserContextProvider(), this.bgLooper)), 2);
    }

    public final void startTracing(TraceConfig traceConfig) throws RemoteException {
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.android.traceur.trace_type", traceConfig);
        sendMessage$default(this, 0, bundle, null, 4);
    }

    public final Object stopTracing() {
        return sendMessage$default(this, 1, null, null, 6);
    }
}
