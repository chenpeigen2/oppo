package com.oplus.systemui.common;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAppSwitchDispatcher$ensureAppSwitchObserverRegistered$1 implements LogUtil.IDebug {
    public /* synthetic */ OplusAppSwitchDispatcher this$0;

    @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
    public final String debugInfo() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(this.this$0.listeners.size(), "registerAppSwitchObserver listeners=");
    }
}
