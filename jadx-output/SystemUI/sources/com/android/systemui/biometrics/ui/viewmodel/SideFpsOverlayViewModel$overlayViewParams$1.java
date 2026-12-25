package com.android.systemui.biometrics.ui.viewmodel;

import android.graphics.Point;
import android.view.WindowManager;
import com.android.systemui.biometrics.domain.model.SideFpsSensorLocation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SideFpsOverlayViewModel$overlayViewParams$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SideFpsOverlayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideFpsOverlayViewModel$overlayViewParams$1(SideFpsOverlayViewModel sideFpsOverlayViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = sideFpsOverlayViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SideFpsOverlayViewModel$overlayViewParams$1 sideFpsOverlayViewModel$overlayViewParams$1 = new SideFpsOverlayViewModel$overlayViewParams$1(this.this$0, (Continuation) obj4);
        sideFpsOverlayViewModel$overlayViewParams$1.L$0 = (SideFpsSensorLocation) obj2;
        return sideFpsOverlayViewModel$overlayViewParams$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SideFpsSensorLocation sideFpsSensorLocation = (SideFpsSensorLocation) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Point point = new Point(sideFpsSensorLocation.getLeft(), sideFpsSensorLocation.getTop());
        WindowManager.LayoutParams defaultOverlayViewParams = this.this$0.getDefaultOverlayViewParams();
        defaultOverlayViewParams.x = point.x;
        defaultOverlayViewParams.y = point.y;
        return defaultOverlayViewParams;
    }
}
