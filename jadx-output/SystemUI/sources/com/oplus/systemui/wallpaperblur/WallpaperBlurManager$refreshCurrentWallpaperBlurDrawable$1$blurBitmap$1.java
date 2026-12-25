package com.oplus.systemui.wallpaperblur;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<Bitmap> $originalBitmap;
    int label;
    final /* synthetic */ WallpaperBlurManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1(Ref$ObjectRef ref$ObjectRef, WallpaperBlurManager wallpaperBlurManager, Continuation continuation) {
        super(2, continuation);
        this.$originalBitmap = ref$ObjectRef;
        this.this$0 = wallpaperBlurManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1(this.$originalBitmap, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WallpaperBlurManager$refreshCurrentWallpaperBlurDrawable$1$blurBitmap$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.graphics.Bitmap] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.$originalBitmap.element = this.this$0.oplusWallpaperManager.getBlurWallpaperBitmap(this.this$0.context, 500);
        WallpaperBlurManager wallpaperBlurManager = this.this$0;
        Bitmap bitmap = this.$originalBitmap.element;
        wallpaperBlurManager.getClass();
        wallpaperBlurManager.logI("getBlurWallpaperBitmap done radius=500, originalBitmap=".concat(WallpaperBlurManager.describeBitmap(bitmap)));
        Bitmap bitmapCreateScaledBitmap = this.$originalBitmap.element;
        if (bitmapCreateScaledBitmap != null) {
            if (!bitmapCreateScaledBitmap.isRecycled()) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, Math.max(1, bitmapCreateScaledBitmap.getWidth() / 20), Math.max(1, bitmapCreateScaledBitmap.getHeight() / 20), true);
            }
            if (bitmapCreateScaledBitmap != null) {
                return bitmapCreateScaledBitmap;
            }
        }
        return this.$originalBitmap.element;
    }
}
