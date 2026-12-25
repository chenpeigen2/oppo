package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsViewModelKairos$commonViewModel$1 implements KairosActivatableFactory {
    public /* synthetic */ MobileIconInteractorKairos $iconInteractor;
    public /* synthetic */ int $subId;
    public /* synthetic */ MobileIconsViewModelKairos this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        int i = this.$subId;
        MobileIconInteractorKairos mobileIconInteractorKairos = this.$iconInteractor;
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.this$0;
        return new MobileIconViewModelKairos(i, mobileIconInteractorKairos, mobileIconsViewModelKairos.airplaneModeInteractor, mobileIconsViewModelKairos.constants);
    }
}
