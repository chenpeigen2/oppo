package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScrollingLogic$nestedScrollScope$1 {
    public /* synthetic */ ScrollingLogic this$0;

    /* renamed from: scrollByWithOverscroll-OzD1aCk, reason: not valid java name */
    public final long m328scrollByWithOverscrollOzD1aCk(int i, long j) {
        ScrollingLogic scrollingLogic = this.this$0;
        scrollingLogic.latestScrollSource = i;
        OverscrollEffect overscrollEffect = scrollingLogic.overscrollEffect;
        return (overscrollEffect == null || !scrollingLogic.getShouldDispatchOverscroll()) ? scrollingLogic.m321performScroll3eAAhYA(scrollingLogic.outerStateScope, j, i) : overscrollEffect.mo123applyToScrollRhakbz0(j, scrollingLogic.latestScrollSource, scrollingLogic.performScrollForOverscroll);
    }
}
