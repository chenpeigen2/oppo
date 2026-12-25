package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.Bitmap;
import java.util.List;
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
final class OplusWallpaperColorManager$notifyEarlyBitmapCallbacks$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isWallpaperFromCache;
    final /* synthetic */ Bitmap $readbackBitmap;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperColorManager$notifyEarlyBitmapCallbacks$2(Bitmap bitmap, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$isWallpaperFromCache = z;
        this.$readbackBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperColorManager$notifyEarlyBitmapCallbacks$2(this.$readbackBitmap, this.$isWallpaperFromCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperColorManager$notifyEarlyBitmapCallbacks$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusWallpaperColorManager.INSTANCE.getClass();
        List<OplusWallpaperColorManagerCallback> listCloneCurCallbacksLock = OplusWallpaperColorManager.cloneCurCallbacksLock();
        boolean z = this.$isWallpaperFromCache;
        Bitmap bitmap = this.$readbackBitmap;
        for (OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback : listCloneCurCallbacksLock) {
            if (oplusWallpaperColorManagerCallback.preferEarlyBitmapDelivery()) {
                OplusWallpaperColorManager.access$notifyWallpaperBitmapChange(OplusWallpaperColorManager.INSTANCE, z, oplusWallpaperColorManagerCallback, bitmap);
            }
        }
        return Unit.INSTANCE;
    }
}
