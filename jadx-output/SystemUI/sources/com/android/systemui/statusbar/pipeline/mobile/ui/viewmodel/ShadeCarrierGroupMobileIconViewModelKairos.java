package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShadeCarrierGroupMobileIconViewModelKairos extends LocationBasedMobileViewModelKairos {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final MobileIconInteractorKairos interactor;
    private final State isVisible;

    public ShadeCarrierGroupMobileIconViewModelKairos(MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon, MobileIconInteractorKairos mobileIconInteractorKairos) {
        super(mobileIconViewModelKairosCommon, StatusBarLocation.SHADE_CARRIER_GROUP, null);
        this.interactor = mobileIconInteractorKairos;
        this.isVisible = CombineKt.combine(super.isVisible(), mobileIconInteractorKairos.isSingleCarrier(), new ShadeCarrierGroupMobileIconViewModelKairos$$ExternalSyntheticLambda0());
    }

    public final State getCarrierName() {
        return this.interactor.getCarrierName();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModelKairos, com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairosCommon
    public State isVisible() {
        return this.isVisible;
    }
}
