package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWallpaperColorManager$notifyAllLightColorChange$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Bitmap $fingerprintWallpaperBitmap;
    final /* synthetic */ Bitmap $wallpaperBitmap;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperColorManager$notifyAllLightColorChange$2(Bitmap bitmap, Bitmap bitmap2, Continuation continuation) {
        super(2, continuation);
        this.$wallpaperBitmap = bitmap;
        this.$fingerprintWallpaperBitmap = bitmap2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperColorManager$notifyAllLightColorChange$2(this.$wallpaperBitmap, this.$fingerprintWallpaperBitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperColorManager$notifyAllLightColorChange$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Iterator it;
        Iterable iterable;
        Bitmap bitmap2;
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            OplusWallpaperColorManager.INSTANCE.getClass();
            List listCloneCurCallbacksLock = OplusWallpaperColorManager.cloneCurCallbacksLock();
            Bitmap bitmap3 = this.$wallpaperBitmap;
            bitmap = this.$fingerprintWallpaperBitmap;
            it = listCloneCurCallbacksLock.iterator();
            iterable = listCloneCurCallbacksLock;
            bitmap2 = bitmap3;
            i = 0;
        } else {
            if (i2 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.I$0;
            it = (Iterator) this.L$3;
            bitmap = (Bitmap) this.L$2;
            bitmap2 = (Bitmap) this.L$1;
            iterable = (Iterable) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback = (OplusWallpaperColorManagerCallback) next;
            OplusWallpaperColorManager oplusWallpaperColorManager = OplusWallpaperColorManager.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
            this.L$1 = bitmap2;
            this.L$2 = bitmap;
            this.L$3 = it;
            this.L$4 = SpillingKt.nullOutSpilledVariable(next);
            this.L$5 = SpillingKt.nullOutSpilledVariable(oplusWallpaperColorManagerCallback);
            this.I$0 = i;
            this.I$1 = 0;
            this.label = 1;
            if (OplusWallpaperColorManager.access$notifyLightColorChange(oplusWallpaperColorManager, oplusWallpaperColorManagerCallback, bitmap2, bitmap, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
