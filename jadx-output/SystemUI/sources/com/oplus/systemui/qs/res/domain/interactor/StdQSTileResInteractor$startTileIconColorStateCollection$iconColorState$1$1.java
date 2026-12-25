package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.res.data.repository.QSColorfulIconRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class StdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1 extends SuspendLambda implements Function5 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ StdQSTileResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1(StdQSTileResInteractor stdQSTileResInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = stdQSTileResInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        StdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1 stdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1 = new StdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1(this.this$0, (Continuation) obj5);
        stdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1.Z$0 = zBooleanValue;
        stdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1.Z$1 = zBooleanValue2;
        stdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1.Z$2 = zBooleanValue3;
        stdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1.Z$3 = zBooleanValue4;
        return stdQSTileResInteractor$startTileIconColorStateCollection$iconColorState$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int stdUnavailableIconDarkColor;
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
        QSColorfulIconRepository.Companion companion = QSColorfulIconRepository.Companion;
        int stdActiveIconColor = companion.getStdActiveIconColor(this.this$0.context, z3);
        int stdInactiveIconColor = (z2 || z) ? companion.getStdInactiveIconColor(this.this$0.context) : (z3 && !z4) ? QsColorUtil.BRIGHTNESS_ICON_BG_LIGHT_COLOR : companion.getStdInactiveIconDarkColor(this.this$0.context);
        if (z3 || z) {
            StdQSTileResInteractor stdQSTileResInteractor = this.this$0;
            stdUnavailableIconDarkColor = z4 ? companion.getStdUnavailableIconDarkColor(stdQSTileResInteractor.context) : companion.getStdUnavailableIconColor(stdQSTileResInteractor.context);
        } else {
            stdUnavailableIconDarkColor = companion.getStdUnavailableIconDarkColor(this.this$0.context);
        }
        return new TileIconColorState(stdActiveIconColor, stdInactiveIconColor, stdUnavailableIconDarkColor, false);
    }
}
