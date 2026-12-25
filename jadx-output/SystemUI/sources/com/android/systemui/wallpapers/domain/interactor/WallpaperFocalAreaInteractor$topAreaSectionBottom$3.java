package com.android.systemui.wallpapers.domain.interactor;

import com.android.systemui.customization.clocks.R$dimen;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WallpaperFocalAreaInteractor$topAreaSectionBottom$3 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ WallpaperFocalAreaInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperFocalAreaInteractor$topAreaSectionBottom$3(WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = wallpaperFocalAreaInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        int iIntValue = ((Number) obj2).intValue();
        WallpaperFocalAreaInteractor$topAreaSectionBottom$3 wallpaperFocalAreaInteractor$topAreaSectionBottom$3 = new WallpaperFocalAreaInteractor$topAreaSectionBottom$3(this.this$0, (Continuation) obj3);
        wallpaperFocalAreaInteractor$topAreaSectionBottom$3.F$0 = fFloatValue;
        wallpaperFocalAreaInteractor$topAreaSectionBottom$3.I$0 = iIntValue;
        return wallpaperFocalAreaInteractor$topAreaSectionBottom$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float dimensionPixelSize = this.F$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            dimensionPixelSize += this.this$0.getContext().getResources().getDimensionPixelSize(R$dimen.enhanced_smartspace_height);
        }
        return Boxing.boxFloat(dimensionPixelSize);
    }
}
