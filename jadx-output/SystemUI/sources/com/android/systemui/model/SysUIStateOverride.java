package com.android.systemui.model;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.table.TableLogBufferFactory;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SysUIStateOverride extends SysUiStateImpl {
    private final SysUiState defaultDisplayState;
    private final Function2 defaultFlagsChangedCallback;
    public final int displayId;
    public long lastSentFlags;
    private final StateChange override;
    private final SceneContainerPlugin sceneContainerPlugin;
    private final SysUIStateDispatcher stateDispatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SysUIStateOverride create(int i);
    }

    public SysUIStateOverride(int i, SceneContainerPlugin sceneContainerPlugin, DumpManager dumpManager, SysUiState sysUiState, SysUIStateDispatcher sysUIStateDispatcher, TableLogBufferFactory tableLogBufferFactory) {
        super(i, sceneContainerPlugin, dumpManager, sysUIStateDispatcher, tableLogBufferFactory);
        this.displayId = i;
        this.sceneContainerPlugin = sceneContainerPlugin;
        this.defaultDisplayState = sysUiState;
        this.stateDispatcher = sysUIStateDispatcher;
        this.override = new StateChange();
        this.lastSentFlags = sysUiState.getFlags();
        SysUIStateOverride$$ExternalSyntheticLambda0 sysUIStateOverride$$ExternalSyntheticLambda0 = new SysUIStateOverride$$ExternalSyntheticLambda0();
        sysUIStateOverride$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaultFlagsChangedCallback = sysUIStateOverride$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public final void commitUpdate() {
        if (getFlags() != this.lastSentFlags) {
            this.stateDispatcher.dispatchSysUIStateChange(getDisplayId(), getFlags());
            this.lastSentFlags = getFlags();
        }
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public final void destroy() {
        super.destroy();
        this.stateDispatcher.unregisterListener(new SysUIStateOverride$sam$com_android_systemui_model_SysUiState_SysUiStateCallback$0(this.defaultFlagsChangedCallback));
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public int getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public long getFlags() {
        StateChange stateChange = this.override;
        return (this.defaultDisplayState.getFlags() | stateChange.flagsToSet) & (~stateChange.flagsToClear);
    }

    @Override // com.android.systemui.model.SysUiStateImpl, com.android.systemui.model.SysUiState
    public SysUiState setFlag(long j, boolean z) {
        this.override.setFlag(j, SysUiStateKt.flagWithOptionalOverrides(j, z, getDisplayId(), this.sceneContainerPlugin));
        return this;
    }

    @Override // com.android.systemui.model.SysUiStateImpl
    public final void start() {
        super.start();
        this.stateDispatcher.registerListener(new SysUIStateOverride$sam$com_android_systemui_model_SysUiState_SysUiStateCallback$0(this.defaultFlagsChangedCallback));
    }
}
