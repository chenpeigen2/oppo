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
final class OplusWallpaperAnimControllerImpl$screenOffEvent$4 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperAnimControllerImpl$screenOffEvent$4(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusWallpaperAnimControllerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperAnimControllerImpl$screenOffEvent$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperAnimControllerImpl$screenOffEvent$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getLockScreenWallpaperAnimController().reObtainLockScreenWallpaper("screen_off", true);
            OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController lockScreenWallpaperAnimController = this.this$0.getLockScreenWallpaperAnimController();
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = OplusWallpaperAnimControllerImpl.this;
            if (oplusWallpaperAnimControllerImpl.isScreenAnimDisable()) {
                lockScreenWallpaperAnimController.curScale = 1.1f;
                if (!oplusWallpaperAnimControllerImpl.isLiveWallpaperShownForLockscreen) {
                    OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(lockScreenWallpaperAnimController, 1.1f, "refresh_screen_off", false, true, 44);
                }
            } else if (lockScreenWallpaperAnimController.curScale == 1.1f) {
                lockScreenWallpaperAnimController.curScale = 1.0f;
                OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController.reScaleRemoteWallpaperSize$default(lockScreenWallpaperAnimController, 1.0f, "refresh_screen_off", false, true, 44);
            }
            OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl2 = this.this$0;
            this.label = 1;
            if (OplusWallpaperAnimControllerImpl.refreshCurrentWallpaperAnimController$default(oplusWallpaperAnimControllerImpl2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
