package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Animatable f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Animatable animatable = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((Number) animatable.getValue()).floatValue() == 1.0f);
            default:
                return Boolean.valueOf(((Number) animatable.getValue()).floatValue() > 0.0f);
        }
    }
}
