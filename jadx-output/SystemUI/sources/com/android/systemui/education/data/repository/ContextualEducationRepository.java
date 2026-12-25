package com.android.systemui.education.data.repository;

import com.android.systemui.contextualeducation.GestureType;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ContextualEducationRepository {
    Flow getKeyboardShortcutTriggered();

    Flow readEduDeviceConnectionTime();

    Flow readGestureEduModelFlow(GestureType gestureType);

    void setUser(int i);

    Object updateEduDeviceConnectionTime(Function1 function1, Continuation continuation);

    Object updateGestureEduModel(GestureType gestureType, Function1 function1, Continuation continuation);
}
