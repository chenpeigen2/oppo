package com.oplus.systemui.keyguard.customize;

import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$defaultKeyguardInSettingsListener$1 implements IObserverListener {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusGLKgdBottomTipsController oplusGLKgdBottomTipsController = this.this$0;
        OplusGLKgdBottomTipsController.access$updateTipsInfo(oplusGLKgdBottomTipsController, "defaultKeyguardInSettingsChange");
        OplusGLKgdBottomTipsController.refreshPermanentDisplay$default(oplusGLKgdBottomTipsController, "defaultKeyguardInSettingsChange", 6);
    }
}
