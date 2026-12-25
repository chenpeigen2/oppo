package com.oplus.systemui.statusbar.controller;

import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemPromptController$initDeveloperMode$1 implements IObserverListener {
    public /* synthetic */ SystemPromptController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        this.this$0.updateDeveloperMode();
    }
}
