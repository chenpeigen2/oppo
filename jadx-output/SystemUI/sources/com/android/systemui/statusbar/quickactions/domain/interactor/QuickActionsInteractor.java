package com.android.systemui.statusbar.quickactions.domain.interactor;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.statusbar.quickactions.data.repository.QuickActionChipsRepository;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionPanelModel;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class QuickActionsInteractor {
    public static final Companion Companion = new Companion();
    private static final Set<OverlayKey> MUTUALLY_EXCLUSIVE_OVERLAYS = SetsKt__SetsKt.setOf((Object[]) new OverlayKey[]{Overlays.QuickSettingsShade, Overlays.NotificationsShade});
    private final QuickActionChipsRepository repository;
    private final SceneInteractor sceneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QuickActionsInteractor(QuickActionChipsRepository quickActionChipsRepository, SceneInteractor sceneInteractor) {
        this.repository = quickActionChipsRepository;
        this.sceneInteractor = sceneInteractor;
    }

    public final void close() {
        this.repository.setActivePanel(null);
        this.sceneInteractor.hideOverlay(Overlays.QuickActions, "QuickActionChipsInteractor.close", null);
    }

    public final void expand(QuickActionPanelModel quickActionPanelModel) {
        Set<OverlayKey> currentOverlays = this.sceneInteractor.getTransitionState().getCurrentOverlays();
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentOverlays) {
            if (MUTUALLY_EXCLUSIVE_OVERLAYS.contains((OverlayKey) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            this.sceneInteractor.hideOverlay((OverlayKey) obj2, "Expanding QuickAction Overlay", null);
        }
        OverlayKey overlayKey = Overlays.QuickActions;
        if (currentOverlays.contains(overlayKey)) {
            this.sceneInteractor.instantlyHideOverlay(overlayKey, "Switching to different panel in the QuickAction Overlay");
        }
        this.repository.setActivePanel(quickActionPanelModel);
        this.sceneInteractor.showOverlay(overlayKey, "QuickActionChipsInteractor.expand", null);
    }

    public final QuickActionPanelModel getActivePanel() {
        Object value = this.repository.getActivePanel().getValue();
        TransitionState transitionState = this.sceneInteractor.getTransitionState();
        OverlayKey overlayKey = Overlays.QuickActions;
        if (!transitionState.isTransitioningFromOrTo(overlayKey) && !transitionState.getCurrentOverlays().contains(overlayKey)) {
            value = null;
        }
        return (QuickActionPanelModel) value;
    }

    public final void toggle(QuickActionPanelModel quickActionPanelModel) {
        if (Intrinsics.areEqual(quickActionPanelModel, getActivePanel())) {
            close();
        } else {
            expand(quickActionPanelModel);
        }
    }
}
