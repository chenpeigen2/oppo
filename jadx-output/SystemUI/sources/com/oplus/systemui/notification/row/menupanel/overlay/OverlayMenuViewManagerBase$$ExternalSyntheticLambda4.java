package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OverlayMenuViewManagerBase$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OverlayMenuViewManagerBase$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((OverlayMenuPlacementAdapter) this.f$0).animateCloneBack((View) this.f$1, (View) obj);
                return Unit.INSTANCE;
            case 1:
                return OverlayMenuViewManagerBase.m10337$r8$lambda$9s2FnOtnMCsDeQWYt3rEIkb3yk((OverlayMenuViewManagerBase) this.f$0, (Job) this.f$1);
            default:
                OverlayMenuViewManagerBase overlayMenuViewManagerBase = (OverlayMenuViewManagerBase) this.f$0;
                OverlayMenuShowRequest overlayMenuShowRequest = (OverlayMenuShowRequest) this.f$1;
                Integer num = (Integer) obj;
                num.getClass();
                overlayMenuViewManagerBase.itemClickConsumed = true;
                overlayMenuViewManagerBase.requestSessionHide(OverlayMenuShowRequest.CAUSE_ITEM_CLICK, ((Boolean) overlayMenuShowRequest.getOnItemClick().invoke(num)).booleanValue());
                return Unit.INSTANCE;
        }
    }
}
