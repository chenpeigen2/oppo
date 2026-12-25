package com.android.systemui.window.ui;

import com.android.systemui.window.shared.model.BlurEffect;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NoopBlurChoreographer implements BlurChoreographer {
    @Override // com.android.systemui.window.ui.BlurChoreographer
    public void applyBlur(BlurEffect blurEffect) {
    }

    @Override // com.android.systemui.window.ui.BlurChoreographer
    public final void clearOnBlurAppliedListener() {
    }

    @Override // com.android.systemui.window.ui.BlurChoreographer
    public void registerOnBlurAppliedListener(Function1 function1) {
    }

    @Override // com.android.systemui.window.ui.BlurChoreographer
    public void setPersistentEarlyWakeup(boolean z) {
    }
}
