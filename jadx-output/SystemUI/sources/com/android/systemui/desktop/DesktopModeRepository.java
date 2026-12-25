package com.android.systemui.desktop;

import com.android.wm.shell.desktopmode.api.DesktopMode;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DesktopModeRepository {
    private final Optional<DesktopMode> desktopMode;
    private final StateFlow desktopModeFlow;
    private final ConcurrentHashMap<Integer, Boolean> displayDesktopState = new ConcurrentHashMap<>();

    public DesktopModeRepository(Executor executor, CoroutineScope coroutineScope, Optional<DesktopMode> optional) {
        this.desktopMode = optional;
        DesktopModeRepository$desktopModeFlow$1 desktopModeRepository$desktopModeFlow$1 = new DesktopModeRepository$desktopModeFlow$1();
        desktopModeRepository$desktopModeFlow$1.$backgroundScope = coroutineScope;
        desktopModeRepository$desktopModeFlow$1.this$0 = this;
        desktopModeRepository$desktopModeFlow$1.$uiBackgroundExecutor = executor;
        VarHandle.storeStoreFence();
        this.desktopModeFlow = (StateFlow) optional.map(desktopModeRepository$desktopModeFlow$1).orElse(StateFlowKt.MutableStateFlow(new ConcurrentHashMap()));
    }

    public final Boolean isDisplayInDesktopMode(int i) {
        Object obj = ((Map) this.desktopModeFlow.getValue()).get(Integer.valueOf(i));
        if (obj == null) {
            Optional<DesktopMode> optional = this.desktopMode;
            DesktopModeRepository$isDisplayInDesktopMode$1$1 desktopModeRepository$isDisplayInDesktopMode$1$1 = new DesktopModeRepository$isDisplayInDesktopMode$1$1();
            desktopModeRepository$isDisplayInDesktopMode$1$1.$displayId = i;
            desktopModeRepository$isDisplayInDesktopMode$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            obj = (Boolean) optional.map(desktopModeRepository$isDisplayInDesktopMode$1$1).orElse(null);
        }
        return (Boolean) obj;
    }
}
