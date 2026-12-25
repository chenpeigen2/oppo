package com.oplus.systemui.common.appsettings;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$1 implements LogUtil.IDebug {
    public /* synthetic */ OplusGameModeAppSettingsHandler$gameModeObserver$1 this$0;

    @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
    public final String debugInfo() {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("isInGameMode change = ", this.this$0.isInGameMode);
    }
}
