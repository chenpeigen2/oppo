package com.android.systemui.qs.tiles.dialog;

import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDetailsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ InternetDetailsViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InternetDetailsViewModel internetDetailsViewModel = this.f$0;
        return internetDetailsViewModel.contentManagerFactory.create(((AccessPointControllerImpl) internetDetailsViewModel.accessPointController).canConfigMobileData(), ((AccessPointControllerImpl) internetDetailsViewModel.accessPointController).canConfigWifi(), false);
    }
}
