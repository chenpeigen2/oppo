package com.oplus.systemui.keyguard.watcher;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKgdImmersiveController$prefetchDesktopWallpaperBitmap$3$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ int f$0;
    public /* synthetic */ OplusKgdImmersiveController f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0 != this.f$1.desktopWallpaperCaptureEpoch);
    }
}
