package com.android.systemui.bouncer.ui.viewmodel;

import com.android.compose.animation.scene.Back;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerUserActionsViewModel extends UserActionsViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BouncerUserActionsViewModel create();
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        Back back = Back.INSTANCE;
        OverlayKey overlayKey = Overlays.Bouncer;
        function1.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to(back, new UserActionResult.HideOverlay(overlayKey)), TuplesKt.to(Swipe.Companion.getDown(), new UserActionResult.HideOverlay(overlayKey))));
        return Unit.INSTANCE;
    }
}
