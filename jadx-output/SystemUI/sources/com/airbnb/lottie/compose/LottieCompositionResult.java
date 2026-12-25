package com.airbnb.lottie.compose;

import androidx.compose.runtime.State;
import com.airbnb.lottie.LottieComposition;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LottieCompositionResult extends State {
    Object await(Continuation continuation);

    Throwable getError();

    @Override // androidx.compose.runtime.State
    LottieComposition getValue();

    @Override // androidx.compose.runtime.State
    /* synthetic */ Object getValue();
}
