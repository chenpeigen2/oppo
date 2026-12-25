package com.android.systemui.classifier;

import com.android.systemui.plugins.FalsingManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class BrightLineFalsingManager$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ FalsingManager.ProximityEvent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FalsingManager.ProximityEvent proximityEvent = this.f$0;
        boolean z = BrightLineFalsingManager.DEBUG;
        ((FalsingClassifier) obj).onProximityEvent(proximityEvent);
    }
}
