package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CombineKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ NameData f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;
    public /* synthetic */ State f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ State f$6;
    public /* synthetic */ Function7 f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData nameData = this.f$0;
        State state = this.f$1;
        State state2 = this.f$2;
        State state3 = this.f$3;
        State state4 = this.f$4;
        State state5 = this.f$5;
        State state6 = this.f$6;
        Function7 function7 = this.f$7;
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos = state.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos2 = state2.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos3 = state3.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos4 = state4.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos5 = state5.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        Init init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos6 = state6.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos();
        CombineKt$$ExternalSyntheticLambda14 combineKt$$ExternalSyntheticLambda14 = new CombineKt$$ExternalSyntheticLambda14();
        combineKt$$ExternalSyntheticLambda14.f$0 = function7;
        VarHandle.storeStoreFence();
        return StateImplKt.zipStates(nameData, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos2, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos3, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos4, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos5, init$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos6, combineKt$$ExternalSyntheticLambda14);
    }
}
