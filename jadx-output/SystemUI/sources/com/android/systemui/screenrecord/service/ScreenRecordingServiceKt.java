package com.android.systemui.screenrecord.service;

import android.os.Looper;
import android.widget.Toast;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ScreenRecordingServiceKt {
    private static final String TAG = "ScreenRecordingService";

    public static final void access$showToast(ComponentService componentService, int i) {
        if (Looper.myLooper() != null) {
            Toast.makeText(componentService, i, 1).show();
        } else {
            BuildersKt.launch$default(componentService.getCoroutineScope(), null, null, new ScreenRecordingServiceKt$showToast$1(componentService, i, null), 3);
        }
    }
}
