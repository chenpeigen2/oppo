package com.android.compose.animation.scene;

import com.android.mechanics.GestureContext;
import com.android.mechanics.spec.InputDirection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformationSpecImpl$defaultGestureContext$1$1 implements GestureContext {
    public /* synthetic */ SwipeDirection $intrinsicDirection;

    @Override // com.android.mechanics.GestureContext
    public InputDirection getDirection() {
        int iOrdinal = this.$intrinsicDirection.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            if (iOrdinal != 5) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return null;
                            }
                        }
                    }
                }
            }
            return InputDirection.Max;
        }
        return InputDirection.Min;
    }

    @Override // com.android.mechanics.GestureContext
    public float getDragOffset() {
        return 0.0f;
    }
}
