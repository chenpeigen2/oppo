package com.android.systemui.keyboard.stickykeys.data.repository;

import android.hardware.input.InputManager;
import com.android.systemui.keyboard.stickykeys.StickyKeysLogger;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StickyKeysRepositoryImpl implements StickyKeysRepository {
    public static final Companion Companion = new Companion();
    public static final String SETTING_KEY = "accessibility_sticky_keys";
    public static final String TAG = "StickyKeysRepositoryImpl";
    private final CoroutineDispatcher backgroundDispatcher;
    private final InputManager inputManager;
    private final Flow settingEnabled;
    private final Flow stickyKeys;
    private final StickyKeysLogger stickyKeysLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public StickyKeysRepositoryImpl(InputManager inputManager, CoroutineDispatcher coroutineDispatcher, SecureSettingsRepository secureSettingsRepository, StickyKeysLogger stickyKeysLogger) {
        this.inputManager = inputManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.stickyKeysLogger = stickyKeysLogger;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new StickyKeysRepositoryImpl$stickyKeys$1(this, null));
        StickyKeysRepositoryImpl$special$$inlined$map$1 stickyKeysRepositoryImpl$special$$inlined$map$1 = new StickyKeysRepositoryImpl$special$$inlined$map$1();
        stickyKeysRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        stickyKeysRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stickyKeys = FlowKt.flowOn(FlowKt.onEach(stickyKeysRepositoryImpl$special$$inlined$map$1, new StickyKeysRepositoryImpl$stickyKeys$3(this, null)), coroutineDispatcher);
        this.settingEnabled = FlowKt.flowOn(FlowKt.onEach(secureSettingsRepository.boolSetting(SETTING_KEY, false), new StickyKeysRepositoryImpl$settingEnabled$1(this, null)), coroutineDispatcher);
    }

    @Override // com.android.systemui.keyboard.stickykeys.data.repository.StickyKeysRepository
    public Flow getSettingEnabled() {
        return this.settingEnabled;
    }

    @Override // com.android.systemui.keyboard.stickykeys.data.repository.StickyKeysRepository
    public Flow getStickyKeys() {
        return this.stickyKeys;
    }
}
