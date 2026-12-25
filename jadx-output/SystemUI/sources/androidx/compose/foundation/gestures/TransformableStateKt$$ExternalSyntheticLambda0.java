package androidx.compose.foundation.gestures;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TransformableStateKt$$ExternalSyntheticLambda0 implements Function4 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.$r8$classId;
        Object obj5 = this.f$0;
        switch (i) {
            case 0:
                Float f = (Float) obj2;
                f.floatValue();
                Float f2 = (Float) obj4;
                f2.floatValue();
                ((Function3) obj5).invoke(f, (Offset) obj3, f2);
                break;
            case 1:
                Float f3 = (Float) obj2;
                f3.floatValue();
                Float f4 = (Float) obj4;
                f4.floatValue();
                ((Function3) obj5).invoke(f3, (Offset) obj3, f4);
                break;
            default:
                Float f5 = (Float) obj2;
                f5.floatValue();
                Float f6 = (Float) obj4;
                f6.floatValue();
                ((Function4) ((State) obj5).getValue()).invoke((Offset) obj, f5, (Offset) obj3, f6);
                break;
        }
        return Unit.INSTANCE;
    }
}
