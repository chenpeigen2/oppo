package com.android.systemui.biometrics;

import android.content.Context;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.RemoteException;
import android.os.Trace;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsDisplayMode implements UdfpsDisplayModeProvider {
    private final AuthController authController;
    private final Context context;
    private Request currentRequest;
    private final Execution execution;
    private final UdfpsLogger logger;

    public UdfpsDisplayMode(Context context, Execution execution, AuthController authController, UdfpsLogger udfpsLogger) {
        this.context = context;
        this.execution = execution;
        this.authController = authController;
        this.logger = udfpsLogger;
    }

    @Override // com.android.systemui.biometrics.UdfpsDisplayModeProvider
    public void disable(Runnable runnable) {
        ((ExecutionImpl) this.execution).mainLooper.isCurrentThread();
        this.logger.v("UdfpsDisplayMode", "disable");
        Request request = this.currentRequest;
        if (request == null) {
            this.logger.w("UdfpsDisplayMode", "disable | already disabled");
            return;
        }
        Trace.beginSection("UdfpsDisplayMode.disable");
        try {
            IUdfpsRefreshRateRequestCallback udfpsRefreshRateCallback = this.authController.getUdfpsRefreshRateCallback();
            udfpsRefreshRateCallback.getClass();
            udfpsRefreshRateCallback.onRequestDisabled(request.getDisplayId());
            this.logger.v("UdfpsDisplayMode", "disable | removed the UDFPS refresh rate request");
        } catch (RemoteException e) {
            this.logger.e("UdfpsDisplayMode", "disable", e);
        }
        this.currentRequest = null;
        if (runnable != null) {
            runnable.run();
        } else {
            this.logger.w("UdfpsDisplayMode", "disable | onDisabled is null");
        }
        Trace.endSection();
    }

    @Override // com.android.systemui.biometrics.UdfpsDisplayModeProvider
    public void enable(Runnable runnable) {
        ((ExecutionImpl) this.execution).mainLooper.isCurrentThread();
        this.logger.v("UdfpsDisplayMode", "enable");
        if (this.currentRequest != null) {
            this.logger.e("UdfpsDisplayMode", "enable | already requested");
            return;
        }
        if (this.authController.getUdfpsRefreshRateCallback() == null) {
            this.logger.e("UdfpsDisplayMode", "enable | mDisplayManagerCallback is null");
            return;
        }
        Trace.beginSection("UdfpsDisplayMode.enable");
        Request request = new Request(this.context.getDisplayId());
        this.currentRequest = request;
        try {
            IUdfpsRefreshRateRequestCallback udfpsRefreshRateCallback = this.authController.getUdfpsRefreshRateCallback();
            udfpsRefreshRateCallback.getClass();
            udfpsRefreshRateCallback.onRequestEnabled(request.getDisplayId());
            this.logger.v("UdfpsDisplayMode", "enable | requested optimal refresh rate for UDFPS");
        } catch (RemoteException e) {
            this.logger.e("UdfpsDisplayMode", "enable", e);
        }
        if (runnable != null) {
            runnable.run();
        } else {
            this.logger.w("UdfpsDisplayMode", "enable | onEnabled is null");
        }
        Trace.endSection();
    }
}
