package com.oplus.systemui.media.seedling.utils;

import com.oplus.wrapper.os.SystemProperties;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FeatureOption {
    private static final String FEATURE_FLUID_CONFIG = "com.oplus.mediacontroller.fluidConfig";
    private static final String TAG = "FeatureOption";
    public static final FeatureOption INSTANCE = new FeatureOption();
    private static final Lazy fluidConfigFeature$delegate = LazyKt__LazyJVMKt.lazy(new FeatureOption$$ExternalSyntheticLambda0());
    public static boolean isMediaUMSEnabled = SystemProperties.getBoolean("persist.debug.mc.seedling", false);

    public final Pair<Boolean, Integer> getFluidConfigFeature() {
        return (Pair) fluidConfigFeature$delegate.getValue();
    }

    public final void setMediaUMSEnabled(boolean z) {
        isMediaUMSEnabled = z;
    }
}
