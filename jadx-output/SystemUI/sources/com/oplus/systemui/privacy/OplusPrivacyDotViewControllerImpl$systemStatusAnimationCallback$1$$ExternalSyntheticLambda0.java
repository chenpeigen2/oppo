package com.oplus.systemui.privacy;

import com.heytap.accessory.constant.FastPairConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusPrivacyDotViewControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        OplusPrivacyDotViewControllerImpl.access$addWakefulnessObserverIfNeeded(oplusPrivacyDotViewControllerImpl);
        synchronized (oplusPrivacyDotViewControllerImpl.lock) {
            ViewState viewState = oplusPrivacyDotViewControllerImpl.nextViewState;
            oplusPrivacyDotViewControllerImpl.setNextViewState(viewState.copy((24575 & 1) != 0 ? viewState.systemPrivacyEventIsActive : true, (24575 & 2) != 0 ? viewState.persistentDotFillColorRes : i, (24575 & 4) != 0 ? viewState.shadeExpanded : false, (24575 & 8) != 0 ? viewState.needShow : false, (24575 & 16) != 0 ? viewState.wakeAllowsPrivacyDot : false, (24575 & 32) != 0 ? viewState.rtl : false, (24575 & 64) != 0 ? viewState.rotation : 0, (24575 & 128) != 0 ? viewState.height : 0, (24575 & 256) != 0 ? viewState.x : 0, (24575 & 512) != 0 ? viewState.y : 0, (24575 & 1024) != 0 ? viewState.cornerIndex : 0, (24575 & 2048) != 0 ? viewState.designatedCorner : null, (24575 & 4096) != 0 ? viewState.contentDescription : str, (24575 & 8192) != 0 ? viewState.chipAnimationStart : false, (24575 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? viewState.preDraw : false));
        }
        return Unit.INSTANCE;
    }
}
