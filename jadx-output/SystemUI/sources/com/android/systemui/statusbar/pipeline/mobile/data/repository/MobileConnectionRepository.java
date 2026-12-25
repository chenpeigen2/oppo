package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.telephony.CellSignalStrength;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MobileConnectionRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    StateFlow getAllowNetworkSliceIndicator();

    StateFlow getCarrierId();

    StateFlow getCarrierName();

    StateFlow getCarrierNetworkChangeActive();

    StateFlow getCdmaLevel();

    StateFlow getCdmaRoaming();

    StateFlow getDataActivityDirection();

    StateFlow getDataConnectionState();

    StateFlow getDataEnabled();

    default StateFlow getDisplayInfoNetworkType() {
        return StateFlowKt.MutableStateFlow(0);
    }

    StateFlow getHasPrioritizedNetworkCapabilities();

    StateFlow getInflateSignalStrength();

    StateFlow getNetworkName();

    StateFlow getNumberOfLevels();

    StateFlow getOperatorAlphaShort();

    StateFlow getPrimaryLevel();

    StateFlow getResolvedNetworkType();

    StateFlow getSatelliteLevel();

    int getSubId();

    TableLogBuffer getTableLogBuffer();

    StateFlow isAllowedDuringAirplaneMode();

    StateFlow isEmergencyOnly();

    StateFlow isGsm();

    Object isInEcmMode(Continuation continuation);

    StateFlow isInService();

    StateFlow isNonTerrestrial();

    StateFlow isRoaming();

    default StateFlow isSoftSimCard() {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    void setDataEnabled(boolean z);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DEFAULT_NUM_LEVELS = CellSignalStrength.getNumSignalStrengthLevels();

        public final StateFlow createNumberOfLevelsFlow(CoroutineScope coroutineScope, Flow flow, int i) {
            MobileConnectionRepository$Companion$createNumberOfLevelsFlow$$inlined$map$1 mobileConnectionRepository$Companion$createNumberOfLevelsFlow$$inlined$map$1 = new MobileConnectionRepository$Companion$createNumberOfLevelsFlow$$inlined$map$1();
            mobileConnectionRepository$Companion$createNumberOfLevelsFlow$$inlined$map$1.$this_unsafeTransform$inlined = flow;
            mobileConnectionRepository$Companion$createNumberOfLevelsFlow$$inlined$map$1.$default$inlined = i;
            VarHandle.storeStoreFence();
            return FlowKt.stateIn(mobileConnectionRepository$Companion$createNumberOfLevelsFlow$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Integer.valueOf(i));
        }

        public final State createNumberOfLevelsState(State state, State state2) {
            return CombineKt.combine(state2, state, new MobileConnectionRepository$Companion$$ExternalSyntheticLambda0());
        }

        public final int getDEFAULT_NUM_LEVELS() {
            return DEFAULT_NUM_LEVELS;
        }

        public final StateFlow createNumberOfLevelsFlow(CoroutineScope coroutineScope, Flow flow, StateFlow stateFlow) {
            return FlowKt.stateIn(FlowKt.combine(stateFlow, flow, new MobileConnectionRepository$Companion$createNumberOfLevelsFlow$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), stateFlow.getValue());
        }
    }
}
