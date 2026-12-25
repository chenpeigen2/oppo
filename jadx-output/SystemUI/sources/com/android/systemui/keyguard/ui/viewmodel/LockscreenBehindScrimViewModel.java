package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.keyguard.domain.interactor.AodDimInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenBehindScrimViewModel {
    public static final Companion Companion = new Companion();
    private final AodDimInteractor aodDimInteractor;
    private final State isVisible$delegate;
    private final SceneInteractor sceneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        LockscreenBehindScrimViewModel create();
    }

    public static boolean $r8$lambda$mOmmf0UqNYS2YvELfhMS4J7HuTg(LockscreenBehindScrimViewModel lockscreenBehindScrimViewModel) {
        return !TransitionState.isTransitioning$default(lockscreenBehindScrimViewModel.sceneInteractor.getTransitionState(), null, Scenes.Occluded, 1);
    }

    public LockscreenBehindScrimViewModel(AodDimInteractor aodDimInteractor, SceneInteractor sceneInteractor) {
        this.aodDimInteractor = aodDimInteractor;
        this.sceneInteractor = sceneInteractor;
        LockscreenBehindScrimViewModel$$ExternalSyntheticLambda0 lockscreenBehindScrimViewModel$$ExternalSyntheticLambda0 = new LockscreenBehindScrimViewModel$$ExternalSyntheticLambda0();
        lockscreenBehindScrimViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isVisible$delegate = SnapshotStateKt.derivedStateOf(lockscreenBehindScrimViewModel$$ExternalSyntheticLambda0);
    }

    public final float getAlpha() {
        return ColorUtils.compositeAlpha((int) (this.aodDimInteractor.getWallpaperDimAmount() * 255.0f), 51) / 255.0f;
    }

    public final boolean isVisible() {
        return ((Boolean) this.isVisible$delegate.getValue()).booleanValue();
    }
}
