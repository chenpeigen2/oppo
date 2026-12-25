package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ElementScope<ContentScope> {
    <T> AnimatedState animateElementValueAsState(T t, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i);

    void content(Function3 function3, Composer composer, int i);
}
