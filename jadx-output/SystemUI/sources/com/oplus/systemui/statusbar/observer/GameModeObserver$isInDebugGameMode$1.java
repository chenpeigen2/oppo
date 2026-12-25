package com.oplus.systemui.statusbar.observer;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GameModeObserver$isInDebugGameMode$1 implements LogUtil.IDebug {
    public static final GameModeObserver$isInDebugGameMode$1 INSTANCE = new GameModeObserver$isInDebugGameMode$1();

    @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
    public final String debugInfo() {
        return "fail to get game mode setting";
    }
}
