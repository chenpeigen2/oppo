package com.android.systemui.notifications.ui.viewmodel;

import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.viewmodel.SceneContainerArea;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationsShadeOverlayActionsViewModel extends UserActionsViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        NotificationsShadeOverlayActionsViewModel create();
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        Swipe.Companion companion = Swipe.Companion;
        Swipe up = companion.getUp();
        OverlayKey overlayKey = Overlays.NotificationsShade;
        function1.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to(up, new UserActionResult.HideOverlay(overlayKey)), TuplesKt.to(Back.INSTANCE, new UserActionResult.HideOverlay(overlayKey)), TuplesKt.to(Swipe.Companion.m4914DownloWS4t8$default(companion, 0, null, SceneContainerArea.TopEdgeEndHalf.INSTANCE, 3), new UserActionResult.ShowOverlay(Overlays.QuickSettingsShade, new UserActionResult.ShowOverlay.HideCurrentOverlays.Some(overlayKey), 6))));
        return Unit.INSTANCE;
    }
}
