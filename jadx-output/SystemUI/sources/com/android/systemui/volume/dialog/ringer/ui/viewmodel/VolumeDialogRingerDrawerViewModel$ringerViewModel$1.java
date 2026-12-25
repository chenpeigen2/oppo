package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import com.android.systemui.volume.dialog.ringer.shared.model.VolumeDialogRingerModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogRingerDrawerViewModel$ringerViewModel$1 extends SuspendLambda implements Function5 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ VolumeDialogRingerDrawerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogRingerDrawerViewModel$ringerViewModel$1(VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = volumeDialogRingerDrawerViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj4).intValue();
        VolumeDialogRingerDrawerViewModel$ringerViewModel$1 volumeDialogRingerDrawerViewModel$ringerViewModel$1 = new VolumeDialogRingerDrawerViewModel$ringerViewModel$1(this.this$0, (Continuation) obj5);
        volumeDialogRingerDrawerViewModel$ringerViewModel$1.Z$0 = zBooleanValue;
        volumeDialogRingerDrawerViewModel$ringerViewModel$1.L$0 = (VolumeDialogRingerModel) obj2;
        volumeDialogRingerDrawerViewModel$ringerViewModel$1.L$1 = (RingerDrawerState) obj3;
        volumeDialogRingerDrawerViewModel$ringerViewModel$1.I$0 = iIntValue;
        return volumeDialogRingerDrawerViewModel$ringerViewModel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        VolumeDialogRingerModel volumeDialogRingerModel = (VolumeDialogRingerModel) this.L$0;
        RingerDrawerState ringerDrawerState = (RingerDrawerState) this.L$1;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.level = volumeDialogRingerModel.getLevel();
        this.this$0.levelMax = volumeDialogRingerModel.getLevelMax();
        return VolumeDialogRingerDrawerViewModel.access$toViewModel(this.this$0, volumeDialogRingerModel, ringerDrawerState, z, i);
    }
}
