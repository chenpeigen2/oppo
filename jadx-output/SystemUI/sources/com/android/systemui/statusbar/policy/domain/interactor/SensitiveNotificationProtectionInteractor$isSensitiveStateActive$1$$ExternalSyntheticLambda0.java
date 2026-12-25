package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SensitiveNotificationProtectionInteractor f$0;
    public /* synthetic */ SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor = this.f$0;
        ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionInteractor.controller).mListeners.remove(this.f$1);
        return Unit.INSTANCE;
    }
}
