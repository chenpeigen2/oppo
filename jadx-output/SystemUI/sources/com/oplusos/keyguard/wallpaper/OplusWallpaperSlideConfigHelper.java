package com.oplusos.keyguard.wallpaper;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusWallpaperSlideConfigHelper {
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new OplusWallpaperSlideConfigHelper$$ExternalSyntheticLambda0());
    public double customAngleInRadians;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final OplusWallpaperSlideConfigHelper getInstance() {
            return (OplusWallpaperSlideConfigHelper) OplusWallpaperSlideConfigHelper.instance$delegate.getValue();
        }
    }

    public static final OplusWallpaperSlideConfigHelper getInstance() {
        return Companion.getInstance();
    }

    public final double getCustomAngleInRadians() {
        return this.customAngleInRadians;
    }
}
