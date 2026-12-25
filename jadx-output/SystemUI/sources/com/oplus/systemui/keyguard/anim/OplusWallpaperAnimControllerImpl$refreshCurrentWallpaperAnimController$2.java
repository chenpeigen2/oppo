package com.oplus.systemui.keyguard.anim;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWallpaperAnimControllerImpl$refreshCurrentWallpaperAnimController$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isWallpaperChanged;
    int label;
    final /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperAnimControllerImpl$refreshCurrentWallpaperAnimController$2(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusWallpaperAnimControllerImpl;
        this.$isWallpaperChanged = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperAnimControllerImpl$refreshCurrentWallpaperAnimController$2(this.this$0, this.$isWallpaperChanged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperAnimControllerImpl$refreshCurrentWallpaperAnimController$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$refreshCurrentWallpaperAnimController$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
