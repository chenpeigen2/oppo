package com.android.systemui.globalactions;

import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.GlobalActions;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ExtensionController;
import com.android.systemui.statusbar.policy.ExtensionControllerImpl;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class GlobalActionsComponent implements CoreStartable, CommandQueue.Callbacks, GlobalActions.GlobalActionsManager {
    public IStatusBarService mBarService;
    public final CommandQueue mCommandQueue;
    public ExtensionControllerImpl.ExtensionImpl mExtension;
    public final ExtensionController mExtensionController;
    public final Provider mGlobalActionsProvider;
    public GlobalActions mPlugin;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;

    public GlobalActionsComponent(CommandQueue commandQueue, ExtensionController extensionController, Provider provider, StatusBarKeyguardViewManager statusBarKeyguardViewManager) {
        this.mCommandQueue = commandQueue;
        this.mExtensionController = extensionController;
        this.mGlobalActionsProvider = provider;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleShowGlobalActionsMenu() {
        ((GlobalActions) this.mExtension.get()).showGlobalActions(this);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleShowOrHideGlobalActionsMenu() {
        ((GlobalActions) this.mExtension.get()).showOrHideGlobalActions(this);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleShowShutdownUi(String str, boolean z) {
        ((GlobalActions) this.mExtension.get()).showShutdownUi(z, str);
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void onGlobalActionsHidden() {
        try {
            this.mStatusBarKeyguardViewManager.setGlobalActionsVisible(false);
            this.mBarService.onGlobalActionsHidden();
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void onGlobalActionsShown() {
        try {
            this.mStatusBarKeyguardViewManager.setGlobalActionsVisible(true);
            this.mBarService.onGlobalActionsShown();
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void reboot(boolean z) {
        try {
            Log.i("GlobalActionsComponent", "reboot-- safeMode: " + z, new Throwable("reboot callers"));
            this.mBarService.reboot(z);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.plugins.GlobalActions.GlobalActionsManager
    public final void shutdown() {
        try {
            Log.i("GlobalActionsComponent", "shutdown--", new Throwable("shutdown callers"));
            this.mBarService.shutdown();
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR));
        ExtensionControllerImpl.ExtensionBuilder extensionBuilderNewExtension = ((ExtensionControllerImpl) this.mExtensionController).newExtension();
        extensionBuilderNewExtension.withPlugin(GlobalActions.class);
        Provider provider = this.mGlobalActionsProvider;
        Objects.requireNonNull(provider);
        GlobalActionsComponent$$ExternalSyntheticLambda0 globalActionsComponent$$ExternalSyntheticLambda0 = new GlobalActionsComponent$$ExternalSyntheticLambda0();
        globalActionsComponent$$ExternalSyntheticLambda0.f$0 = provider;
        VarHandle.storeStoreFence();
        extensionBuilderNewExtension.withDefault(globalActionsComponent$$ExternalSyntheticLambda0);
        GlobalActionsComponent$$ExternalSyntheticLambda1 globalActionsComponent$$ExternalSyntheticLambda1 = new GlobalActionsComponent$$ExternalSyntheticLambda1();
        globalActionsComponent$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        extensionBuilderNewExtension.mExtension.mCallbacks.add(globalActionsComponent$$ExternalSyntheticLambda1);
        ExtensionControllerImpl.ExtensionImpl extensionImplBuild = extensionBuilderNewExtension.build();
        this.mExtension = extensionImplBuild;
        this.mPlugin = (GlobalActions) extensionImplBuild.get();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
    }
}
