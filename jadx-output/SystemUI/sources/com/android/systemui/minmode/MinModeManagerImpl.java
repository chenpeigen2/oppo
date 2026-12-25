package com.android.systemui.minmode;

import com.android.systemui.minmode.MinModeManager;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MinModeManagerImpl implements MinModeManager {
    @Override // com.android.systemui.minmode.MinModeManager
    public /* bridge */ /* synthetic */ void addListener(MinModeManager.MinModeEventListener minModeEventListener) {
        super.addListener(minModeEventListener);
    }

    @Override // com.android.systemui.minmode.MinModeManager
    public /* bridge */ /* synthetic */ Flow isMinModeInForegroundFlow() {
        return super.isMinModeInForegroundFlow();
    }

    @Override // com.android.systemui.minmode.MinModeManager
    public /* bridge */ /* synthetic */ void removeListener(MinModeManager.MinModeEventListener minModeEventListener) {
        super.removeListener(minModeEventListener);
    }
}
