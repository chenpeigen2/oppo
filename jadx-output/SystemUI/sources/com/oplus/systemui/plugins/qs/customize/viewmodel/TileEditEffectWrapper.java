package com.oplus.systemui.plugins.qs.customize.viewmodel;

import com.oplusos.systemui.common.viewmodel.IUiEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileEditEffectWrapper implements IUiEffect {
    private final TileEditEffect effect;
    private final IntentTarget target;

    public TileEditEffectWrapper(TileEditEffect tileEditEffect, IntentTarget intentTarget) {
        this.effect = tileEditEffect;
        this.target = intentTarget;
    }

    public final TileEditEffect getEffect() {
        return this.effect;
    }

    public final IntentTarget getTarget() {
        return this.target;
    }
}
