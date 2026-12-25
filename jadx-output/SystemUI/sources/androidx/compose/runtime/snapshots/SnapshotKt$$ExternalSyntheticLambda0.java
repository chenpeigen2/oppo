package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SnapshotKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = this.f$0;
                Function1 function12 = this.f$1;
                function1.invoke(obj);
                function12.invoke(obj);
                break;
            default:
                Function1 function13 = this.f$0;
                Function1 function14 = this.f$1;
                function13.invoke(obj);
                function14.invoke(obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
