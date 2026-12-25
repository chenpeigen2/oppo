package com.android.systemui.util.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.IndentingPrintWriter;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.dreams.homecontrols.dagger.HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1;
import com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ObservableServiceConnection<T> implements ServiceConnection {
    public static final int DISCONNECT_REASON_BINDING_DIED = 3;
    public static final int DISCONNECT_REASON_DISCONNECTED = 2;
    public static final int DISCONNECT_REASON_NULL_BINDING = 1;
    public static final int DISCONNECT_REASON_UNBIND = 4;
    private final Executor mBgExecutor;
    private boolean mBoundCalled;
    private final Context mContext;
    private T mProxy;
    private final Intent mServiceIntent;
    private final ServiceTransformer mTransformer;
    private final UserTracker mUserTracker;
    private static final String TAG = "ObservableSvcConn";
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private final int mFlags = 1;
    private final ArrayList<WeakReference<Callback>> mCallbacks = new ArrayList<>();
    private Optional<Integer> mLastDisconnectReason = Optional.empty();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onConnected(Object obj);

        void onDisconnected(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ServiceTransformer {
    }

    public ObservableServiceConnection(Context context, Intent intent, UserTracker userTracker, Executor executor, ServiceTransformer serviceTransformer) {
        this.mContext = context;
        this.mServiceIntent = intent;
        this.mUserTracker = userTracker;
        this.mBgExecutor = executor;
        this.mTransformer = serviceTransformer;
    }

    private void applyToCallbacksLocked(Consumer<Callback> consumer) {
        Iterator<WeakReference<Callback>> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            Callback callback = it.next().get();
            if (callback != null) {
                consumer.accept(callback);
            } else {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindInternal() {
        boolean zBindServiceAsUser = false;
        try {
            zBindServiceAsUser = this.mContext.bindServiceAsUser(this.mServiceIntent, this, this.mFlags, this.mUserTracker.getUserHandle());
            this.mBoundCalled = true;
        } catch (SecurityException e) {
            Log.d(TAG, "Could not bind to service", e);
            this.mContext.unbindService(this);
        }
        if (DEBUG) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("bind. bound:", TAG, zBindServiceAsUser);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addCallback$1(Callback callback) {
        ArrayList<WeakReference<Callback>> arrayList = this.mCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            WeakReference<Callback> weakReference = arrayList.get(i);
            i++;
            if (weakReference.get() == callback) {
                return;
            }
        }
        this.mCallbacks.add(new WeakReference<>(callback));
        T t = this.mProxy;
        if (t != null) {
            callback.onConnected(t);
        } else if (this.mLastDisconnectReason.isPresent()) {
            callback.onDisconnected(this.mLastDisconnectReason.get().intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dump$7(IndentingPrintWriter indentingPrintWriter) {
        ArrayList<WeakReference<Callback>> arrayList = this.mCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            WeakReference<Callback> weakReference = arrayList.get(i);
            i++;
            indentingPrintWriter.println(weakReference.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dump$8(IndentingPrintWriter indentingPrintWriter) {
        indentingPrintWriter.println("mServiceIntent: " + this.mServiceIntent);
        indentingPrintWriter.println("mLastDisconnectReason: " + this.mLastDisconnectReason.orElse(-1));
        indentingPrintWriter.println("Callbacks:");
        ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(0);
        observableServiceConnection$$ExternalSyntheticLambda0.f$0 = this;
        observableServiceConnection$$ExternalSyntheticLambda0.f$1 = indentingPrintWriter;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, observableServiceConnection$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindingDied$10() {
        onDisconnected(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisconnected$4(Callback callback) {
        callback.onDisconnected(this.mLastDisconnectReason.get().intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNullBinding$11() {
        onDisconnected(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceConnected$5(Callback callback) {
        callback.onConnected(this.mProxy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onServiceConnected$6(IBinder iBinder) {
        if (DEBUG) {
            Log.d(TAG, "onServiceConnected");
        }
        this.mProxy = (T) ((HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1) this.mTransformer).$factory.create(IHomeControlsRemoteProxy.Stub.asInterface(iBinder));
        ObservableServiceConnection$$ExternalSyntheticLambda2 observableServiceConnection$$ExternalSyntheticLambda2 = new ObservableServiceConnection$$ExternalSyntheticLambda2(0);
        observableServiceConnection$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        applyToCallbacksLocked(observableServiceConnection$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceDisconnected$9() {
        onDisconnected(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeCallback$2(Callback callback, WeakReference weakReference) {
        return weakReference.get() == callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeCallback$3(Callback callback) {
        ArrayList<WeakReference<Callback>> arrayList = this.mCallbacks;
        ObservableServiceConnection$$ExternalSyntheticLambda7 observableServiceConnection$$ExternalSyntheticLambda7 = new ObservableServiceConnection$$ExternalSyntheticLambda7();
        observableServiceConnection$$ExternalSyntheticLambda7.f$0 = callback;
        VarHandle.storeStoreFence();
        arrayList.removeIf(observableServiceConnection$$ExternalSyntheticLambda7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unbind$0() {
        onDisconnected(4);
    }

    private void onDisconnected(int i) {
        if (DEBUG) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "onDisconnected:", TAG);
        }
        if (this.mBoundCalled) {
            this.mBoundCalled = false;
            this.mLastDisconnectReason = Optional.of(Integer.valueOf(i));
            this.mContext.unbindService(this);
            this.mProxy = null;
            ObservableServiceConnection$$ExternalSyntheticLambda2 observableServiceConnection$$ExternalSyntheticLambda2 = new ObservableServiceConnection$$ExternalSyntheticLambda2(1);
            observableServiceConnection$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            applyToCallbacksLocked(observableServiceConnection$$ExternalSyntheticLambda2);
        }
    }

    public void addCallback(Callback callback) {
        if (DEBUG) {
            Log.d(TAG, "addCallback:" + callback);
        }
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda1 observableServiceConnection$$ExternalSyntheticLambda1 = new ObservableServiceConnection$$ExternalSyntheticLambda1(1);
        observableServiceConnection$$ExternalSyntheticLambda1.f$0 = this;
        observableServiceConnection$$ExternalSyntheticLambda1.f$1 = callback;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda1);
    }

    public void bind() {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(1);
        observableServiceConnection$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda3);
    }

    public void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("ObservableServiceConnection state:");
        ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(1);
        observableServiceConnection$$ExternalSyntheticLambda0.f$0 = this;
        observableServiceConnection$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, observableServiceConnection$$ExternalSyntheticLambda0);
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(4);
        observableServiceConnection$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda3);
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(2);
        observableServiceConnection$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda3);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda0 observableServiceConnection$$ExternalSyntheticLambda0 = new ObservableServiceConnection$$ExternalSyntheticLambda0(2);
        observableServiceConnection$$ExternalSyntheticLambda0.f$0 = this;
        observableServiceConnection$$ExternalSyntheticLambda0.f$1 = iBinder;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda0);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(0);
        observableServiceConnection$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda3);
    }

    public void removeCallback(Callback callback) {
        if (DEBUG) {
            Log.d(TAG, "removeCallback:" + callback);
        }
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda1 observableServiceConnection$$ExternalSyntheticLambda1 = new ObservableServiceConnection$$ExternalSyntheticLambda1(0);
        observableServiceConnection$$ExternalSyntheticLambda1.f$0 = this;
        observableServiceConnection$$ExternalSyntheticLambda1.f$1 = callback;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda1);
    }

    public void unbind() {
        Executor executor = this.mBgExecutor;
        ObservableServiceConnection$$ExternalSyntheticLambda3 observableServiceConnection$$ExternalSyntheticLambda3 = new ObservableServiceConnection$$ExternalSyntheticLambda3(3);
        observableServiceConnection$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(observableServiceConnection$$ExternalSyntheticLambda3);
    }
}
