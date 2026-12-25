package com.android.systemui.statusbar.window.data.repository;

import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarWindowStatePerDisplayRepositoryImpl$windowState$1$callback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ StatusBarWindowStatePerDisplayRepositoryImpl this$0;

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

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setWindowState(int i, int i2, int i3) {
        StatusBarWindowStatePerDisplayRepositoryImpl statusBarWindowStatePerDisplayRepositoryImpl = this.this$0;
        if (i == statusBarWindowStatePerDisplayRepositoryImpl.thisDisplayId && i2 == 1) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            statusBarWindowStatePerDisplayRepositoryImpl.getClass();
            producerScope.mo11133trySendJP2dKIU(i3 != 0 ? i3 != 1 ? i3 != 2 ? StatusBarWindowState.Hidden : StatusBarWindowState.Hidden : StatusBarWindowState.Hiding : StatusBarWindowState.Showing);
        }
    }
}
