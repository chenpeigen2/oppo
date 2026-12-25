package com.android.systemui.bouncer.data.repository;

import com.android.systemui.bouncer.data.model.SimPukInputModel;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SimBouncerRepository {
    static /* synthetic */ void setSimPukUserInput$default(SimBouncerRepository simBouncerRepository, String str, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        simBouncerRepository.setSimPukUserInput(str, null);
    }

    StateFlow getActiveSubscriptionInfo();

    StateFlow getErrorDialogMessage();

    SimPukInputModel getSimPukInputModel();

    StateFlow getSubscriptionId();

    StateFlow isLockedEsim();

    StateFlow isSimPukLocked();

    void setSimPukUserInput(String str, String str2);

    void setSimVerificationErrorMessage(String str);
}
