package com.oplus.systemui.notification.row.menupanel.overlay;

import android.view.View;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OverlayMenuPlacementAdapter {
    void animateCloneBack(View view, View view2);

    Object cloneCard(View view, ViewBlurProxy viewBlurProxy, Continuation continuation);

    long dismissPanelDurationMs();

    OverlayMenuPlacement getPlacement();

    boolean lockNsslScrolling();

    int panelBackgroundColor(View view);
}
