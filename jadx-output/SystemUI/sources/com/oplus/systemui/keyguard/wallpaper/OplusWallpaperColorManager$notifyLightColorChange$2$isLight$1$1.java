package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Bitmap $bitmapForScene;
    final /* synthetic */ Rect $rect;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmapForScene;
        final /* synthetic */ Rect $rect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Bitmap bitmap, Rect rect, Continuation continuation) {
            super(2, continuation);
            this.$bitmapForScene = bitmap;
            this.$rect = rect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$bitmapForScene, this.$rect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = this.$bitmapForScene;
            Rect rect = this.$rect;
            OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1$$ExternalSyntheticLambda0 oplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1$$ExternalSyntheticLambda0 = new OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1$$ExternalSyntheticLambda0();
            oplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1$$ExternalSyntheticLambda0.f$0 = bitmap;
            oplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1$$ExternalSyntheticLambda0.f$1 = rect;
            VarHandle.storeStoreFence();
            this.label = 1;
            Object objRunInterruptible = InterruptibleKt.runInterruptible(EmptyCoroutineContext.INSTANCE, oplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1$1$$ExternalSyntheticLambda0, this);
            return objRunInterruptible == coroutine_suspended ? coroutine_suspended : objRunInterruptible;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1(Bitmap bitmap, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.$bitmapForScene = bitmap;
        this.$rect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1(this.$bitmapForScene, this.$rect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperColorManager$notifyLightColorChange$2$isLight$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineDispatcher io2 = Dispatchers.getIO();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$bitmapForScene, this.$rect, null);
        this.label = 1;
        Object objWithContext = BuildersKt.withContext(io2, anonymousClass1, this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
