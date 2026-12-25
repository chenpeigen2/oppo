package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import com.android.systemui.privacy.PrivacyItem;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface SystemStatusAnimationCallback {
    default Animator onHidePersistentDot() {
        return null;
    }

    default Animator onSystemEventAnimationBegin() {
        return null;
    }

    default Animator onSystemEventAnimationFinish(boolean z) {
        return null;
    }

    default Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List<PrivacyItem> list) {
        return null;
    }
}
