package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$1;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                State state = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(11);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31), state, demoMobileConnectionRepositoryKairos.getTableLogBuffer(), "", "isInService");
                break;
            case 1:
                State state2 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos2 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(12);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312.f$0 = demoMobileConnectionRepositoryKairos2;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312), state2, demoMobileConnectionRepositoryKairos2.getTableLogBuffer(), "");
                break;
            case 2:
                State state3 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos3 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(3);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313.f$0 = demoMobileConnectionRepositoryKairos3;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313), state3, demoMobileConnectionRepositoryKairos3.getTableLogBuffer(), "", "carrierNetworkChangeActive");
                break;
            case 3:
                State state4 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos4 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(14);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314.f$0 = demoMobileConnectionRepositoryKairos4;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda314), state4, demoMobileConnectionRepositoryKairos4.getTableLogBuffer(), "", "carrierId");
                break;
            case 4:
                State state5 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos5 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda315 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(15);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda315.f$0 = demoMobileConnectionRepositoryKairos5;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda315), state5, demoMobileConnectionRepositoryKairos5.getTableLogBuffer(), "", "roaming");
                break;
            case 5:
                State state6 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos6 = this.f$1;
                BuildScope buildScope = (BuildScope) obj;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda316 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(17);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda316.f$0 = demoMobileConnectionRepositoryKairos6;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logStringDiffsForTable(buildScope, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda316), state6, demoMobileConnectionRepositoryKairos6.getTableLogBuffer(), "", "operatorName");
                break;
            case 6:
                State state7 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos7 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda317 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(16);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda317.f$0 = demoMobileConnectionRepositoryKairos7;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda317), state7, demoMobileConnectionRepositoryKairos7.getTableLogBuffer(), "", "cdmaLevel");
                break;
            case 7:
                State state8 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos8 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda318 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(13);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda318.f$0 = demoMobileConnectionRepositoryKairos8;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda318), state8, demoMobileConnectionRepositoryKairos8.getTableLogBuffer(), "", "primaryLevel");
                break;
            case 8:
                State state9 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos9 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda319 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(7);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda319.f$0 = demoMobileConnectionRepositoryKairos9;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda319), state9, demoMobileConnectionRepositoryKairos9.getTableLogBuffer(), "", "satelliteLevel");
                break;
            default:
                State state10 = this.f$0;
                DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos10 = this.f$1;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3110 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(2);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3110.f$0 = demoMobileConnectionRepositoryKairos10;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3110), state10, demoMobileConnectionRepositoryKairos10.getTableLogBuffer(), "");
                break;
        }
        return Unit.INSTANCE;
    }
}
