package androidx.compose.foundation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrollState$_scrollIndicatorState$1 implements ScrollIndicatorState {
    public /* synthetic */ ScrollState this$0;

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getContentSize() {
        return this.this$0.getContentSize$foundation();
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getScrollOffset() {
        return this.this$0.getValue();
    }

    @Override // androidx.compose.foundation.ScrollIndicatorState
    public int getViewportSize() {
        return this.this$0.getViewportSize();
    }
}
