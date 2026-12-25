package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardJankViewModel {
    private final Flow aodToLockscreenTransition;
    private final Flow goneToAodTransition;
    private final Flow goneToDozingTransition;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Flow lockscreenToAodTransition;
    private final Flow lockscreenToDozingTransition;

    public KeyguardJankViewModel(KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.AOD;
        Edge.ContentToState contentToStateCreate = companion.create(sceneKey, keyguardState);
        KeyguardState keyguardState2 = KeyguardState.GONE;
        this.goneToAodTransition = keyguardTransitionInteractor.transition(contentToStateCreate, companion.create(keyguardState2, keyguardState));
        SceneKey sceneKey2 = Scenes.Lockscreen;
        Edge.ContentToState contentToStateCreate2 = companion.create(sceneKey2, keyguardState);
        KeyguardState keyguardState3 = KeyguardState.LOCKSCREEN;
        this.lockscreenToAodTransition = keyguardTransitionInteractor.transition(contentToStateCreate2, companion.create(keyguardState3, keyguardState));
        this.aodToLockscreenTransition = keyguardTransitionInteractor.transition(companion.create(keyguardState, sceneKey2), companion.create(keyguardState, keyguardState3));
        KeyguardState keyguardState4 = KeyguardState.DOZING;
        this.lockscreenToDozingTransition = keyguardTransitionInteractor.transition(companion.create(sceneKey2, keyguardState4), companion.create(keyguardState3, keyguardState4));
        this.goneToDozingTransition = keyguardTransitionInteractor.transition(companion.create(sceneKey, keyguardState4), companion.create(keyguardState2, keyguardState4));
    }

    public final Flow getAodToLockscreenTransition() {
        return this.aodToLockscreenTransition;
    }

    public final Flow getGoneToAodTransition() {
        return this.goneToAodTransition;
    }

    public final Flow getGoneToDozingTransition() {
        return this.goneToDozingTransition;
    }

    public final Flow getLockscreenToAodTransition() {
        return this.lockscreenToAodTransition;
    }

    public final Flow getLockscreenToDozingTransition() {
        return this.lockscreenToDozingTransition;
    }
}
