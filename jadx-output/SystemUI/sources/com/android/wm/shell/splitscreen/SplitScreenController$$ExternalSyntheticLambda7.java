package com.android.wm.shell.splitscreen;

import android.content.ComponentName;
import android.window.WindowContainerToken;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda7 implements Function {
    public /* synthetic */ ComponentName f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ WindowContainerToken f$2;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return SplitScreenController.lambda$startIntent$3(this.f$0, this.f$1, this.f$2, (RecentTasksController) obj);
    }
}
