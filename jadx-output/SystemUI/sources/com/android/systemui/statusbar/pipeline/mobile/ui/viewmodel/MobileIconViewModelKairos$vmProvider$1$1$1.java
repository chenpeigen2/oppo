package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.kairos.BuildScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconViewModelKairos$vmProvider$1$1$1 implements KairosActivatableFactory {
    public /* synthetic */ MobileIconViewModelKairos this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        MobileIconViewModelKairos mobileIconViewModelKairos = this.this$0;
        return new CellularIconViewModelKairos(mobileIconViewModelKairos.getSubscriptionId(), mobileIconViewModelKairos.getIconInteractor(), mobileIconViewModelKairos.airplaneModeInteractor, mobileIconViewModelKairos.constants);
    }
}
