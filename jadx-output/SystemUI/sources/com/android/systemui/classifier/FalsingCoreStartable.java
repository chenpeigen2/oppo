package com.android.systemui.classifier;

import com.android.systemui.CoreStartable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FalsingCoreStartable implements CoreStartable {
    private final FalsingCollector falsingCollector;

    public FalsingCoreStartable(FalsingCollector falsingCollector) {
        this.falsingCollector = falsingCollector;
    }

    public final FalsingCollector getFalsingCollector() {
        return this.falsingCollector;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.falsingCollector.init();
    }
}
