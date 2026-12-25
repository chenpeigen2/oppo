package com.oplus.systemui.plugins.qs.customize.viewmodel;

import com.oplusos.systemui.common.viewmodel.IUiIntent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileEditIntentWrapper implements IUiIntent {
    private final TileEditIntent intent;
    private final IntentTarget target;

    public TileEditIntentWrapper(TileEditIntent tileEditIntent, IntentTarget intentTarget) {
        this.intent = tileEditIntent;
        this.target = intentTarget;
    }

    public final TileEditIntent getIntent() {
        return this.intent;
    }

    public final IntentTarget getTarget() {
        return this.target;
    }
}
