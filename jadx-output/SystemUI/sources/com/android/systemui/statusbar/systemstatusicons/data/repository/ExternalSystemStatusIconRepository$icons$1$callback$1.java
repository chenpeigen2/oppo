package com.android.systemui.statusbar.systemstatusicons.data.repository;

import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.systemstatusicons.data.repository.ExternalSystemStatusIconRepository;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ExternalSystemStatusIconRepository$icons$1$callback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void removeIcon(String str) {
        if (str == null) {
            return;
        }
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new ExternalSystemStatusIconRepository.IconEvent.RemoveIcon(str));
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setIcon(String str, StatusBarIcon statusBarIcon) {
        if (str == null) {
            return;
        }
        ProducerScope producerScope = this.$$this$callbackFlow;
        if (statusBarIcon != null) {
            producerScope.mo11133trySendJP2dKIU(new ExternalSystemStatusIconRepository.IconEvent.AddIcon(str, statusBarIcon));
        } else {
            producerScope.mo11133trySendJP2dKIU(new ExternalSystemStatusIconRepository.IconEvent.RemoveIcon(str));
        }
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
}
