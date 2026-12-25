package com.oplus.systemui.statusbar.notification.stack;

import com.coui.appcompat.springchain.COUIGridSpringChain;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationStackScrollLayoutExtImpl$transCalculator$1 implements COUIGridSpringChain.TransCalculator {
    @Override // com.coui.appcompat.springchain.COUIGridSpringChain.TransCalculator
    public final float getTrans(float f, int i, int i2) {
        return f * (i == 0 ? 0.24f : 0.06f);
    }
}
