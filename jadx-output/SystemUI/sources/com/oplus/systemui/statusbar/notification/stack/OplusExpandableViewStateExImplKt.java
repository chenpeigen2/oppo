package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OplusExpandableViewStateExImplKt {
    public static final OplusPhysicsProperty toPhysicsProperty(AnimatableProperty animatableProperty, float f) {
        return OplusPhysicsPropertyCache.INSTANCE.getOrCreate(animatableProperty.getAnimatorTag(), animatableProperty.getProperty(), f);
    }
}
