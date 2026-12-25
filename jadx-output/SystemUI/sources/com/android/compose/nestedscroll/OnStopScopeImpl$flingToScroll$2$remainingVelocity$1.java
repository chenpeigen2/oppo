package com.android.compose.nestedscroll;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OnStopScopeImpl$flingToScroll$2$remainingVelocity$1 implements ScrollScope {
    public /* synthetic */ OnStopScopeImpl this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        ScrollController scrollController = this.this$0.controller;
        NestedScrollSource.Companion.m3728getSideEffectWNlRxjI();
        return scrollController.mo4977onScrollCXx0G_w(f);
    }
}
