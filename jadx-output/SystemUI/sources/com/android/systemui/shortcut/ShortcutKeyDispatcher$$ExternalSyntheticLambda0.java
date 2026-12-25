package com.android.systemui.shortcut;

import android.util.Log;
import com.oplus.splitscreen.SplitToggleHelper;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutKeyDispatcher$$ExternalSyntheticLambda0 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (SplitToggleHelper.getInstance().mDivider.isInSplitScreenMode()) {
            return;
        }
        Log.d("ShortcutKeyDispatcher", "not split screen mode !");
        SplitToggleHelper.getInstance().toggleSplitScreenMode(1);
    }
}
