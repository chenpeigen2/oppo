package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FromDreamingTransitionInteractor$listenForDreamingToGoneFromBiometricUnlock$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(((BiometricUnlockModel) obj).getMode() == BiometricUnlockMode.WAKE_AND_DISMISS_FROM_DREAM);
            default:
                ((Boolean) ((Pair) obj).component1()).getClass();
                return Boolean.valueOf(!((Boolean) r2.component2()).booleanValue());
        }
    }
}
