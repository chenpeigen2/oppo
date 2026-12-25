package com.android.systemui.wallpapers.domain.interactor;

import android.content.res.Resources;
import android.graphics.RectF;
import android.util.Log;
import com.android.systemui.R;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1 extends SuspendLambda implements Function5 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ WallpaperFocalAreaInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1(WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = wallpaperFocalAreaInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        float fFloatValue2 = ((Number) obj3).floatValue();
        float fFloatValue3 = ((Number) obj4).floatValue();
        WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1 wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1 = new WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1(this.this$0, (Continuation) obj5);
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.Z$0 = zBooleanValue;
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.F$0 = fFloatValue;
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.F$1 = fFloatValue2;
        wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.F$2 = fFloatValue3;
        return wallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        float f;
        boolean z = this.Z$0;
        float f2 = this.F$0;
        float f3 = this.F$1;
        float f4 = this.F$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        float systemWallpaperMaximumScale = WallpaperFocalAreaInteractor.Companion.getSystemWallpaperMaximumScale(this.this$0.getContext());
        RectF rectF = new RectF(0.0f, 0.0f, this.this$0.getContext().getResources().getDisplayMetrics().widthPixels, this.this$0.getContext().getResources().getDisplayMetrics().heightPixels);
        RectF rectF2 = new RectF(rectF.centerX() - ((rectF.width() / 2.0f) / systemWallpaperMaximumScale), rectF.centerY() - ((rectF.height() / 2.0f) / systemWallpaperMaximumScale), ((rectF.width() / 2.0f) / systemWallpaperMaximumScale) + rectF.centerX(), ((rectF.height() / 2.0f) / systemWallpaperMaximumScale) + rectF.centerY());
        Pair pair = new Pair(Boxing.boxFloat(rectF2.centerX() - (rectF2.width() / 2.0f)), Boxing.boxFloat((rectF2.width() / 2.0f) + rectF2.centerX()));
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        float f5 = (this.this$0.getContext().getResources().getDisplayMetrics().heightPixels - f3) / systemWallpaperMaximumScale;
        boolean z2 = this.this$0.getContext().getResources().getBoolean(R.bool.center_align_focal_area_shape);
        float f6 = rectF2.top;
        if (z2) {
            f = f6 + f5;
        } else if (z) {
            if (f4 > f2) {
                f2 = f4;
            }
            f = f6 + (f2 / systemWallpaperMaximumScale);
        } else {
            f = f6 + (f4 / systemWallpaperMaximumScale);
        }
        RectF rectF3 = new RectF(fFloatValue, f, fFloatValue2, rectF2.bottom - f5);
        Log.d(WallpaperFocalAreaInteractor.TAG, "Focal area changes to " + rectF3);
        return rectF3;
    }
}
