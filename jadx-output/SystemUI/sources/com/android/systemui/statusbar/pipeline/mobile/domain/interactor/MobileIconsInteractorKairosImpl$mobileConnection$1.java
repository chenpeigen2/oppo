package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableFactory;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsInteractorKairosImpl$mobileConnection$1 implements KairosActivatableFactory {
    public /* synthetic */ MobileConnectionRepositoryKairos $repo;
    public /* synthetic */ MobileIconsInteractorKairosImpl this$0;

    @Override // com.android.systemui.KairosActivatableFactory
    public final KairosActivatable create(BuildScope buildScope) {
        MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl = this.this$0;
        return new MobileIconInteractorKairosImpl(mobileIconsInteractorKairosImpl.getActiveDataConnectionHasDataEnabled(), mobileIconsInteractorKairosImpl.getAlwaysShowDataRatIcon(), mobileIconsInteractorKairosImpl.getAlwaysUseCdmaLevel(), mobileIconsInteractorKairosImpl.isSingleCarrier(), mobileIconsInteractorKairosImpl.getMobileIsDefault(), mobileIconsInteractorKairosImpl.getDefaultMobileIconMapping(), mobileIconsInteractorKairosImpl.getDefaultMobileIconGroup(), mobileIconsInteractorKairosImpl.isDefaultConnectionFailed(), mobileIconsInteractorKairosImpl.isForceHidden(), this.$repo, mobileIconsInteractorKairosImpl.context, new MobileIconCarrierIdOverridesImpl());
    }
}
