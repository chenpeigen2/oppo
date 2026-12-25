package com.oplus.systemui.notification.mediapanel.aon;

import com.oplusos.systemui.aod.mediapanel.AodMediaController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IAodMediaAonController {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void applyModeOrState(int i);

    void bindAodMediaController(AodMediaController aodMediaController);

    void onAodMediaVisibilityChanged(boolean z);

    void resetFaceGazeHEIfNeed();
}
