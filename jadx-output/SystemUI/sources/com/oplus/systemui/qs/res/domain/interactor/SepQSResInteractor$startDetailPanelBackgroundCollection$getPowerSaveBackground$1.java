package com.oplus.systemui.qs.res.domain.interactor;

import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class SepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SepQSResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1(SepQSResInteractor sepQSResInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sepQSResInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1 sepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1 = new SepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1(this.this$0, continuation);
        sepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1.Z$0 = ((Boolean) obj).booleanValue();
        return sepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((SepQSResInteractor$startDetailPanelBackgroundCollection$getPowerSaveBackground$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new GradientTileDrawable.TileTypeConfig(this.this$0.context.getColor(z ? R.color.qs_detail_bg_low_gaussian : R.color.qs_detail_bg_normal_gaussian_night), 0, 0, 0, 0, 62, 0);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
