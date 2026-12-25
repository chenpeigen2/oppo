package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.unit.IntRect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;

    public /* synthetic */ AndroidMenu_androidKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        MutableState mutableState = this.f$0;
        IntRect intRect = (IntRect) obj;
        IntRect intRect2 = (IntRect) obj2;
        switch (i) {
            case 0:
                mutableState.setValue(TransformOrigin.m3179boximpl(MenuKt.calculateTransformOrigin(intRect, intRect2)));
                break;
            default:
                mutableState.setValue(TransformOrigin.m3179boximpl(MenuKt.calculateTransformOrigin(intRect, intRect2)));
                break;
        }
        return Unit.INSTANCE;
    }
}
