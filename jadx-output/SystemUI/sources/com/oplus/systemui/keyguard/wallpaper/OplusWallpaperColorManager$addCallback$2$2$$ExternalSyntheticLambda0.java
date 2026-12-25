package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusWallpaperColorManager$addCallback$2$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OplusWallpaperColorManagerCallback f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback = this.f$0;
        Context context = this.f$1;
        Bitmap bitmap = (Bitmap) obj;
        OplusWallpaperColorManager oplusWallpaperColorManager = OplusWallpaperColorManager.INSTANCE;
        BuildersKt.launch$default(oplusWallpaperColorManager.getKgdIoScope(), null, null, new OplusWallpaperColorManager$addCallback$2$2$1$1(oplusWallpaperColorManagerCallback, bitmap, context, null), 3);
        OplusWallpaperColorManager.access$notifyWallpaperBitmapChange(oplusWallpaperColorManager, false, oplusWallpaperColorManagerCallback, bitmap);
        return Unit.INSTANCE;
    }
}
