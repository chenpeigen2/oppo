package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.DozeStateModel;
import com.android.systemui.keyguard.shared.model.DozeTransitionModel;
import com.android.systemui.power.shared.model.WakefulnessModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FromGoneTransitionInteractor$listenForGoneToDreaming$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FromGoneTransitionInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FromGoneTransitionInteractor fromGoneTransitionInteractor = this.f$0;
        return Boolean.valueOf(((Boolean) obj).booleanValue() && DozeStateModel.Companion.isDozeOff(((DozeTransitionModel) fromGoneTransitionInteractor.getKeyguardInteractor().getDozeTransitionModel().getValue()).getTo()) && ((WakefulnessModel) fromGoneTransitionInteractor.getPowerInteractor().getDetailedWakefulness().getValue()).isFinishedWakingUP());
    }
}
