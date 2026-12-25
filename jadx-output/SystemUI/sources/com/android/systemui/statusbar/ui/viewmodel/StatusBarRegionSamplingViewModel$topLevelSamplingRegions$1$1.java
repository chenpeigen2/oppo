package com.android.systemui.statusbar.ui.viewmodel;

import com.android.internal.view.AppearanceRegion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class StatusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StatusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1 statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1 = new StatusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1(3, (Continuation) obj3);
        statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1.L$0 = (AppearanceRegion) obj;
        statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1.L$1 = (AppearanceRegion) obj2;
        return statusBarRegionSamplingViewModel$topLevelSamplingRegions$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppearanceRegion appearanceRegion = (AppearanceRegion) this.L$0;
        AppearanceRegion appearanceRegion2 = (AppearanceRegion) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return CollectionsKt__CollectionsKt.listOf((Object[]) new AppearanceRegion[]{appearanceRegion, appearanceRegion2});
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
