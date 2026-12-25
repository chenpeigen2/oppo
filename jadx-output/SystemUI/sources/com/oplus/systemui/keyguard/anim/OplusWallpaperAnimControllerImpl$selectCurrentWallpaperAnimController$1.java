package com.oplus.systemui.keyguard.anim;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusWallpaperAnimControllerImpl$selectCurrentWallpaperAnimController$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperAnimControllerImpl$selectCurrentWallpaperAnimController$1(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = oplusWallpaperAnimControllerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OplusWallpaperAnimControllerImpl.access$selectCurrentWallpaperAnimController(this.this$0, this);
    }
}
