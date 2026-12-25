package com.android.systemui.screencapture.common.data.repository;

import android.os.UserHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenCaptureAppContentRepository {
    Flow appContentsFor(String str, UserHandle userHandle, int i, int i2, int i3);
}
