package com.android.settingslib.wifi;

import java.util.function.Consumer;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WifiUtils$Companion$queryWepAllowed$2$1$1 implements Consumer {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.$continuation.resumeWith(Result.m10817constructorimpl((Boolean) obj));
    }
}
