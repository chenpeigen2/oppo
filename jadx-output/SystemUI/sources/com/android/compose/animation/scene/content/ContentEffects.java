package com.android.compose.animation.scene.content;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollFactory;
import com.android.compose.animation.scene.effect.GestureEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContentEffects {
    private final GestureEffect gestureEffect;
    private final OverscrollEffect overscrollEffect;

    public ContentEffects(OverscrollFactory overscrollFactory) {
        OverscrollEffect overscrollEffectCreateOverscrollEffect = overscrollFactory.createOverscrollEffect();
        this.overscrollEffect = overscrollEffectCreateOverscrollEffect;
        this.gestureEffect = new GestureEffect(overscrollEffectCreateOverscrollEffect);
    }

    public final GestureEffect getGestureEffect() {
        return this.gestureEffect;
    }

    public final OverscrollEffect getOverscrollEffect() {
        return this.overscrollEffect;
    }
}
