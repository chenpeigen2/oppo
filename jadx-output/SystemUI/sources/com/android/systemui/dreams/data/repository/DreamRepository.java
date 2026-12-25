package com.android.systemui.dreams.data.repository;

import android.content.ComponentName;
import android.os.UserHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DreamRepository {
    Flow getDreamState();

    StateFlow getDreamSwitcherDialogShowing();

    Object setActiveDream(ComponentName componentName, UserHandle userHandle, Continuation continuation);

    void setSwitcherDialogShowing(boolean z);
}
