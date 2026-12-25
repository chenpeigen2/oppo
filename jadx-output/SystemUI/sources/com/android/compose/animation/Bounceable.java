package com.android.compose.animation;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface Bounceable {
    default Object animateExpansion(Continuation continuation) {
        return Unit.INSTANCE;
    }

    default Object animateToRest(Continuation continuation) {
        return Unit.INSTANCE;
    }

    /* renamed from: getBounce-D9Ej5fM, reason: not valid java name */
    float mo4845getBounceD9Ej5fM();
}
