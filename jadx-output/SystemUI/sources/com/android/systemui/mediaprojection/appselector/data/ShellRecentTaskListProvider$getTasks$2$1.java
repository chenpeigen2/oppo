package com.android.systemui.mediaprojection.appselector.data;

import java.util.List;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.coroutines.SafeContinuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShellRecentTaskListProvider$getTasks$2$1 implements Consumer {
    public /* synthetic */ SafeContinuation $continuation;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.$continuation.resumeWith(Result.m10817constructorimpl((List) obj));
    }
}
