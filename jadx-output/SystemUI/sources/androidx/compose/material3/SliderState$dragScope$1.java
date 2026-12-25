package androidx.compose.material3;

import androidx.compose.foundation.gestures.DragScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderState$dragScope$1 implements DragScope {
    public /* synthetic */ SliderState this$0;

    @Override // androidx.compose.foundation.gestures.DragScope
    public final void dragBy(float f) {
        this.this$0.dispatchRawDelta(f);
    }
}
