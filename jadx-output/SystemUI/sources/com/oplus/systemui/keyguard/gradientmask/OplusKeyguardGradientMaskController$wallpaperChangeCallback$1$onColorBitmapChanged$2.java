package com.oplus.systemui.keyguard.gradientmask;

import android.graphics.Bitmap;
import com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView;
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
final class OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusKeyguardGradientMaskController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ boolean $isNormalLiveWallpaper;
        int label;
        final /* synthetic */ OplusKeyguardGradientMaskController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Bitmap bitmap, boolean z, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusKeyguardGradientMaskController;
            this.$bitmap = bitmap;
            this.$isNormalLiveWallpaper = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, this.$bitmap, this.$isNormalLiveWallpaper, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView = this.this$0.capsuleMaskView;
                Bitmap bitmap = this.$bitmap;
                boolean z = this.$isNormalLiveWallpaper;
                this.label = 1;
                if (oplusKeyguardGradientMaskView.onWallpaperChanged(bitmap, z, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isNormalLiveWallpaper;
        final /* synthetic */ Bitmap $wallpaperBitmap;
        int label;
        final /* synthetic */ OplusKeyguardGradientMaskController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Bitmap bitmap, boolean z, Continuation continuation) {
            super(2, continuation);
            this.this$0 = oplusKeyguardGradientMaskController;
            this.$wallpaperBitmap = bitmap;
            this.$isNormalLiveWallpaper = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, this.$wallpaperBitmap, this.$isNormalLiveWallpaper, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView = this.this$0.capsuleMaskView;
                Bitmap bitmap = this.$wallpaperBitmap;
                boolean z = this.$isNormalLiveWallpaper;
                this.label = 1;
                if (oplusKeyguardGradientMaskView.onWallpaperChanged(bitmap, z, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKeyguardGradientMaskController;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2(this.this$0, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (r13 == r0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00de, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r3, r12) == r0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r9, r12) == r0) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0162  */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
