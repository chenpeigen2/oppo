package com.android.systemui.kairos;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LocalNetwork$activateSpec$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ CoalescingMutableEvents f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        CoalescingMutableEvents coalescingMutableEvents = this.f$1;
        T t = ref$ObjectRef.element;
        (t == 0 ? null : (DisposableHandle) t).dispose();
        Unit unit = Unit.INSTANCE;
        coalescingMutableEvents.emit(unit);
        return unit;
    }
}
