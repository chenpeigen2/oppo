package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import com.android.systemui.statusbar.notification.stack.AnimationProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusAnimationProperties extends AnimationProperties {
    @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
    public OplusAnimationFilter getAnimationFilter() {
        return new OplusAnimationFilter();
    }
}
