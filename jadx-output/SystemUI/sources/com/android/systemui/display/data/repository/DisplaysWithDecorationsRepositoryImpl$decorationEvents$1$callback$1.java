package com.android.systemui.display.data.repository;

import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.window.DesktopExperienceFlags;
import com.android.systemui.display.data.repository.DisplaysWithDecorationsRepositoryImpl;
import com.android.systemui.statusbar.CommandQueue;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ DisplaysWithDecorationsRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayAddSystemDecorations(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
            producerScope.mo11133trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Add(i));
        } else if (this.this$0.windowManager.shouldShowSystemDecors(i)) {
            producerScope.mo11133trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Add(i));
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoveSystemDecorations(int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Remove(i));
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
}
