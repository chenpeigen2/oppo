package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State $this_switchEvents$inlined;

    public /* synthetic */ SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = (EvalScope) obj;
                return new SingletonMapK((EventsImpl) EventsKt.getInit((Events) MergeKt$$ExternalSyntheticOutline0.m((StateImpl) this.$this_switchEvents$inlined.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(evalScope), evalScope)).connect(evalScope));
            default:
                EvalScope evalScope2 = (EvalScope) obj;
                return new SingletonMapK((EventsImpl) EventsKt.getInit((Events) MergeKt$$ExternalSyntheticOutline0.m((StateImpl) this.$this_switchEvents$inlined.getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().connect(evalScope2), evalScope2)).connect(evalScope2));
        }
    }
}
