package com.oplus.systemui.keyguard.wallpaper;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWallpaperColorManager$notifyLightColorChange$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OplusWallpaperColorManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperColorManager$notifyLightColorChange$1(OplusWallpaperColorManager oplusWallpaperColorManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = oplusWallpaperColorManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OplusWallpaperColorManager.access$notifyLightColorChange(this.this$0, null, null, null, this);
    }
}
