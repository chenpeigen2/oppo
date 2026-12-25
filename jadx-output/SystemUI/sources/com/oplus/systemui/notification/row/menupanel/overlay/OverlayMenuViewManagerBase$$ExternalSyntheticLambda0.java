package com.oplus.systemui.notification.row.menupanel.overlay;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OverlayMenuViewManagerBase$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OverlayMenuViewManagerBase$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = (Function0) this.f$0;
                Function0 function02 = (Function0) this.f$1;
                if (function0 != null) {
                    function0.invoke();
                }
                function02.invoke();
                break;
            default:
                OverlayMenuViewManagerBase overlayMenuViewManagerBase = (OverlayMenuViewManagerBase) this.f$0;
                OverlayMenuShowRequest overlayMenuShowRequest = (OverlayMenuShowRequest) this.f$1;
                if (!overlayMenuViewManagerBase.suppressPopupDismissCallback) {
                    if (overlayMenuViewManagerBase.itemClickConsumed) {
                        overlayMenuViewManagerBase.requestSessionHide(OverlayMenuShowRequest.CAUSE_ITEM_CLICK, true);
                    } else {
                        overlayMenuShowRequest.getOnOutsideClick().invoke();
                        overlayMenuViewManagerBase.requestSessionHide(OverlayMenuShowRequest.CAUSE_POPUP_DISMISS, true);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
