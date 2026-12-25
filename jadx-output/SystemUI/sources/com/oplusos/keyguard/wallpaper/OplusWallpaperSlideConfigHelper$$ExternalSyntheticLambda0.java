package com.oplusos.keyguard.wallpaper;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusWallpaperSlideConfigHelper$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusWallpaperSlideConfigHelper oplusWallpaperSlideConfigHelper = new OplusWallpaperSlideConfigHelper();
        oplusWallpaperSlideConfigHelper.customAngleInRadians = Math.toRadians(30.0d);
        VarHandle.storeStoreFence();
        return oplusWallpaperSlideConfigHelper;
    }
}
