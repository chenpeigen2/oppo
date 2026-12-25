package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneContainerHapticsViewModel extends ExclusiveActivatable {
    private final Flow isShadePullHapticsRequired;
    private final MSDLPlayer msdlPlayer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SceneContainerHapticsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.viewmodel.SceneContainerHapticsViewModel$getRevealHaptics$1, reason: invalid class name */
    public final class AnonymousClass1 implements ContainerRevealHaptics {
    }

    public SceneContainerHapticsViewModel(SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, MSDLPlayer mSDLPlayer) {
        this.msdlPlayer = mSDLPlayer;
        this.isShadePullHapticsRequired = FlowKt.distinctUntilChanged(FlowKt.combine(shadeInteractor.isUserInteracting(), sceneInteractor.getTransitionStateFlow(), new SceneContainerHapticsViewModel$isShadePullHapticsRequired$1(this, null)));
    }

    public final ContainerRevealHaptics getRevealHaptics(HapticFeedback hapticFeedback) {
        return new AnonymousClass1();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Flow flow = this.isShadePullHapticsRequired;
        SceneContainerHapticsViewModel$playShadePullHaptics$3 sceneContainerHapticsViewModel$playShadePullHaptics$3 = new SceneContainerHapticsViewModel$playShadePullHaptics$3();
        sceneContainerHapticsViewModel$playShadePullHaptics$3.this$0 = this;
        VarHandle.storeStoreFence();
        SceneContainerHapticsViewModel$playShadePullHaptics$$inlined$filter$1$2 sceneContainerHapticsViewModel$playShadePullHaptics$$inlined$filter$1$2 = new SceneContainerHapticsViewModel$playShadePullHaptics$$inlined$filter$1$2();
        sceneContainerHapticsViewModel$playShadePullHaptics$$inlined$filter$1$2.$this_unsafeFlow = sceneContainerHapticsViewModel$playShadePullHaptics$3;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(sceneContainerHapticsViewModel$playShadePullHaptics$$inlined$filter$1$2, continuation);
        if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCollect = Unit.INSTANCE;
        }
        if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objCollect = Unit.INSTANCE;
        }
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
