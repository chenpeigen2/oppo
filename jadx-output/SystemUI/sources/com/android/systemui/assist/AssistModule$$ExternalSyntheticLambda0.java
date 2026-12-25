package com.android.systemui.assist;

import android.os.SystemClock;
import androidx.slice.Clock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AssistModule$$ExternalSyntheticLambda0 implements Clock {
    @Override // androidx.slice.Clock
    public final long currentTimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
