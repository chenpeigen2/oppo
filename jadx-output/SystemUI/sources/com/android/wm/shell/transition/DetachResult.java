package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.os.Handler;
import android.window.WindowAnimationState;
import com.android.internal.infra.AndroidFuture;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DetachResult extends AndroidFuture<List<WindowAnimationState>> {
    public DetachResult(@NonNull List<WindowAnimationState> list) {
        super.complete(list);
    }

    @Deprecated
    public static DetachResult promise(@NonNull Handler handler) {
        DetachResult detachResult = new DetachResult();
        detachResult.setTimeoutHandler(handler);
        return detachResult;
    }

    private DetachResult() {
    }
}
