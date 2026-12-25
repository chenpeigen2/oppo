package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$1$1 implements Function1 {
    public /* synthetic */ Set $msgIdsToShow;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.$msgIdsToShow.contains(Integer.valueOf(((HelpFaceAuthenticationStatus) obj).getMsgId())));
    }
}
