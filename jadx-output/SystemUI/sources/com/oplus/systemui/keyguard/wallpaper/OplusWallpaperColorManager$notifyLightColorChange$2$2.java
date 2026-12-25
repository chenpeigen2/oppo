package com.oplus.systemui.keyguard.wallpaper;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWallpaperColorManager$notifyLightColorChange$2$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isLight;
    final /* synthetic */ OplusWallpaperColorManagerCallback $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperColorManager$notifyLightColorChange$2$2(OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$this_run = oplusWallpaperColorManagerCallback;
        this.$isLight = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperColorManager$notifyLightColorChange$2$2(this.$this_run, this.$isLight, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperColorManager$notifyLightColorChange$2$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback = this.$this_run;
        boolean z = this.$isLight;
        OplusWallpaperColorManager.INSTANCE.getClass();
        oplusWallpaperColorManagerCallback.onColorChanged(z ? -16777216 : -1, z);
        return Unit.INSTANCE;
    }
}
