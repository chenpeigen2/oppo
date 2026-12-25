package com.oplus.systemui.keyguard.gradientmask;

import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardGradientMaskController$defaultKeyguardInSettingsListener$1 implements IObserverListener {
    public /* synthetic */ OplusKeyguardGradientMaskController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
        oplusKeyguardGradientMaskController.renderingMaskState.setDefaultKeyguard(((DefaultKeyguardInSettingsObserver) oplusKeyguardGradientMaskController.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard);
        oplusKeyguardGradientMaskController.updateMaskViewState("onDefaultKeyguardChanged", true);
    }
}
