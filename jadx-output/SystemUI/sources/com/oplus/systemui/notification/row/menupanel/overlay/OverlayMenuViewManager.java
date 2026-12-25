package com.oplus.systemui.notification.row.menupanel.overlay;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface OverlayMenuViewManager {
    OverlayMenuViewPhase getPhase();

    void hide(boolean z, Function0 function0);

    void show(OverlayMenuShowRequest overlayMenuShowRequest);
}
