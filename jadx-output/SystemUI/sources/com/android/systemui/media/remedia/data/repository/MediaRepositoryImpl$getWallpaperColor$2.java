package com.android.systemui.media.remedia.data.repository;

import android.app.WallpaperColors;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaRepositoryImpl$getWallpaperColor$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ Icon $artworkIcon;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$getWallpaperColor$2(Icon icon, Context context, Continuation continuation) {
        super(2, continuation);
        this.$artworkIcon = icon;
        this.$applicationContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$getWallpaperColor$2(this.$artworkIcon, this.$applicationContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$getWallpaperColor$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Icon icon = this.$artworkIcon;
        if (icon == null) {
            return null;
        }
        Context context = this.$applicationContext;
        if (icon.getType() != 1 && icon.getType() != 5) {
            Drawable drawableLoadDrawable = icon.loadDrawable(context);
            if (drawableLoadDrawable != null) {
                return WallpaperColors.fromDrawable(drawableLoadDrawable);
            }
            return null;
        }
        Bitmap bitmap = icon.getBitmap();
        if (!bitmap.isRecycled()) {
            return WallpaperColors.fromBitmap(bitmap);
        }
        Log.d("MediaRepository", "Cannot load wallpaper color from a recycled bitmap");
        return null;
    }
}
