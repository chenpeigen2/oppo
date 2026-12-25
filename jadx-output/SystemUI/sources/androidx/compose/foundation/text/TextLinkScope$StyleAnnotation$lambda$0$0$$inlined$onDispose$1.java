package androidx.compose.foundation.text;

import androidx.compose.runtime.DisposableEffectResult;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextLinkScope$StyleAnnotation$lambda$0$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Function1 $block$inlined;
    public /* synthetic */ TextLinkScope this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.this$0.annotators.remove(this.$block$inlined);
    }
}
