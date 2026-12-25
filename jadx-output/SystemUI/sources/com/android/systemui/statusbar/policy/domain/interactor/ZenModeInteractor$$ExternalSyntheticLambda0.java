package com.android.systemui.statusbar.policy.domain.interactor;

import android.service.notification.ZenPolicy;
import com.android.settingslib.notification.modes.ZenMode;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZenModeInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenModeInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ZenMode zenMode = (ZenMode) obj;
        switch (this.$r8$classId) {
            case 0:
                ZenPolicy zenPolicyPolicyOrNull = ZenModeInteractor.policyOrNull(zenMode);
                return Boolean.valueOf(zenPolicyPolicyOrNull != null && zenPolicyPolicyOrNull.getPriorityCategoryMedia() == 2);
            case 1:
                ZenPolicy zenPolicyPolicyOrNull2 = ZenModeInteractor.policyOrNull(zenMode);
                return Boolean.valueOf(zenPolicyPolicyOrNull2 != null && zenPolicyPolicyOrNull2.getPriorityCategoryAlarms() == 2);
            case 2:
                ZenPolicy zenPolicyPolicyOrNull3 = ZenModeInteractor.policyOrNull(zenMode);
                return Boolean.valueOf(zenPolicyPolicyOrNull3 != null && zenPolicyPolicyOrNull3.getPriorityCategorySystem() == 2);
            default:
                ZenPolicy zenPolicyPolicyOrNull4 = ZenModeInteractor.policyOrNull(zenMode);
                return Boolean.valueOf(zenPolicyPolicyOrNull4 != null && zenPolicyPolicyOrNull4.getPriorityCategoryMedia() == 2);
        }
    }
}
