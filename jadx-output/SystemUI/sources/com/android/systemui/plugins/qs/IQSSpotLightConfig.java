package com.android.systemui.plugins.qs;

import android.graphics.Path;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface IQSSpotLightConfig {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static int getSpotLightType(IQSSpotLightConfig iQSSpotLightConfig) {
            return IQSSpotLightConfig.super.getSpotLightType();
        }

        @Deprecated
        public static boolean isViewSupportSpotLight(IQSSpotLightConfig iQSSpotLightConfig) {
            return IQSSpotLightConfig.super.isViewSupportSpotLight();
        }

        @Deprecated
        public static void updateSpotLightPath(IQSSpotLightConfig iQSSpotLightConfig, Path path, Object obj) {
            IQSSpotLightConfig.super.updateSpotLightPath(path, obj);
        }
    }

    default int getSpotLightType() {
        return -1;
    }

    default boolean isViewSupportSpotLight() {
        return true;
    }

    default void updateSpotLightPath(Path path, Object obj) {
    }
}
