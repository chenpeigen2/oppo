package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;
    public /* synthetic */ MobileIconInteractorKairosImpl f$1;

    public /* synthetic */ MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                State state = this.f$0;
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$1;
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda19 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19(1);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda19.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, TaggingKt.nameTag(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda19), state, mobileIconInteractorKairosImpl.getTableLogBuffer(), "icon");
                break;
            case 1:
                State state2 = this.f$0;
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl2 = this.f$1;
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda192 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19(0);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda192.f$0 = mobileIconInteractorKairosImpl2;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logDiffsForTable((BuildScope) obj, TaggingKt.nameTag(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda192), state2, mobileIconInteractorKairosImpl2.getTableLogBuffer(), "");
                break;
            default:
                State state3 = this.f$0;
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl3 = this.f$1;
                BuildScope buildScope = (BuildScope) obj;
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda193 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda19(2);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda193.f$0 = mobileIconInteractorKairosImpl3;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda193), state3, mobileIconInteractorKairosImpl3.getTableLogBuffer(), "icon", "isDataConnected");
                break;
        }
        return Unit.INSTANCE;
    }
}
