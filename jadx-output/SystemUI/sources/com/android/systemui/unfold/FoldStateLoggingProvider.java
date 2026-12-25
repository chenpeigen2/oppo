package com.android.systemui.unfold;

import com.android.systemui.statusbar.policy.CallbackController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface FoldStateLoggingProvider extends CallbackController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FoldStateLoggingListener {
        void onFoldUpdate(FoldStateChange foldStateChange);
    }
}
