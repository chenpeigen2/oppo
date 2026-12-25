package androidx.compose.runtime;

import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MovableContentKt$movableContentOf$movableContent$1 implements Function3 {
    public /* synthetic */ Function2 $content;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Composer composer = (Composer) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-703201834, iIntValue, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:39)");
        }
        if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(this.$content, composer, 0)) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
