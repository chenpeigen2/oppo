package androidx.compose.foundation;

import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ClickableKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Ref$BooleanRef f$1;

    public /* synthetic */ ClickableKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.$r8$classId) {
            case 0:
                IndirectPointerInputChange indirectPointerInputChange = (IndirectPointerInputChange) this.f$0;
                Ref$BooleanRef ref$BooleanRef = this.f$1;
                z = ref$BooleanRef.element || ((GestureConnection) obj).isInterested(indirectPointerInputChange);
                ref$BooleanRef.element = z;
                break;
            default:
                PointerInputChange pointerInputChange = (PointerInputChange) this.f$0;
                Ref$BooleanRef ref$BooleanRef2 = this.f$1;
                z = ref$BooleanRef2.element || ((GestureConnection) obj).isInterested(pointerInputChange);
                ref$BooleanRef2.element = z;
                break;
        }
        return Boolean.valueOf(!z);
    }
}
