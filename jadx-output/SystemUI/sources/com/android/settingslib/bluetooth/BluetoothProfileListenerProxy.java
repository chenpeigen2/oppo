package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothProfile;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BluetoothProfileListenerProxy implements BluetoothProfile.ServiceListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BluetoothProfileListenerProxy";
    private final BluetoothProfile.ServiceListener listener;
    private final Handler profileHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
    }

    public BluetoothProfileListenerProxy(BluetoothProfile.ServiceListener serviceListener, Handler handler) {
        this.listener = serviceListener;
        this.profileHandler = handler;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        Looper looperMyLooper = Looper.myLooper();
        Log.d(TAG, "onServiceConnected , profileHandler : " + this.profileHandler);
        if (this.profileHandler != null && Intrinsics.areEqual(looperMyLooper, Looper.getMainLooper())) {
            Handler handler = this.profileHandler;
            if (!Intrinsics.areEqual(looperMyLooper, handler != null ? handler.getLooper() : null)) {
                Handler handler2 = this.profileHandler;
                if (handler2 != null) {
                    BluetoothProfileListenerProxy$$ExternalSyntheticLambda0 bluetoothProfileListenerProxy$$ExternalSyntheticLambda0 = new BluetoothProfileListenerProxy$$ExternalSyntheticLambda0();
                    bluetoothProfileListenerProxy$$ExternalSyntheticLambda0.f$0 = this;
                    bluetoothProfileListenerProxy$$ExternalSyntheticLambda0.f$1 = i;
                    bluetoothProfileListenerProxy$$ExternalSyntheticLambda0.f$2 = bluetoothProfile;
                    VarHandle.storeStoreFence();
                    handler2.post(bluetoothProfileListenerProxy$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
        }
        this.listener.onServiceConnected(i, bluetoothProfile);
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i) {
        Looper looperMyLooper = Looper.myLooper();
        Log.d(TAG, "onServiceDisconnected , profileHandler : " + this.profileHandler);
        if (this.profileHandler != null && Intrinsics.areEqual(looperMyLooper, Looper.getMainLooper())) {
            Handler handler = this.profileHandler;
            if (!Intrinsics.areEqual(looperMyLooper, handler != null ? handler.getLooper() : null)) {
                Handler handler2 = this.profileHandler;
                if (handler2 != null) {
                    BluetoothProfileListenerProxy$$ExternalSyntheticLambda1 bluetoothProfileListenerProxy$$ExternalSyntheticLambda1 = new BluetoothProfileListenerProxy$$ExternalSyntheticLambda1();
                    bluetoothProfileListenerProxy$$ExternalSyntheticLambda1.f$0 = this;
                    bluetoothProfileListenerProxy$$ExternalSyntheticLambda1.f$1 = i;
                    VarHandle.storeStoreFence();
                    handler2.post(bluetoothProfileListenerProxy$$ExternalSyntheticLambda1);
                    return;
                }
                return;
            }
        }
        this.listener.onServiceDisconnected(i);
    }
}
