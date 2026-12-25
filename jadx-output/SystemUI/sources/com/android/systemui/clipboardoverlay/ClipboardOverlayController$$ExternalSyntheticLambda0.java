package com.android.systemui.clipboardoverlay;

import android.view.WindowInsets;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ ClipboardOverlayController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.onInsetsChanged((WindowInsets) obj, ((Integer) obj2).intValue());
    }
}
