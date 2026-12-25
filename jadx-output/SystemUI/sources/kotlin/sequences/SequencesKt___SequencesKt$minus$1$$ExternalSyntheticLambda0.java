package kotlin.sequences;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SequencesKt___SequencesKt$minus$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        Object obj2 = this.f$1;
        boolean z = true;
        if (!ref$BooleanRef.element && Intrinsics.areEqual(obj, obj2)) {
            ref$BooleanRef.element = true;
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
