package com.oplus.systemui.statusbar.notification.collection;

import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeListBuilderExImpl$panoramicAodObserver$1 implements OplusPanoramicAodRepository.PanoramicAodProgressChangeListener {
    public /* synthetic */ ShadeListBuilderExImpl this$0;

    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onPanoramicAodStateChanged(boolean z, boolean z2) {
        Consumer consumer = this.this$0.dndVisualEffectsInvalidateAction;
        if (consumer != null) {
            consumer.accept("onPanoramicAodStateChanged");
        }
    }

    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onProgressChanged(float f) {
    }
}
