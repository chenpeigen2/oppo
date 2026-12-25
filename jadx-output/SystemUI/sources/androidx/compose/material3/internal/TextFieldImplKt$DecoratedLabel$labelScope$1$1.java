package androidx.compose.material3.internal;

import androidx.compose.material3.TextFieldLabelScope;
import androidx.compose.runtime.State;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldImplKt$DecoratedLabel$labelScope$1$1 implements TextFieldLabelScope {
    public /* synthetic */ State $labelProgress;

    @Override // androidx.compose.material3.TextFieldLabelScope
    public float getLabelMinimizedProgress() {
        State state = this.$labelProgress;
        if (state != null) {
            return ((Number) state.getValue()).floatValue();
        }
        return 1.0f;
    }
}
