package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.State;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface AnimatedState extends State {
    @Override // androidx.compose.runtime.State
    Object getValue();

    State unsafeCompositionState(Object obj, Composer composer, int i);
}
