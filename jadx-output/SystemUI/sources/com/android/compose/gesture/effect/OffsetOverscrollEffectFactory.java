package com.android.compose.gesture.effect;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OffsetOverscrollEffectFactory implements OverscrollFactory {
    private final CoroutineScope animationScope;
    private final AnimationSpec animationSpec;

    public OffsetOverscrollEffectFactory(CoroutineScope coroutineScope, AnimationSpec animationSpec) {
        this.animationScope = coroutineScope;
        this.animationSpec = animationSpec;
    }

    public final OffsetOverscrollEffectFactory copy(CoroutineScope coroutineScope, AnimationSpec animationSpec) {
        return new OffsetOverscrollEffectFactory(coroutineScope, animationSpec);
    }

    @Override // androidx.compose.foundation.OverscrollFactory
    public OverscrollEffect createOverscrollEffect() {
        return new OffsetOverscrollEffect(this.animationScope, this.animationSpec, OffsetOverscrollEffect.DefaultMaxDistance);
    }

    @Override // androidx.compose.foundation.OverscrollFactory
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OffsetOverscrollEffectFactory)) {
            return false;
        }
        OffsetOverscrollEffectFactory offsetOverscrollEffectFactory = (OffsetOverscrollEffectFactory) obj;
        return Intrinsics.areEqual(this.animationScope, offsetOverscrollEffectFactory.animationScope) && Intrinsics.areEqual(this.animationSpec, offsetOverscrollEffectFactory.animationSpec);
    }

    public final int hashCode() {
        return this.animationSpec.hashCode() + (this.animationScope.hashCode() * 31);
    }

    public String toString() {
        return "OffsetOverscrollEffectFactory(animationScope=" + this.animationScope + ", animationSpec=" + this.animationSpec + ")";
    }
}
