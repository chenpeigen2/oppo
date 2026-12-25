package com.android.systemui.statusbar.notification.data.repository;

import android.graphics.drawable.AnimatedVectorDrawable;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationAnimationRepository {
    private final Map<String, AnimationState> animationHistory = new LinkedHashMap();
    private final Map<String, AnimatedVectorDrawable> drawables = new LinkedHashMap();

    public final Map<String, AnimationState> getAnimationHistory() {
        return this.animationHistory;
    }

    public final Map<String, AnimatedVectorDrawable> getDrawables() {
        return this.drawables;
    }
}
