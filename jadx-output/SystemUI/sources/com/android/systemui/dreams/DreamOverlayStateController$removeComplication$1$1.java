package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayStateController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayStateController$removeComplication$1$1 implements Consumer {
    public static final DreamOverlayStateController$removeComplication$1$1 INSTANCE = new DreamOverlayStateController$removeComplication$1$1();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DreamOverlayStateController.Callback) obj).onComplicationsChanged();
    }
}
