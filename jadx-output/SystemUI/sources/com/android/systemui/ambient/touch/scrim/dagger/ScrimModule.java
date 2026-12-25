package com.android.systemui.ambient.touch.scrim.dagger;

import com.android.systemui.ambient.touch.scrim.BouncerScrimController;
import com.android.systemui.ambient.touch.scrim.BouncerlessScrimController;
import com.android.systemui.ambient.touch.scrim.ScrimController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScrimModule {
    static ScrimController providesBouncerScrimController(BouncerScrimController bouncerScrimController) {
        return bouncerScrimController;
    }

    static ScrimController providesBouncerlessScrimController(BouncerlessScrimController bouncerlessScrimController) {
        return bouncerlessScrimController;
    }
}
