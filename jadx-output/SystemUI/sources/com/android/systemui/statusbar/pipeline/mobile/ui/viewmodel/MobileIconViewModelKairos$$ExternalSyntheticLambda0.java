package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconViewModelKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconViewModelKairos f$0;

    public /* synthetic */ MobileIconViewModelKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileIconViewModelKairos mobileIconViewModelKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return buildScope.toState(mobileIconViewModelKairos.airplaneModeInteractor.isAirplaneMode(), TaggingKt.nameTag("MobileIconViewModelKairos.isAirplaneMode"));
            default:
                State stateIsNonTerrestrial = mobileIconViewModelKairos.getIconInteractor().isNonTerrestrial();
                NameTag nameTag = TaggingKt.nameTag("MobileIconViewModelKairos.vmProvider");
                MobileIconViewModelKairos$$ExternalSyntheticLambda12 mobileIconViewModelKairos$$ExternalSyntheticLambda12 = new MobileIconViewModelKairos$$ExternalSyntheticLambda12();
                mobileIconViewModelKairos$$ExternalSyntheticLambda12.f$0 = mobileIconViewModelKairos;
                VarHandle.storeStoreFence();
                return buildScope.mapLatestBuild(stateIsNonTerrestrial, nameTag, mobileIconViewModelKairos$$ExternalSyntheticLambda12);
        }
    }
}
