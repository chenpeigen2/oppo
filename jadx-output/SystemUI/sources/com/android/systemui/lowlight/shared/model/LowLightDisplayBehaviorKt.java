package com.android.systemui.lowlight.shared.model;

import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LowLightDisplayBehaviorKt {
    public static final boolean allowedInScreenState(LowLightDisplayBehavior lowLightDisplayBehavior, ScreenState screenState) {
        int iOrdinal = screenState.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return lowLightDisplayBehavior == LowLightDisplayBehavior.NO_DREAM;
        }
        if (iOrdinal == 2) {
            return false;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }
}
