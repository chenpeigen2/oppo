package com.android.systemui.keyguard.dagger;

import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubBlurProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface GlanceableHubBlurComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        GlanceableHubBlurComponent create(KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder);
    }

    GlanceableHubBlurProvider getBlurProvider();
}
