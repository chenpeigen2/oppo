package com.android.systemui.statusbar.quickactions.assistant.data.repository;

import android.content.Context;
import android.content.pm.UserInfo;
import android.os.Bundle;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AssistantRepositoryImpl implements AssistantRepository {
    private static final Companion Companion = new Companion();
    private static final String SETTING = "assistant";
    private final StateFlow assistInfo;
    private final AssistManager assistManager;
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope scope;
    private final SecureSettings secureSettings;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AssistantRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, AssistManager assistManager, UserRepository userRepository, SecureSettings secureSettings) {
        this.scope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.assistManager = assistManager;
        this.userRepository = userRepository;
        this.secureSettings = secureSettings;
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        AssistantRepositoryImpl$special$$inlined$filter$1 assistantRepositoryImpl$special$$inlined$filter$1 = new AssistantRepositoryImpl$special$$inlined$filter$1();
        assistantRepositoryImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        VarHandle.storeStoreFence();
        this.assistInfo = FlowKt.stateIn(FlowKt.flatMapConcat(FlowKt.distinctUntilChanged(assistantRepositoryImpl$special$$inlined$filter$1), new AssistantRepositoryImpl$assistInfo$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    public static final Flow access$assistantInfoForUser(AssistantRepositoryImpl assistantRepositoryImpl, UserInfo userInfo) {
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(assistantRepositoryImpl.secureSettings, -1, SETTING), new AssistantRepositoryImpl$assistantInfoForUser$$inlined$emitOnStart$1(2, null));
        AssistantRepositoryImpl$assistantInfoForUser$$inlined$map$1 assistantRepositoryImpl$assistantInfoForUser$$inlined$map$1 = new AssistantRepositoryImpl$assistantInfoForUser$$inlined$map$1();
        assistantRepositoryImpl$assistantInfoForUser$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        assistantRepositoryImpl$assistantInfoForUser$$inlined$map$1.this$0 = assistantRepositoryImpl;
        assistantRepositoryImpl$assistantInfoForUser$$inlined$map$1.$userInfo$inlined = userInfo;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(assistantRepositoryImpl$assistantInfoForUser$$inlined$map$1, assistantRepositoryImpl.backgroundDispatcher);
    }

    @Override // com.android.systemui.statusbar.quickactions.assistant.data.repository.AssistantRepository
    public StateFlow getAssistInfo() {
        return this.assistInfo;
    }

    @Override // com.android.systemui.statusbar.quickactions.assistant.data.repository.AssistantRepository
    public void startAssistant(Context context) {
        AssistManager assistManager = this.assistManager;
        Bundle bundle = new Bundle();
        bundle.putInt("invocation_type", 10);
        assistManager.startAssist$1(bundle);
    }
}
