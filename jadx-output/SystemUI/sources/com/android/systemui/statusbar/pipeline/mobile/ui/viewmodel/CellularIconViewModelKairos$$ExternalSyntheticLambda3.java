package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CellularIconViewModelKairos$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CellularIconViewModelKairos f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CellularIconViewModelKairos$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                CellularIconViewModelKairos cellularIconViewModelKairos = this.f$0;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("CellularIconViewModelKairos(subId=" + cellularIconViewModelKairos.getSubscriptionId() + ").showNetworkTypeIcon"), (State) this.f$1, cellularIconViewModelKairos.getIconInteractor().getTableLogBuffer(), "", "showNetworkTypeIcon");
                return Unit.INSTANCE;
            case 1:
                State state = (State) this.f$1;
                CellularIconViewModelKairos cellularIconViewModelKairos2 = this.f$0;
                CellularIconViewModelKairos$$ExternalSyntheticLambda10 cellularIconViewModelKairos$$ExternalSyntheticLambda10 = new CellularIconViewModelKairos$$ExternalSyntheticLambda10(0);
                cellularIconViewModelKairos$$ExternalSyntheticLambda10.f$0 = cellularIconViewModelKairos2;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag(cellularIconViewModelKairos$$ExternalSyntheticLambda10), state, cellularIconViewModelKairos2.getIconInteractor().getTableLogBuffer(), "", "roaming");
                return Unit.INSTANCE;
            default:
                AirplaneModeInteractor airplaneModeInteractor = (AirplaneModeInteractor) this.f$1;
                CellularIconViewModelKairos cellularIconViewModelKairos3 = this.f$0;
                BuildScope buildScope = (BuildScope) obj;
                StateFlow stateFlowIsAirplaneMode = airplaneModeInteractor.isAirplaneMode();
                CellularIconViewModelKairos$$ExternalSyntheticLambda10 cellularIconViewModelKairos$$ExternalSyntheticLambda102 = new CellularIconViewModelKairos$$ExternalSyntheticLambda10(1);
                cellularIconViewModelKairos$$ExternalSyntheticLambda102.f$0 = cellularIconViewModelKairos3;
                VarHandle.storeStoreFence();
                State stateCombine = CombineKt.combine(buildScope.toState(stateFlowIsAirplaneMode, TaggingKt.nameTag(cellularIconViewModelKairos$$ExternalSyntheticLambda102)), cellularIconViewModelKairos3.getIconInteractor().isAllowedDuringAirplaneMode(), cellularIconViewModelKairos3.getIconInteractor().isForceHidden(), new CellularIconViewModelKairos$$ExternalSyntheticLambda12());
                CellularIconViewModelKairos$$ExternalSyntheticLambda10 cellularIconViewModelKairos$$ExternalSyntheticLambda103 = new CellularIconViewModelKairos$$ExternalSyntheticLambda10(2);
                cellularIconViewModelKairos$$ExternalSyntheticLambda103.f$0 = cellularIconViewModelKairos3;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag(cellularIconViewModelKairos$$ExternalSyntheticLambda103), stateCombine, cellularIconViewModelKairos3.getIconInteractor().getTableLogBuffer(), "", "visible");
                return stateCombine;
        }
    }
}
