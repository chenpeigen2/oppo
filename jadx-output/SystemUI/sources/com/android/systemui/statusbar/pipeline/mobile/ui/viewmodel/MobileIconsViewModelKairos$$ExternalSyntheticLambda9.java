package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.KairosActivatableKt;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ MobileIconsViewModelKairos f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MobileIconInteractorKairos f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.f$0;
        int i = this.f$1;
        MobileIconInteractorKairos mobileIconInteractorKairos = this.f$2;
        MobileIconsViewModelKairos$commonViewModel$1 mobileIconsViewModelKairos$commonViewModel$1 = new MobileIconsViewModelKairos$commonViewModel$1();
        mobileIconsViewModelKairos$commonViewModel$1.$subId = i;
        mobileIconsViewModelKairos$commonViewModel$1.$iconInteractor = mobileIconInteractorKairos;
        mobileIconsViewModelKairos$commonViewModel$1.this$0 = mobileIconsViewModelKairos;
        VarHandle.storeStoreFence();
        return (MobileIconViewModelKairos) KairosActivatableKt.activated((BuildScope) obj, mobileIconsViewModelKairos$commonViewModel$1);
    }
}
