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
/* loaded from: classes8.dex */
final class OplusWallpaperAnimControllerImpl$onLockScreenWallpaperTypeChange$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $type;
    int label;
    final /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperAnimControllerImpl$onLockScreenWallpaperTypeChange$2(int i, OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, Continuation continuation) {
        super(2, continuation);
        this.$type = i;
        this.this$0 = oplusWallpaperAnimControllerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperAnimControllerImpl$onLockScreenWallpaperTypeChange$2(this.$type, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperAnimControllerImpl$onLockScreenWallpaperTypeChange$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int i = this.$type;
        if (i == 0) {
            this.this$0.getLockScreenWallpaperAnimController().reObtainLockScreenWallpaper("local_change", true);
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
            if (oplusWallpaperAnimControllerImpl.isLiveWallpaperShownForLockscreen) {
                OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(oplusWallpaperAnimControllerImpl.getLockScreenWallpaperAnimController(), 1.0f, "local_change(live)", false, false, 60);
            } else {
                OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(oplusWallpaperAnimControllerImpl.getLockScreenWallpaperAnimController(), 1.1f, "local_change", false, false, 60);
            }
        } else if (i == 1 || i == 2 || i == 11) {
            this.this$0.getLockScreenWallpaperAnimController().reObtainLockScreenWallpaper("pictorial_or_engine_change", true);
            OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(this.this$0.getLockScreenWallpaperAnimController(), 1.0f, "pictorial_or_engine_change", false, true, 44);
        }
        return Unit.INSTANCE;
    }
}
