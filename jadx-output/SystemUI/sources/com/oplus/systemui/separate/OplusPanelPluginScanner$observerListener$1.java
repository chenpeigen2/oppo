package com.oplus.systemui.separate;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPanelPluginScanner$observerListener$1 implements IObserverListener {
    public /* synthetic */ OplusPanelPluginScanner this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        LogUtil.i$default(LogUtil.TAG_DEVICE, "OplusPanelPluginScanner", KeyguardLogger$$ExternalSyntheticOutline0.m("onChange value: ", z), null, 8);
        this.this$0.updatePluginState$1();
    }
}
