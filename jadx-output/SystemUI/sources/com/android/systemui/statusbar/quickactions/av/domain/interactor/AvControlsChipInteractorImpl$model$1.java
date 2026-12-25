package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.privacy.PrivacyType;
import com.android.systemui.statusbar.quickactions.av.shared.model.AvControlsChipModel;
import com.android.systemui.statusbar.quickactions.av.shared.model.SensorAccess;
import com.android.systemui.statusbar.quickactions.av.shared.model.SensorActivityModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AvControlsChipInteractorImpl$model$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ AvControlsChipInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvControlsChipInteractorImpl$model$1(AvControlsChipInteractorImpl avControlsChipInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = avControlsChipInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AvControlsChipInteractorImpl$model$1 avControlsChipInteractorImpl$model$1 = new AvControlsChipInteractorImpl$model$1(this.this$0, (Continuation) obj3);
        avControlsChipInteractorImpl$model$1.L$0 = (List) obj;
        avControlsChipInteractorImpl$model$1.L$1 = (List) obj2;
        return avControlsChipInteractorImpl$model$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        List list = (List) this.L$0;
        List list2 = (List) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        AvControlsChipInteractorImpl avControlsChipInteractorImpl = this.this$0;
        List list3 = list2;
        boolean z2 = list3 instanceof Collection;
        boolean z3 = true;
        if (z2 && list3.isEmpty()) {
            z = false;
        } else {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((PrivacyItem) it.next()).getPrivacyType() == PrivacyType.TYPE_CAMERA) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (z2 && list3.isEmpty()) {
            z3 = false;
        } else {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                if (((PrivacyItem) it2.next()).getPrivacyType() == PrivacyType.TYPE_MICROPHONE) {
                    break;
                }
            }
            z3 = false;
        }
        avControlsChipInteractorImpl.getClass();
        return new AvControlsChipModel((z || !z3) ? (!z || z3) ? (z && z3) ? new SensorActivityModel.Active(SensorActivityModel.Active.Sensors.CAMERA_AND_MICROPHONE) : SensorActivityModel.Inactive.INSTANCE : new SensorActivityModel.Active(SensorActivityModel.Active.Sensors.CAMERA) : new SensorActivityModel.Active(SensorActivityModel.Active.Sensors.MICROPHONE), (List<SensorAccess>) list);
    }
}
