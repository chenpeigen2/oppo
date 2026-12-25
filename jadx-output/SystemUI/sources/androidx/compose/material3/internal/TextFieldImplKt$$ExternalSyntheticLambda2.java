package androidx.compose.material3.internal;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        State state = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(state != null ? ((Number) state.getValue()).floatValue() : 0.0f);
            case 1:
                return Boolean.valueOf((state != null ? ((Number) state.getValue()).floatValue() : 0.0f) > 0.0f);
            case 2:
                return Float.valueOf(state != null ? ((Number) state.getValue()).floatValue() : 1.0f);
            case 3:
                return Float.valueOf(state != null ? ((Number) state.getValue()).floatValue() : 0.0f);
            default:
                return Boolean.valueOf((state != null ? ((Number) state.getValue()).floatValue() : 0.0f) > 0.0f);
        }
    }
}
