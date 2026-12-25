package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalInit extends Incremental {
    private final Init init;

    public IncrementalInit(Init init) {
        this.init = init;
    }

    @Override // com.android.systemui.kairos.Incremental, com.android.systemui.kairos.State
    public Init getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.init;
    }
}
