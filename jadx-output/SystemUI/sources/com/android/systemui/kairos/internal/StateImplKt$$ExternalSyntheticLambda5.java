package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.NoValue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function8;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ Init f$0;
    public /* synthetic */ Init f$1;
    public /* synthetic */ Init f$2;
    public /* synthetic */ Init f$3;
    public /* synthetic */ Init f$4;
    public /* synthetic */ Init f$5;
    public /* synthetic */ Init f$6;
    public /* synthetic */ Function8 f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Init init = this.f$0;
        Init init2 = this.f$1;
        Init init3 = this.f$2;
        Init init4 = this.f$3;
        Init init5 = this.f$4;
        Init init6 = this.f$5;
        Init init7 = this.f$6;
        Function8 function8 = this.f$7;
        EvalScope evalScope = (EvalScope) obj;
        Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
        Object pushEvent = ArrayMapK.m5837containsKeyimpl(0, objArrM5846unboximpl) ? ((PullNode) ArrayMapK.m5841getValueimpl(0, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init.connect(evalScope), evalScope);
        Object obj3 = objArrM5846unboximpl[1];
        NoValue noValue = NoValue.INSTANCE;
        return function8.invoke(evalScope, pushEvent, obj3 != noValue ? ((PullNode) ArrayMapK.m5841getValueimpl(1, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init2.connect(evalScope), evalScope), objArrM5846unboximpl[2] != noValue ? ((PullNode) ArrayMapK.m5841getValueimpl(2, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init3.connect(evalScope), evalScope), objArrM5846unboximpl[3] != noValue ? ((PullNode) ArrayMapK.m5841getValueimpl(3, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init4.connect(evalScope), evalScope), objArrM5846unboximpl[4] != noValue ? ((PullNode) ArrayMapK.m5841getValueimpl(4, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init5.connect(evalScope), evalScope), objArrM5846unboximpl[5] != noValue ? ((PullNode) ArrayMapK.m5841getValueimpl(5, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init6.connect(evalScope), evalScope), objArrM5846unboximpl[6] != noValue ? ((PullNode) ArrayMapK.m5841getValueimpl(6, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init7.connect(evalScope), evalScope));
    }
}
