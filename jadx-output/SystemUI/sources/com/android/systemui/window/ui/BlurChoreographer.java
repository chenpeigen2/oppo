package com.android.systemui.window.ui;

import com.android.systemui.window.shared.model.BlurEffect;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BlurChoreographer {
    void applyBlur(BlurEffect blurEffect);

    void clearOnBlurAppliedListener();

    void registerOnBlurAppliedListener(Function1 function1);

    void setPersistentEarlyWakeup(boolean z);
}
