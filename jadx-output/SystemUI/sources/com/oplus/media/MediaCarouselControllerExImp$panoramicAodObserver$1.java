package com.oplus.media;

import com.oplus.systemui.notification.aod.OplusPanoramicAodRepository;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaCarouselControllerExImp$panoramicAodObserver$1 implements OplusPanoramicAodRepository.PanoramicAodProgressChangeListener {
    public /* synthetic */ MediaCarouselControllerExImp this$0;

    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onPanoramicAodStateChanged(boolean z, boolean z2) {
        MediaCarouselControllerExImp mediaCarouselControllerExImp = this.this$0;
        mediaCarouselControllerExImp.handle.removeCallbacks(mediaCarouselControllerExImp.updateRunnable);
        boolean z3 = false;
        mediaCarouselControllerExImp.panoramicAodState = z && z2;
        if (!z2) {
            mediaCarouselControllerExImp.handle.postDelayed(mediaCarouselControllerExImp.updateRunnable, 200L);
            return;
        }
        Function1 function1 = mediaCarouselControllerExImp.updatePanoramicAodState;
        if (function1 != null) {
            if (z && z2) {
                z3 = true;
            }
            function1.invoke(Boolean.valueOf(z3));
        }
    }

    @Override // com.oplus.systemui.notification.aod.OplusPanoramicAodRepository.PanoramicAodProgressChangeListener
    public final void onProgressChanged(float f) {
    }
}
