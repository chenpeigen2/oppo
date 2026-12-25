package com.android.systemui.notetask;

import android.os.Build;
import java.util.function.BiConsumer;
import kotlin.Result;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskBubblesController$areBubblesAvailable$2$1$2 implements BiConsumer {
    public /* synthetic */ CoroutineScope $$this$withContext;
    public /* synthetic */ SafeContinuation $continuation;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        if (((Throwable) obj2) != null) {
            CoroutineScope coroutineScope = this.$$this$withContext;
            boolean z = Build.IS_DEBUGGABLE;
            Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
        }
        this.$continuation.resumeWith(Result.m10817constructorimpl(Boolean.valueOf(bool != null ? bool.booleanValue() : false)));
    }
}
