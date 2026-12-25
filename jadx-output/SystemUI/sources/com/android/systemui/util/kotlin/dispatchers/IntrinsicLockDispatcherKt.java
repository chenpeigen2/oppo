package com.android.systemui.util.kotlin.dispatchers;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class IntrinsicLockDispatcherKt {
    public static final CoroutineDispatcher newIntrinsicLockFixedThreadPoolContext(int i, String str) {
        if (i >= 1) {
            return new IntrinsicLockDispatcher(i, i, 10L, TimeUnit.MILLISECONDS, str);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Expected at least one thread, but ", " specified"));
        return null;
    }
}
