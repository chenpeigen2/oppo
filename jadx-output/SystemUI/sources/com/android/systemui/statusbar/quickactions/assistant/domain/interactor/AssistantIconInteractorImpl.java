package com.android.systemui.statusbar.quickactions.assistant.domain.interactor;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.UserSetupInteractor;
import com.android.systemui.statusbar.quickactions.assistant.data.repository.AssistantRepository;
import com.android.systemui.statusbar.quickactions.assistant.shared.model.AssistantIconSharedModel;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AssistantIconInteractorImpl implements AssistantIconInteractor {
    private static final Companion Companion = new Companion();
    private static final AssistantIconSharedModel defaultSharedModel = new AssistantIconSharedModel(null, false, false);
    private final StateFlow assistantIconSharedModel;
    private final AssistantRepository assistantRepository;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final Resources resources;
    private final CoroutineScope scope;
    private final UserLogoutInteractor userLogoutInteractor;
    private final UserSetupInteractor userSetupInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AssistantIconInteractorImpl(Resources resources, CoroutineScope coroutineScope, UserSetupInteractor userSetupInteractor, UserLogoutInteractor userLogoutInteractor, DeviceProvisioningInteractor deviceProvisioningInteractor, DeviceEntryInteractor deviceEntryInteractor, AssistantRepository assistantRepository) {
        this.resources = resources;
        this.scope = coroutineScope;
        this.userSetupInteractor = userSetupInteractor;
        this.userLogoutInteractor = userLogoutInteractor;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.assistantRepository = assistantRepository;
        this.assistantIconSharedModel = FlowKt.stateIn(FlowKt.combine(userSetupInteractor.isUserSetUp(), userLogoutInteractor.isLogoutEnabled(), deviceProvisioningInteractor.isDeviceProvisioned(), deviceEntryInteractor.isDeviceEntered(), assistantRepository.getAssistInfo(), new AssistantIconInteractorImpl$assistantIconSharedModel$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), defaultSharedModel);
    }

    @Override // com.android.systemui.statusbar.quickactions.assistant.domain.interactor.AssistantIconInteractor
    public StateFlow getAssistantIconSharedModel() {
        return this.assistantIconSharedModel;
    }

    @Override // com.android.systemui.statusbar.quickactions.assistant.domain.interactor.AssistantIconInteractor
    public void startAssistant(Context context) {
        this.assistantRepository.startAssistant(context);
    }
}
