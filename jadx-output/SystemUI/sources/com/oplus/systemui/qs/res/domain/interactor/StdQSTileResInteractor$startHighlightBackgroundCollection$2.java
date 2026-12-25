package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.StdQSResPool;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class StdQSTileResInteractor$startHighlightBackgroundCollection$2 extends SuspendLambda implements Function5 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ StdQSTileResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSTileResInteractor$startHighlightBackgroundCollection$2(StdQSTileResInteractor stdQSTileResInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = stdQSTileResInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        StdQSTileResInteractor$startHighlightBackgroundCollection$2 stdQSTileResInteractor$startHighlightBackgroundCollection$2 = new StdQSTileResInteractor$startHighlightBackgroundCollection$2(this.this$0, (Continuation) obj5);
        stdQSTileResInteractor$startHighlightBackgroundCollection$2.Z$0 = zBooleanValue;
        stdQSTileResInteractor$startHighlightBackgroundCollection$2.Z$1 = zBooleanValue2;
        stdQSTileResInteractor$startHighlightBackgroundCollection$2.Z$2 = zBooleanValue3;
        stdQSTileResInteractor$startHighlightBackgroundCollection$2.Z$3 = zBooleanValue4;
        return stdQSTileResInteractor$startHighlightBackgroundCollection$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z3) {
            return FlowKt.mapLatest(this.this$0.themeChangeFlow, new StdQSTileResInteractor$startHighlightBackgroundCollection$getGlobalThemeBackground$1(2, null));
        }
        if (z2) {
            return StdQSResPool.tileViewDrawable;
        }
        if (z) {
            return z4 ? FlowKt.mapLatest(this.this$0.activeColorFlow, new StdQSTileResInteractor$startHighlightBackgroundCollection$getFluidGlassBackground$1(2, null)) : StdQSResPool.tileViewDrawable;
        }
        StdQSTileResInteractor stdQSTileResInteractor = this.this$0;
        return FlowKt.combine(stdQSTileResInteractor.isSupportStrokeCorner, stdQSTileResInteractor.activeColorFlow, stdQSTileResInteractor.isNightMode, stdQSTileResInteractor.mirrorScaleValue, new StdQSTileResInteractor$startHighlightBackgroundCollection$getBlurBackground$1(5, null));
    }
}
