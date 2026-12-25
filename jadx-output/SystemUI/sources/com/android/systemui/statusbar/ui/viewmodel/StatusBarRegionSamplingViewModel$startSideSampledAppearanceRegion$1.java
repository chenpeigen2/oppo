package com.android.systemui.statusbar.ui.viewmodel;

import android.view.View;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel.SamplingRegion;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StatusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StatusBarRegionSamplingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1(StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarRegionSamplingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StatusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1 statusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1 = new StatusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1(this.this$0, continuation);
        statusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1.L$0 = obj;
        return statusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StatusBarRegionSamplingViewModel$startSideSampledAppearanceRegion$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.this$0;
            StatusBarRegionSamplingViewModel.RegionSamplingHelperFactory.Purpose purpose = StatusBarRegionSamplingViewModel.RegionSamplingHelperFactory.Purpose.START_SIDE;
            View view = statusBarRegionSamplingViewModel.attachStateView;
            StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel2 = this.this$0;
            StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0 statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0 = new StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0(2);
            statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0.f$0 = statusBarRegionSamplingViewModel2;
            VarHandle.storeStoreFence();
            StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0 statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda02 = new StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0(3);
            statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda02.f$0 = statusBarRegionSamplingViewModel2;
            VarHandle.storeStoreFence();
            StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda2 statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda2 = new StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda2(1);
            statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda2.f$0 = producerScope;
            VarHandle.storeStoreFence();
            StatusBarRegionSamplingViewModel.SamplingRegion samplingRegion = statusBarRegionSamplingViewModel.new SamplingRegion(purpose, view, statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda0, statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda02, statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda2);
            samplingRegion.start();
            StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda3 statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda3 = new StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda3(1);
            statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda3.f$0 = samplingRegion;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(samplingRegion);
            this.label = 1;
            if (BuildScopeKt.awaitClose(statusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
