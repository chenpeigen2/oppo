package com.oplus.media;

import com.oplus.systemui.notification.aod.OplusPanoramicAodCoreStartable;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MediaCarouselControllerExImp$updateRunnable$1 implements Runnable {
    public /* synthetic */ MediaCarouselControllerExImp this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1 = this.this$0.updatePanoramicAodState;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(((OplusPanoramicAodCoreStartable) this.this$0.oplusPanoramicAodRepository).isPanoramicAod && this.this$0.oplusPanoramicAodRepository.getShouldUpdateUi()));
        }
    }
}
