package com.oplus.systemui.keyguard.anim;

import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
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
final class OplusWallpaperAnimControllerImpl$screenOffEvent$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperAnimControllerImpl$screenOffEvent$1(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusWallpaperAnimControllerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperAnimControllerImpl$screenOffEvent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperAnimControllerImpl$screenOffEvent$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
        OplusWallpaperAnimControllerImpl.Companion companion = OplusWallpaperAnimControllerImpl.Companion;
        oplusWallpaperAnimControllerImpl.refreshWppScaleSettingEnable();
        this.this$0.refreshCurScale();
        this.this$0.refreshWallpaperInfoWhenSettingDisable();
        return Unit.INSTANCE;
    }
}
