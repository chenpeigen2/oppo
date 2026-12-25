package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.nestedscroll.NestedScrollSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrollingLogic$doFlingAnimation$2$reverseScope$1 implements ScrollScope {
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 $nestedScrollScope;
    public /* synthetic */ ScrollingLogic this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        ScrollingLogic scrollingLogic = this.this$0;
        if (Math.abs(f) != 0.0f && !((Boolean) scrollingLogic.isScrollableNodeAttached.invoke()).booleanValue()) {
            throw new FlingCancellationException();
        }
        return scrollingLogic.reverseIfNeeded(scrollingLogic.m324toFloatk4lQ0M(this.$nestedScrollScope.m328scrollByWithOverscrollOzD1aCk(NestedScrollSource.Companion.m3728getSideEffectWNlRxjI(), scrollingLogic.m322reverseIfNeededMKHz9U(scrollingLogic.m325toOffsettuRUvjQ(f)))));
    }
}
