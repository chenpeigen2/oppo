package com.oplus.systemui.privacy;

import android.content.res.Resources;
import android.view.View;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusPrivacyDotViewControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPrivacyDotViewControllerImpl f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ OplusPrivacyDotViewControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Resources.NotFoundException {
        int rotation;
        switch (this.$r8$classId) {
            case 0:
                return OplusPrivacyDotViewControllerImpl.m10399$r8$lambda$OgEJzNvyYSUSld4hlX7x0cmgHM(this.f$0, this.f$1);
            case 1:
                OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl = this.f$0;
                boolean z = this.f$1;
                oplusPrivacyDotViewControllerImpl.setCornerVisibilities(4);
                synchronized (oplusPrivacyDotViewControllerImpl.lock) {
                    rotation = oplusPrivacyDotViewControllerImpl.nextViewState.getRotation();
                }
                int privacyPaddingStart = oplusPrivacyDotViewControllerImpl.getPrivacyPaddingStart(z);
                View viewSelectDesignatedCorner = oplusPrivacyDotViewControllerImpl.selectDesignatedCorner(rotation, z);
                synchronized (oplusPrivacyDotViewControllerImpl.lock) {
                    ViewState viewState = oplusPrivacyDotViewControllerImpl.nextViewState;
                    oplusPrivacyDotViewControllerImpl.setNextViewState(viewState.copy((24575 & 1) != 0 ? viewState.systemPrivacyEventIsActive : false, (24575 & 2) != 0 ? viewState.persistentDotFillColorRes : 0, (24575 & 4) != 0 ? viewState.shadeExpanded : false, (24575 & 8) != 0 ? viewState.needShow : false, (24575 & 16) != 0 ? viewState.wakeAllowsPrivacyDot : false, (24575 & 32) != 0 ? viewState.rtl : z, (24575 & 64) != 0 ? viewState.rotation : 0, (24575 & 128) != 0 ? viewState.height : 0, (24575 & 256) != 0 ? viewState.x : privacyPaddingStart, (24575 & 512) != 0 ? viewState.y : 0, (24575 & 1024) != 0 ? viewState.cornerIndex : 0, (24575 & 2048) != 0 ? viewState.designatedCorner : viewSelectDesignatedCorner, (24575 & 4096) != 0 ? viewState.contentDescription : null, (24575 & 8192) != 0 ? viewState.chipAnimationStart : false, (24575 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? viewState.preDraw : false));
                }
                return Unit.INSTANCE;
            default:
                OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl2 = this.f$0;
                boolean z2 = this.f$1;
                synchronized (oplusPrivacyDotViewControllerImpl2.lock) {
                    ViewState viewState2 = oplusPrivacyDotViewControllerImpl2.nextViewState;
                    oplusPrivacyDotViewControllerImpl2.setNextViewState(viewState2.copy((24575 & 1) != 0 ? viewState2.systemPrivacyEventIsActive : false, (24575 & 2) != 0 ? viewState2.persistentDotFillColorRes : 0, (24575 & 4) != 0 ? viewState2.shadeExpanded : false, (24575 & 8) != 0 ? viewState2.needShow : z2, (24575 & 16) != 0 ? viewState2.wakeAllowsPrivacyDot : false, (24575 & 32) != 0 ? viewState2.rtl : false, (24575 & 64) != 0 ? viewState2.rotation : 0, (24575 & 128) != 0 ? viewState2.height : 0, (24575 & 256) != 0 ? viewState2.x : 0, (24575 & 512) != 0 ? viewState2.y : 0, (24575 & 1024) != 0 ? viewState2.cornerIndex : 0, (24575 & 2048) != 0 ? viewState2.designatedCorner : null, (24575 & 4096) != 0 ? viewState2.contentDescription : null, (24575 & 8192) != 0 ? viewState2.chipAnimationStart : false, (24575 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? viewState2.preDraw : false));
                }
                return Unit.INSTANCE;
        }
    }
}
