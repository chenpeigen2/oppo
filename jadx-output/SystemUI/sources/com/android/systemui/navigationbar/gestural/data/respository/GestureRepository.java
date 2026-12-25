package com.android.systemui.navigationbar.gestural.data.respository;

import com.android.systemui.navigationbar.gestural.domain.TaskMatcher;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface GestureRepository {
    Object addGestureBlockedMatcher(TaskMatcher taskMatcher, Continuation continuation);

    StateFlow getGestureBlockedMatchers();

    Object removeGestureBlockedMatcher(TaskMatcher taskMatcher, Continuation continuation);
}
