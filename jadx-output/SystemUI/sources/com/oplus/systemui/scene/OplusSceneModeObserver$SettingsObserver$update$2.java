package com.oplus.systemui.scene;

import com.oplus.systemui.scene.OplusSceneModeObserver;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSceneModeObserver$SettingsObserver$update$2 implements Consumer {
    public static final OplusSceneModeObserver$SettingsObserver$update$2 INSTANCE = new OplusSceneModeObserver$SettingsObserver$update$2();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((OplusSceneModeObserver.Callback) obj).onLightBrickModeChanged();
    }
}
