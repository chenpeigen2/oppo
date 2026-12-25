package com.android.systemui.camera.domain.interactor;

import com.android.systemui.camera.data.repository.CameraSensorPrivacyRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraSensorPrivacyInteractor {
    private final Flow isEnabled;

    public CameraSensorPrivacyInteractor(CameraSensorPrivacyRepository cameraSensorPrivacyRepository, SelectedUserInteractor selectedUserInteractor) {
        this.isEnabled = FlowKt.transformLatest(selectedUserInteractor.getSelectedUserInfo(), new CameraSensorPrivacyInteractor$special$$inlined$flatMapLatest$1(null, cameraSensorPrivacyRepository));
    }

    public final Flow isEnabled() {
        return this.isEnabled;
    }
}
