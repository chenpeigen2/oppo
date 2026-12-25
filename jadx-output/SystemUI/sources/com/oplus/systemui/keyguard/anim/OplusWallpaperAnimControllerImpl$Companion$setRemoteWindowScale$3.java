package com.oplus.systemui.keyguard.anim;

import android.graphics.Matrix;
import android.graphics.Point;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Matrix $currentMatrix;
    final /* synthetic */ float $hScale;
    final /* synthetic */ boolean $isForcePrint;
    final /* synthetic */ Point $offset;
    final /* synthetic */ float $scaleTo;
    final /* synthetic */ View $shadeView;
    final /* synthetic */ SurfaceControl $surfaceControl;
    final /* synthetic */ int $surfaceHeight;
    final /* synthetic */ int $surfaceWidth;
    final /* synthetic */ Function1 $syncRtRunnable;
    final /* synthetic */ float $vScale;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1, reason: invalid class name */
    public final class AnonymousClass1 implements Choreographer.FrameCallback {
        public /* synthetic */ Matrix $currentMatrix;
        public /* synthetic */ float $hScale;
        public /* synthetic */ boolean $isForcePrint;
        public /* synthetic */ Point $offset;
        public /* synthetic */ float $scaleTo;
        public /* synthetic */ View $shadeView;
        public /* synthetic */ SurfaceControl $surfaceControl;
        public /* synthetic */ int $surfaceHeight;
        public /* synthetic */ int $surfaceWidth;
        public /* synthetic */ Function1 $syncRtRunnable;
        public /* synthetic */ float $vScale;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            ViewRootImpl viewRootImpl;
            View view;
            this.$syncRtRunnable.invoke(Float.valueOf(this.$scaleTo));
            View view2 = this.$shadeView;
            boolean z = false;
            if (view2 != null && (viewRootImpl = view2.getViewRootImpl()) != null && (view = viewRootImpl.getView()) != null && view.getVisibility() == 0) {
                z = true;
            }
            long vsyncId = z ? Choreographer.getInstance().getVsyncId() : 0L;
            boolean z2 = this.$isForcePrint;
            int i = this.$surfaceWidth;
            int i2 = this.$surfaceHeight;
            float f = this.$hScale;
            float f2 = this.$vScale;
            Point point = this.$offset;
            float f3 = this.$scaleTo;
            OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0 oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0 = new OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0();
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$0 = i;
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$1 = i2;
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$2 = f;
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$3 = f2;
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$4 = point;
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$5 = f3;
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$6 = z;
            oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0.f$7 = vsyncId;
            VarHandle.storeStoreFence();
            KgdLogUtil.i$default("OplusWallpaperAnimControllerImpl", "wallpaper_anim", 0, z2, oplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3$1$$ExternalSyntheticLambda0, 4);
            if (!z) {
                OplusWallpaperAnimControllerImpl.Companion companion = OplusWallpaperAnimControllerImpl.Companion;
                SurfaceControl surfaceControl = this.$surfaceControl;
                surfaceControl.getClass();
                Matrix matrix = OplusWallpaperAnimControllerImpl.matrix;
                companion.getClass();
                OplusWallpaperAnimControllerImpl.Companion.setRemoteWindowMatrix(surfaceControl, matrix);
                return;
            }
            OplusWallpaperAnimControllerImpl.Companion companion2 = OplusWallpaperAnimControllerImpl.Companion;
            SurfaceControl surfaceControl2 = this.$surfaceControl;
            surfaceControl2.getClass();
            Matrix matrix2 = this.$currentMatrix;
            companion2.getClass();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setMatrix(surfaceControl2, matrix2, OplusWallpaperAnimControllerImpl.tmpFloat);
                transaction.setFrameTimelineVsync(vsyncId);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
            } finally {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3(Function1 function1, float f, View view, boolean z, SurfaceControl surfaceControl, Matrix matrix, int i, int i2, float f2, float f3, Point point, Continuation continuation) {
        super(2, continuation);
        this.$syncRtRunnable = function1;
        this.$scaleTo = f;
        this.$shadeView = view;
        this.$isForcePrint = z;
        this.$surfaceControl = surfaceControl;
        this.$currentMatrix = matrix;
        this.$surfaceWidth = i;
        this.$surfaceHeight = i2;
        this.$hScale = f2;
        this.$vScale = f3;
        this.$offset = point;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3(this.$syncRtRunnable, this.$scaleTo, this.$shadeView, this.$isForcePrint, this.$surfaceControl, this.$currentMatrix, this.$surfaceWidth, this.$surfaceHeight, this.$hScale, this.$vScale, this.$offset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperAnimControllerImpl$Companion$setRemoteWindowScale$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Choreographer choreographer = Choreographer.getInstance();
        Function1 function1 = this.$syncRtRunnable;
        float f = this.$scaleTo;
        View view = this.$shadeView;
        boolean z = this.$isForcePrint;
        SurfaceControl surfaceControl = this.$surfaceControl;
        Matrix matrix = this.$currentMatrix;
        int i = this.$surfaceWidth;
        int i2 = this.$surfaceHeight;
        float f2 = this.$hScale;
        float f3 = this.$vScale;
        Point point = this.$offset;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$syncRtRunnable = function1;
        anonymousClass1.$scaleTo = f;
        anonymousClass1.$shadeView = view;
        anonymousClass1.$isForcePrint = z;
        anonymousClass1.$surfaceControl = surfaceControl;
        anonymousClass1.$currentMatrix = matrix;
        anonymousClass1.$surfaceWidth = i;
        anonymousClass1.$surfaceHeight = i2;
        anonymousClass1.$hScale = f2;
        anonymousClass1.$vScale = f3;
        anonymousClass1.$offset = point;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(anonymousClass1);
        return Unit.INSTANCE;
    }
}
