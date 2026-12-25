package com.android.compose.nestedscroll;

import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ScrollController {
    void onCancel();

    /* renamed from: onScroll-CXx0G_w, reason: not valid java name */
    float mo4977onScrollCXx0G_w(float f);

    Object onStop(OnStopScope onStopScope, float f, Continuation continuation);
}
