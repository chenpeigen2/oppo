package com.oplus.systemui.keyguard.clockstyle;

import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyguard.data.personalise.observer.KeyguardClockThemeTypeObserver;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$defaultKeyguardInSettingsListener$1 implements IObserverListener {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        boolean z2 = ((DefaultKeyguardInSettingsObserver) keyguardStyleClockControllerImpl.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard;
        KgdLogUtil.i("KeyguardStyleClockController", "defaultKeyguardInSettingsListener: onChange isDefaultKeyguard=" + z2);
        keyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility(((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl.statusBarStateControllerImpl.get()).getState(), ((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardStyleClockControllerImpl.keyguardStateController.get())).mKeyguardFadingAway, "KeyguardInSettings", z2);
        if (z2) {
            KeyguardClockThemeTypeObserver.Companion.saveClockThemeType(keyguardStyleClockControllerImpl.context, 0, SettingsStyleDataUtil.getUserId());
        }
    }
}
