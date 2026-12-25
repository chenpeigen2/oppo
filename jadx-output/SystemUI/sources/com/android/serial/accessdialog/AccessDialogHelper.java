package com.android.serial.accessdialog;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.serial.SerialPort;
import android.hardware.serial.SerialPortListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.IBinder;
import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AccessDialogHelper {
    private final CharSequence appLabel;
    private final Context context;
    public boolean granted;
    private final Intent intent;
    public SerialPortDisconnectedListener listener;
    private final String packageName;
    public boolean persistent;
    private final String requestedPort;
    private final SerialAccessManager serialAccessManager;
    private final IBinder token;
    public final int uid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SerialPortDisconnectedListener implements SerialPortListener {
        private final Runnable callback;

        public SerialPortDisconnectedListener(Runnable runnable) {
            this.callback = runnable;
        }

        public final Runnable getCallback() {
            return this.callback;
        }

        public void onSerialPortConnected(SerialPort serialPort) {
        }

        public void onSerialPortDisconnected(SerialPort serialPort) {
            if (Intrinsics.areEqual(AccessDialogHelper.this.getRequestedPort(), serialPort.getName())) {
                this.callback.run();
            }
        }
    }

    public AccessDialogHelper(Context context, Intent intent, SerialAccessManager serialAccessManager) {
        CharSequence charSequenceLoadLabel;
        this.context = context;
        this.intent = intent;
        this.serialAccessManager = serialAccessManager;
        Bundle extras = intent.getExtras();
        IBinder binder = extras != null ? extras.getBinder("android.hardware.serial.EXTRA_REQUEST_TOKEN") : null;
        if (binder == null) {
            Path$$ExternalSyntheticBUOutline0.m("Missing android.hardware.serial.EXTRA_REQUEST_TOKEN parameter");
            throw null;
        }
        this.token = binder;
        String stringExtra = intent.getStringExtra("android.hardware.serial.EXTRA_PORT");
        if (stringExtra == null) {
            Path$$ExternalSyntheticBUOutline0.m("Missing android.hardware.serial.EXTRA_PORT parameter");
            throw null;
        }
        this.requestedPort = stringExtra;
        String stringExtra2 = intent.getStringExtra("android.hardware.serial.EXTRA_PACKAGE_NAME");
        if (stringExtra2 == null) {
            Path$$ExternalSyntheticBUOutline0.m("Missing android.hardware.serial.EXTRA_PACKAGE_NAME parameter");
            throw null;
        }
        this.packageName = stringExtra2;
        int intExtra = intent.getIntExtra("android.hardware.serial.EXTRA_UID", -1);
        if (intExtra == -1) {
            Path$$ExternalSyntheticBUOutline0.m("Missing android.hardware.serial.EXTRA_UID parameter");
            throw null;
        }
        this.uid = intExtra;
        PackageManager packageManager = context.getPackageManager();
        try {
            charSequenceLoadLabel = packageManager.getApplicationInfo(stringExtra2, 4194304).loadLabel(packageManager);
            charSequenceLoadLabel.getClass();
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(AccessDialogActivity.TAG, "Can't find package " + this.packageName, e);
            charSequenceLoadLabel = this.packageName;
        } catch (RuntimeException e2) {
            Log.e(AccessDialogActivity.TAG, "Can't access label for package " + this.packageName, e2);
            charSequenceLoadLabel = this.packageName;
        }
        this.appLabel = charSequenceLoadLabel;
    }

    public final CharSequence getAppLabel() {
        return this.appLabel;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getGranted() {
        return this.granted;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getPersistent() {
        return this.persistent;
    }

    public final String getRequestedPort() {
        return this.requestedPort;
    }

    public final SerialAccessManager getSerialAccessManager() {
        return this.serialAccessManager;
    }

    public final IBinder getToken() {
        return this.token;
    }

    public final int getUid() {
        return this.uid;
    }

    public final void registerSerialPortDisconnectedCallback(Runnable runnable) {
        this.listener = new SerialPortDisconnectedListener(runnable);
        SerialAccessManager serialAccessManager = this.serialAccessManager;
        HandlerExecutor handlerExecutor = new HandlerExecutor(Handler.getMain());
        SerialPortDisconnectedListener serialPortDisconnectedListener = this.listener;
        if (serialPortDisconnectedListener == null) {
            serialPortDisconnectedListener = null;
        }
        serialAccessManager.registerSerialPortListener(handlerExecutor, serialPortDisconnectedListener);
    }

    public final void sendResult() {
        boolean z = this.granted;
        SerialAccessManager serialAccessManager = this.serialAccessManager;
        int i = this.uid;
        if (z) {
            serialAccessManager.grantSerialPortAccess(this.requestedPort, i, this.persistent, this.token);
        } else {
            serialAccessManager.revokeSerialPortAccess(this.requestedPort, i, this.persistent, this.token);
        }
    }

    public final void setGranted(boolean z) {
        this.granted = z;
    }

    public final void setPersistent(boolean z) {
        this.persistent = z;
    }

    public final void unregisterSerialPortDisconnectedCallback() {
        SerialAccessManager serialAccessManager = this.serialAccessManager;
        SerialPortDisconnectedListener serialPortDisconnectedListener = this.listener;
        if (serialPortDisconnectedListener == null) {
            serialPortDisconnectedListener = null;
        }
        serialAccessManager.unregisterSerialPortListener(serialPortDisconnectedListener);
    }
}
