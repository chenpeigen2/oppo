package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface FlashlightEffectHost {
    void attach(View view);

    void updateProgress(float f, float f2, ProgressRenderMode progressRenderMode);
}
