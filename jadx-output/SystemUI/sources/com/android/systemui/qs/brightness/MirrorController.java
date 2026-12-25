package com.android.systemui.qs.brightness;

import android.view.View;
import com.android.systemui.statusbar.policy.CallbackController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MirrorController extends CallbackController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BrightnessMirrorListener {
        void onBrightnessMirrorReinflated(View view);
    }

    ToggleSlider getToggleSlider();

    void hideMirror();

    default void hideMirrorDirect() {
    }

    void setLocationAndSize(View view);

    void showMirror();

    default void showMirror(View view) {
    }
}
