package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogCallbacksInteractor$event$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VolumeDialogCallbacksInteractor f$0;
    public /* synthetic */ VolumeDialogCallbacksInteractor.VolumeDialogEventModelProducer f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor = this.f$0;
        volumeDialogCallbacksInteractor.volumeDialogController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
