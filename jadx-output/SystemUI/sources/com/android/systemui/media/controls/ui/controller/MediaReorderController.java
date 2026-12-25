package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaReorderController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaReorderCtrl";
    public Function0 isCarouselCurrentlyVisible;
    public Function0 reorderCallback;
    private final VisualStabilityProvider visualStabilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaReorderController(VisualStabilityProvider visualStabilityProvider) {
        this.visualStabilityProvider = visualStabilityProvider;
    }

    public final Function0 isCarouselCurrentlyVisible$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        Function0 function0 = this.isCarouselCurrentlyVisible;
        if (function0 != null) {
            return function0;
        }
        return null;
    }

    public final void setCallback(Function0 function0) {
        this.reorderCallback = function0;
    }

    public final void setCarouselCurrentlyVisible$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(Function0 function0) {
        this.isCarouselCurrentlyVisible = function0;
    }
}
