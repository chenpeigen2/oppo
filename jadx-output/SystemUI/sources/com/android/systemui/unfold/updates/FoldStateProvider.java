package com.android.systemui.unfold.updates;

import com.android.systemui.unfold.util.CallbackController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface FoldStateProvider extends CallbackController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface FoldUpdatesListener {
        default void onFoldUpdate(int i) {
        }

        default void onHingeAngleUpdate(float f) {
        }

        default void onUnfoldedScreenAvailable() {
        }
    }
}
