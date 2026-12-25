package com.android.systemui.communal.data.repository;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ContextualSetupRepository {
    Object complete(String str, Continuation continuation);

    Object dismiss(String str, Continuation continuation);

    Object incrementFailureCount(String str, Continuation continuation);

    Object reset(String str, Continuation continuation);

    Flow setupState(String str);

    /* renamed from: snooze-8Mi8wO0, reason: not valid java name */
    Object mo5580snooze8Mi8wO0(String str, long j, Continuation continuation);
}
