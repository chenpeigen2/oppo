package com.android.systemui.mediaprojection.appselector.data;

import android.content.ComponentName;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface RecentTaskLabelLoader {
    Object loadLabel(int i, ComponentName componentName, Continuation continuation);
}
