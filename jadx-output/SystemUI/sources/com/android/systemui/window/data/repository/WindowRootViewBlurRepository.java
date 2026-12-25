package com.android.systemui.window.data.repository;

import java.util.function.Consumer;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WindowRootViewBlurRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String DISABLE_BLUR_PROPERTY = "persist.sysui.disableBlur";
    }

    Consumer<Integer> getBlurAppliedListener();

    MutableStateFlow getBlurRequestedByShade();

    MutableStateFlow getScaleRequestedByShade();

    MutableStateFlow getTrackingShadeMotion();

    StateFlow isBlurSupported();

    void setBlurAppliedListener(Consumer<Integer> consumer);
}
