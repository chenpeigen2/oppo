package com.oplus.systemui.notification.base;

import com.android.systemui.CoreStartable;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.ShadeStateListener;
import dagger.Lazy;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPanelViewInteractor extends NotificationPanelViewExt implements CoreStartable, ShadeStateListener {
    private final MutableStateFlow _isVisibility;
    private final StateFlow isVisibility;
    public boolean lastPanelStateVisibility;
    public boolean lastPanelViewVisibility;
    private final Lazy shadeExpansionStateManager;

    public OplusPanelViewInteractor(Lazy lazy) {
        this.shadeExpansionStateManager = lazy;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isVisibility = MutableStateFlow;
        this.isVisibility = MutableStateFlow;
    }

    public final StateFlow isVisibility() {
        return this.isVisibility;
    }

    @Override // com.android.systemui.shade.ShadeStateListener
    public final void onPanelStateChanged(int i) {
        this.lastPanelStateVisibility = i != 0;
        updatePanelVisibility();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ((ShadeExpansionStateManager) this.shadeExpansionStateManager.get()).addStateListener(this);
    }

    @Override // com.oplus.systemui.notification.base.NotificationPanelViewExt
    public final void updatePanelViewVisibility(boolean z) {
        this.lastPanelViewVisibility = z;
        updatePanelVisibility();
    }

    public final void updatePanelVisibility() {
        boolean z = this.lastPanelViewVisibility || this.lastPanelStateVisibility;
        if (((Boolean) this._isVisibility.getValue()).booleanValue() != z) {
            this._isVisibility.setValue(Boolean.valueOf(z));
        }
    }
}
