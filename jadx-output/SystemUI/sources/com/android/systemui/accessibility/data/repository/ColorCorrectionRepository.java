package com.android.systemui.accessibility.data.repository;

import android.os.UserHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ColorCorrectionRepository {
    Flow isEnabled(UserHandle userHandle);

    Object setIsEnabled(boolean z, UserHandle userHandle, Continuation continuation);
}
