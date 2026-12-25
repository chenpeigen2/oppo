package com.android.systemui.screenshot.policy;

import com.android.systemui.screenshot.data.model.DisplayContentModel;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CapturePolicy {
    Object check(DisplayContentModel displayContentModel, Continuation continuation);
}
