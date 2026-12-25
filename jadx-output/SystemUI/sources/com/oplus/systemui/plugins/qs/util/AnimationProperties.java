package com.oplus.systemui.plugins.qs.util;

import android.util.ArrayMap;
import android.util.Property;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AnimationProperties {
    public long delay;
    public long duration;
    public Consumer mAnimationCancelAction;
    public Consumer mAnimationEndAction;
    public ArrayMap mInterpolatorMap;

    public AnimationProperties setAnimationCancelAction(Consumer<Property> consumer) {
        this.mAnimationCancelAction = consumer;
        return this;
    }

    public AnimationProperties setAnimationEndAction(Consumer<Property> consumer) {
        this.mAnimationEndAction = consumer;
        return this;
    }

    public AnimationProperties setDelay(long j) {
        this.delay = j;
        return this;
    }

    public AnimationProperties setDuration(long j) {
        this.duration = j;
        return this;
    }
}
