package com.oplus.systemui.keyguard.anim;

import com.android.systemui.keyguard.anim.IOplusWallpaperAnimController;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1;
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
final class OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$registerLockScreenWallpaperScaleListener$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ IOplusWallpaperAnimController.WallpaperScaleListener $listener;
    int label;
    final /* synthetic */ OplusWallpaperAnimControllerImpl this$0;
    final /* synthetic */ OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$registerLockScreenWallpaperScaleListener$2(OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl, IOplusWallpaperAnimController.WallpaperScaleListener wallpaperScaleListener, OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController lockScreenWallpaperAnimController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusWallpaperAnimControllerImpl;
        this.$listener = wallpaperScaleListener;
        this.this$1 = lockScreenWallpaperAnimController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$registerLockScreenWallpaperScaleListener$2(this.this$0, this.$listener, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$registerLockScreenWallpaperScaleListener$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        if (oplusWallpaperAnimControllerImpl.isWallpaperAnimEnable()) {
            IOplusWallpaperAnimController.WallpaperScaleListener wallpaperScaleListener = this.$listener;
            ((KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1) wallpaperScaleListener).this$0.setKeyguardStyleForegroundScale(this.this$1.getCurScale());
        }
        return Unit.INSTANCE;
    }
}
