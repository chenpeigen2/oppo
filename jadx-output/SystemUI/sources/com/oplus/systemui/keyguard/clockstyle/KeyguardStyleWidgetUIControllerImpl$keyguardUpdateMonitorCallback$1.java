package com.oplus.systemui.keyguard.clockstyle;

import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleWidgetUIControllerImpl$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardStyleWidgetUIControllerImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSecureLockDeviceEnabledUpdated(boolean z) {
        Bundle bundleM = MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("isSecureLock", z);
        KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl = this.this$0;
        keyguardStyleWidgetUIControllerImpl.widgetPlugin.sendCommand("setWidgetsSecureLockState", bundleM);
        keyguardStyleWidgetUIControllerImpl.setWidgetsVisibility("onSecureLockDeviceEnabledUpdated isSecureLockDeviceEnabled:" + z);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        ObserverDispatcher observerDispatcher = ObserverDispatcher.getInstance();
        Uri uriFor = Settings.System.getUriFor("animationBlurrySwitch");
        KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl = this.this$0;
        observerDispatcher.registerObserver(uriFor, keyguardStyleWidgetUIControllerImpl.animationBlurSwitchObserver);
        keyguardStyleWidgetUIControllerImpl.animBlurStatus = keyguardStyleWidgetUIControllerImpl.isMaterialBlurEnabled$1();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        ObserverDispatcher.getInstance().unregisterObserver(this.this$0.animationBlurSwitchObserver);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleWidgetUIControllerImpl-->onUserUnlocked");
        }
        this.this$0.sendUserUnlockState(true);
    }
}
