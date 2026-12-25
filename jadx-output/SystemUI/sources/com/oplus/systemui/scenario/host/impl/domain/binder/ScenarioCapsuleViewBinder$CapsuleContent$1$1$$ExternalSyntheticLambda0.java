package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$CapsuleContent$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ HapticFeedback f$0;
    public /* synthetic */ PrivacyScenarioCapsuleViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HapticFeedback hapticFeedback = this.f$0;
        PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel = this.f$1;
        ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3357getLongPress5zf0vsI());
        privacyScenarioCapsuleViewModel.onCapsuleClick(null);
        return Unit.INSTANCE;
    }
}
