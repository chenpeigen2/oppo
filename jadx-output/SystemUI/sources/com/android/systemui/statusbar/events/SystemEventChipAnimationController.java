package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SystemEventChipAnimationController extends SystemStatusAnimationCallback {
    void announceForAccessibility(String str);

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    /* bridge */ /* synthetic */ default Animator onHidePersistentDot() {
        return super.onHidePersistentDot();
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    Animator onSystemEventAnimationBegin();

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    Animator onSystemEventAnimationFinish(boolean z);

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    /* bridge */ /* synthetic */ default Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List list) {
        return super.onSystemStatusAnimationTransitionToPersistentDot(str, list);
    }

    void prepareChipAnimation(Function1 function1);

    void stop();
}
