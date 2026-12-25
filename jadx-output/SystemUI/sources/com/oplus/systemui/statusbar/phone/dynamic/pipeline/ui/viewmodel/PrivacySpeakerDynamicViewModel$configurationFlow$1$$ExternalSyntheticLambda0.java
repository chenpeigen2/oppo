package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PrivacySpeakerDynamicViewModel$configurationFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PrivacySpeakerDynamicViewModel f$0;
    public /* synthetic */ PrivacySpeakerDynamicViewModel$configurationFlow$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PrivacySpeakerDynamicViewModel privacySpeakerDynamicViewModel = this.f$0;
        privacySpeakerDynamicViewModel.configurationController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
