package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CombineKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;
    public /* synthetic */ Function4 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData nameData = this.f$0;
        State state = this.f$1;
        State state2 = this.f$2;
        State state3 = this.f$3;
        Function4 function4 = this.f$4;
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos = state.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos2 = state2.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos3 = state3.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        CombineKt$$ExternalSyntheticLambda11 combineKt$$ExternalSyntheticLambda11 = new CombineKt$$ExternalSyntheticLambda11();
        combineKt$$ExternalSyntheticLambda11.f$0 = function4;
        VarHandle.storeStoreFence();
        return StateImplKt.zipStates(nameData, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos2, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos3, combineKt$$ExternalSyntheticLambda11);
    }
}
