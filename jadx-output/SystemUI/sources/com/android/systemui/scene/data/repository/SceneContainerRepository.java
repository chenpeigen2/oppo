package com.android.systemui.scene.data.repository;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.SceneDataSource;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneContainerRepository implements SceneDataSource {
    private final MutableStateFlow _transitionStateFlow;
    private final MutableIntState activeTransitionAnimationCount$delegate;
    private final List<ContentKey> allContentKeys;
    private final MutableState composedIdleScene$delegate;
    private final SceneDataSource dataSource;
    private final ObservableTransitionState.Idle defaultTransitionStateFlowValue;
    private final MutableState isAlternateBouncerVisible$delegate;
    private final MutableState isDeviceProvisioned$delegate;
    private final MutableState isDeviceUnlocked$delegate;
    private final MutableState isHeadsUpVisible$delegate;
    private final MutableState isRemoteUserInputOngoing$delegate;
    private final MutableState isSceneContainerUserInputOngoing$delegate;
    private final MutableState isSurfaceBehindAnimating$delegate;
    private final StateFlow transitionStateFlow;

    public SceneContainerRepository(CoroutineScope coroutineScope, SceneContainerConfig sceneContainerConfig, SceneDataSource sceneDataSource) {
        this.dataSource = sceneDataSource;
        this.allContentKeys = CollectionsKt___CollectionsKt.plus((Collection) sceneContainerConfig.getSceneKeys(), (Iterable) sceneContainerConfig.getOverlayKeys());
        Boolean bool = Boolean.FALSE;
        this.isRemoteUserInputOngoing$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isSceneContainerUserInputOngoing$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        ObservableTransitionState.Idle idle = new ObservableTransitionState.Idle(sceneContainerConfig.getInitialSceneKey(), 0);
        this.defaultTransitionStateFlowValue = idle;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._transitionStateFlow = MutableStateFlow;
        this.transitionStateFlow = FlowKt.stateIn(FlowKt.transformLatest(MutableStateFlow, new SceneContainerRepository$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.getEagerly(), idle);
        this.activeTransitionAnimationCount$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
        this.composedIdleScene$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.isDeviceProvisioned$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isDeviceUnlocked$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isAlternateBouncerVisible$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isHeadsUpVisible$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
        this.isSurfaceBehindAnimating$delegate = SnapshotStateKt.mutableStateOf(bool, SnapshotStateKt.structuralEqualityPolicy());
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        this.dataSource.changeScene(sceneKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
        this.dataSource.freezeAndAnimateToCurrentState();
    }

    public final int getActiveTransitionAnimationCount() {
        return ((SnapshotMutableIntStateImpl) this.activeTransitionAnimationCount$delegate).getIntValue();
    }

    public final List<ContentKey> getAllContentKeys() {
        return this.allContentKeys;
    }

    public final SceneKey getComposedIdleScene() {
        return (SceneKey) this.composedIdleScene$delegate.getValue();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public StateFlow getCurrentOverlays() {
        return this.dataSource.getCurrentOverlays();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public StateFlow getCurrentScene() {
        return this.dataSource.getCurrentScene();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public TransitionState getTransitionState() {
        return this.dataSource.getTransitionState();
    }

    public final StateFlow getTransitionStateFlow() {
        return this.transitionStateFlow;
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        this.dataSource.hideOverlay(overlayKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void instantlyTransitionTo(SceneKey sceneKey, Set<OverlayKey> set) {
        this.dataSource.instantlyTransitionTo(sceneKey, set);
    }

    public final boolean isAlternateBouncerVisible() {
        return ((Boolean) this.isAlternateBouncerVisible$delegate.getValue()).booleanValue();
    }

    public final boolean isDeviceProvisioned() {
        return ((Boolean) this.isDeviceProvisioned$delegate.getValue()).booleanValue();
    }

    public final boolean isDeviceUnlocked() {
        return ((Boolean) this.isDeviceUnlocked$delegate.getValue()).booleanValue();
    }

    public final boolean isHeadsUpVisible() {
        return ((Boolean) this.isHeadsUpVisible$delegate.getValue()).booleanValue();
    }

    public final boolean isRemoteUserInputOngoing() {
        return ((Boolean) this.isRemoteUserInputOngoing$delegate.getValue()).booleanValue();
    }

    public final boolean isSceneContainerUserInputOngoing() {
        return ((Boolean) this.isSceneContainerUserInputOngoing$delegate.getValue()).booleanValue();
    }

    public final boolean isSurfaceBehindAnimating() {
        return ((Boolean) this.isSurfaceBehindAnimating$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, TransitionKey transitionKey) {
        this.dataSource.replaceOverlay(overlayKey, overlayKey2, transitionKey);
    }

    public final void setActiveTransitionAnimationCount(int i) {
        ((SnapshotMutableIntStateImpl) this.activeTransitionAnimationCount$delegate).setIntValue(i);
    }

    public final void setAlternateBouncerVisible(boolean z) {
        this.isAlternateBouncerVisible$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setComposedIdleScene(SceneKey sceneKey) {
        this.composedIdleScene$delegate.setValue(sceneKey);
    }

    public final void setDeviceProvisioned(boolean z) {
        this.isDeviceProvisioned$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setDeviceUnlocked(boolean z) {
        this.isDeviceUnlocked$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setHeadsUpVisible(boolean z) {
        this.isHeadsUpVisible$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setRemoteUserInputOngoing(boolean z) {
        this.isRemoteUserInputOngoing$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setSceneContainerUserInputOngoing(boolean z) {
        this.isSceneContainerUserInputOngoing$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setSurfaceBehindAnimating(boolean z) {
        this.isSurfaceBehindAnimating$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setTransitionState(Flow flow) {
        this._transitionStateFlow.setValue(flow);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void showOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        this.dataSource.showOverlay(overlayKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void startTransitionImmediately(TransitionState.Transition transition) {
        this.dataSource.startTransitionImmediately(transition);
    }
}
