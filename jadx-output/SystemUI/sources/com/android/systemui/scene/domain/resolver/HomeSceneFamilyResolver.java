package com.android.systemui.scene.domain.resolver;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.domain.model.OcclusionStateModel;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.data.model.SceneStack;
import com.android.systemui.scene.data.model.SceneStackKt;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.shared.model.SceneFamilies;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HomeSceneFamilyResolver implements SceneResolver {
    private final CoroutineScope applicationScope;
    private final StateFlow resolvedScene;
    private final SceneKey targetFamily = SceneFamilies.Home;

    public HomeSceneFamilyResolver(CoroutineScope coroutineScope, DeviceEntryInteractor deviceEntryInteractor, KeyguardInteractor keyguardInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, PowerInteractor powerInteractor, SceneBackInteractor sceneBackInteractor) {
        this.applicationScope = coroutineScope;
        Flow[] flowArr = {keyguardOcclusionInteractor.getShowWhenLockedActivityInfo(), keyguardOcclusionInteractor.getOcclusionState(), keyguardEnabledInteractor.isKeyguardEnabled(), deviceEntryInteractor.getCanSwipeToEnter(), deviceEntryInteractor.isDeviceEntered(), deviceEntryInteractor.isUnlocked(), keyguardInteractor.isDreamingNotDozing(), keyguardInteractor.isAodAvailable(), powerInteractor.isAwake(), sceneBackInteractor.getBackStack()};
        HomeSceneFamilyResolver$special$$inlined$combine$1 homeSceneFamilyResolver$special$$inlined$combine$1 = new HomeSceneFamilyResolver$special$$inlined$combine$1();
        homeSceneFamilyResolver$special$$inlined$combine$1.$flows$inlined = flowArr;
        homeSceneFamilyResolver$special$$inlined$combine$1.receiver$inlined = this;
        VarHandle.storeStoreFence();
        SharingStarted eagerly = SharingStarted.Companion.getEagerly();
        this.resolvedScene = FlowKt.stateIn(homeSceneFamilyResolver$special$$inlined$combine$1, coroutineScope, eagerly, homeScene((OcclusionStateModel) keyguardOcclusionInteractor.getOcclusionState().getValue(), ((Boolean) keyguardEnabledInteractor.isKeyguardEnabled().getValue()).booleanValue(), (Boolean) deviceEntryInteractor.getCanSwipeToEnter().getValue(), ((Boolean) deviceEntryInteractor.isDeviceEntered().getValue()).booleanValue(), ((Boolean) deviceEntryInteractor.isUnlocked().getValue()).booleanValue(), false, false, true, (SceneStack) sceneBackInteractor.getBackStack().getValue()));
    }

    public static SceneKey homeScene(OcclusionStateModel occlusionStateModel, boolean z, Boolean bool, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, SceneStack sceneStack) {
        SceneKey sceneKey = z4 ? Scenes.Dream : occlusionStateModel == OcclusionStateModel.LEGACY_OCCLUDED_GENERIC ? Scenes.Occluded : null;
        if (sceneKey != null) {
            return sceneKey;
        }
        if (!z6 && z5) {
            return Scenes.Lockscreen;
        }
        if (!z) {
            return Scenes.Gone;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) && z2 && z3) {
            Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull(SceneStackKt.asIterable(sceneStack));
            SceneKey sceneKey2 = Scenes.Lockscreen;
            return Intrinsics.areEqual(objLastOrNull, sceneKey2) ? sceneKey2 : Scenes.Gone;
        }
        return Scenes.Lockscreen;
    }

    @Override // com.android.systemui.scene.domain.resolver.SceneResolver
    public StateFlow getResolvedScene() {
        return this.resolvedScene;
    }

    @Override // com.android.systemui.scene.domain.resolver.SceneResolver
    public SceneKey getTargetFamily() {
        return this.targetFamily;
    }
}
