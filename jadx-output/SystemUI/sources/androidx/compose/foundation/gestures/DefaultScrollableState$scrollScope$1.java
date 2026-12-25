package androidx.compose.foundation.gestures;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultScrollableState$scrollScope$1 implements ScrollScope {
    public /* synthetic */ DefaultScrollableState this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        DefaultScrollableState defaultScrollableState = this.this$0;
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        float fFloatValue = ((Number) defaultScrollableState.getOnDelta().invoke(Float.valueOf(f))).floatValue();
        defaultScrollableState.isLastScrollForwardState.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        defaultScrollableState.isLastScrollBackwardState.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
