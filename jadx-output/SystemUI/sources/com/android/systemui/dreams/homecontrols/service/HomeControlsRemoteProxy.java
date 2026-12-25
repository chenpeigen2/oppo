package com.android.systemui.dreams.homecontrols.service;

import com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy;
import com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxyExtKt;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HomeControlsRemoteProxy extends FlowDumperImpl {
    private final Flow componentInfo;
    private final IHomeControlsRemoteProxy proxy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        HomeControlsRemoteProxy create(IHomeControlsRemoteProxy iHomeControlsRemoteProxy);
    }

    public HomeControlsRemoteProxy(CoroutineScope coroutineScope, DumpManager dumpManager, IHomeControlsRemoteProxy iHomeControlsRemoteProxy) {
        super(dumpManager, null);
        this.proxy = iHomeControlsRemoteProxy;
        this.componentInfo = FlowKt.filterNotNull(dumpValue(FlowKt.stateIn(FlowKt.distinctUntilChanged(IHomeControlsRemoteProxyExtKt.getControlsSettings(iHomeControlsRemoteProxy)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null), "componentInfo"));
    }

    public final Flow getComponentInfo() {
        return this.componentInfo;
    }
}
