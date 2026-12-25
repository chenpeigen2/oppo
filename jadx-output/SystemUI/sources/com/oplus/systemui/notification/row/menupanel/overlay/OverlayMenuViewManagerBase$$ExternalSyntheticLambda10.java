package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OverlayMenuViewManagerBase$$ExternalSyntheticLambda10 implements Function0 {
    public /* synthetic */ OverlayMenuViewManagerBase f$0;
    public /* synthetic */ OverlayMenuShowRequest f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OverlayMenuViewManagerBase overlayMenuViewManagerBase = this.f$0;
        OverlayMenuShowRequest overlayMenuShowRequest = this.f$1;
        int i = this.f$2;
        View originView = overlayMenuShowRequest.getOriginView();
        if (i == overlayMenuViewManagerBase.showGeneration && overlayMenuViewManagerBase.getPhase() == OverlayMenuViewPhase.SHOWING) {
            overlayMenuViewManagerBase.onOverlayShowAnimationEnd(originView);
        }
        return Unit.INSTANCE;
    }
}
