package com.oplus.systemui.keyguard.clockstyle;

import com.oplus.systemui.keyguard.settingsvalue.ClockSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1$onCall$9$2 implements Runnable {
    public /* synthetic */ boolean $isShowColon;
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ClockSettingsValueProxy.Companion.setKeyguardStyleClockShowColon(this.this$0.context, this.$isShowColon);
    }
}
