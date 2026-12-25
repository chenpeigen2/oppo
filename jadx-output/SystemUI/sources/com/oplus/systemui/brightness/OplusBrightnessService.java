package com.oplus.systemui.brightness;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBrightnessService extends Service {
    private final AccessibilityManagerWrapper accessibilityMgr;
    private OplusBrightnessDialog brightDialog;
    private final BrightnessController.Factory brightnessControllerFactory;
    private final DelayableExecutor mainExecutor;
    private final ShadeInteractor shadeInteractor;
    private final BrightnessSliderController.Factory toggleSliderFactory;

    public OplusBrightnessService(BrightnessSliderController.Factory factory, BrightnessController.Factory factory2, DelayableExecutor delayableExecutor, AccessibilityManagerWrapper accessibilityManagerWrapper, ShadeInteractor shadeInteractor) {
        this.toggleSliderFactory = factory;
        this.brightnessControllerFactory = factory2;
        this.mainExecutor = delayableExecutor;
        this.accessibilityMgr = accessibilityManagerWrapper;
        this.shadeInteractor = shadeInteractor;
    }

    @Override // android.app.Service
    public final /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return (IBinder) onBind(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OplusBrightnessDialog oplusBrightnessDialog = this.brightDialog;
        if (oplusBrightnessDialog != null) {
            oplusBrightnessDialog.dismiss();
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        OplusBrightnessDialog oplusBrightnessDialog = new OplusBrightnessDialog(this, this.toggleSliderFactory, this.brightnessControllerFactory, this.mainExecutor, this.accessibilityMgr, this.shadeInteractor);
        OplusBrightnessService$onCreate$1$1 oplusBrightnessService$onCreate$1$1 = new OplusBrightnessService$onCreate$1$1();
        oplusBrightnessService$onCreate$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        oplusBrightnessDialog.setOnDismissListener(oplusBrightnessService$onCreate$1$1);
        this.brightDialog = oplusBrightnessDialog;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        OplusBrightnessDialog oplusBrightnessDialog = this.brightDialog;
        if (oplusBrightnessDialog != null) {
            oplusBrightnessDialog.dismiss();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        OplusBrightnessDialog oplusBrightnessDialog = this.brightDialog;
        if (oplusBrightnessDialog != null) {
            oplusBrightnessDialog.updateIntent(intent);
        }
        OplusBrightnessDialog oplusBrightnessDialog2 = this.brightDialog;
        if (oplusBrightnessDialog2 != null) {
            oplusBrightnessDialog2.show();
        }
        return iOnStartCommand;
    }

    @Override // android.app.Service
    public Void onBind(Intent intent) {
        return null;
    }
}
