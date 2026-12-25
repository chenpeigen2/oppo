package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ Function2 f$2;

    public /* synthetic */ StateKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NameData nameData = this.f$0;
                State state = this.f$1;
                Function2 function2 = this.f$2;
                StateKt$$ExternalSyntheticLambda1 stateKt$$ExternalSyntheticLambda1 = new StateKt$$ExternalSyntheticLambda1(1);
                stateKt$$ExternalSyntheticLambda1.f$0 = state;
                VarHandle.storeStoreFence();
                StateKt$$ExternalSyntheticLambda8 stateKt$$ExternalSyntheticLambda8 = new StateKt$$ExternalSyntheticLambda8(2);
                stateKt$$ExternalSyntheticLambda8.f$0 = function2;
                VarHandle.storeStoreFence();
                return StateImplKt.mapStateImpl(stateKt$$ExternalSyntheticLambda1, nameData, stateKt$$ExternalSyntheticLambda8);
            case 1:
                NameData nameData2 = this.f$0;
                State state2 = this.f$1;
                Function2 function22 = this.f$2;
                StateKt$$ExternalSyntheticLambda1 stateKt$$ExternalSyntheticLambda12 = new StateKt$$ExternalSyntheticLambda1(2);
                stateKt$$ExternalSyntheticLambda12.f$0 = state2;
                VarHandle.storeStoreFence();
                StateKt$$ExternalSyntheticLambda8 stateKt$$ExternalSyntheticLambda82 = new StateKt$$ExternalSyntheticLambda8(1);
                stateKt$$ExternalSyntheticLambda82.f$0 = function22;
                VarHandle.storeStoreFence();
                return StateImplKt.flatMapStateImpl(stateKt$$ExternalSyntheticLambda12, nameData2, stateKt$$ExternalSyntheticLambda82);
            default:
                State state3 = this.f$1;
                NameData nameData3 = this.f$0;
                Function2 function23 = this.f$2;
                Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos = state3.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
                StateKt$$ExternalSyntheticLambda8 stateKt$$ExternalSyntheticLambda83 = new StateKt$$ExternalSyntheticLambda8(0);
                stateKt$$ExternalSyntheticLambda83.f$0 = function23;
                VarHandle.storeStoreFence();
                return StateImplKt.mapStateImplCheap(init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos, nameData3, stateKt$$ExternalSyntheticLambda83);
        }
    }
}
