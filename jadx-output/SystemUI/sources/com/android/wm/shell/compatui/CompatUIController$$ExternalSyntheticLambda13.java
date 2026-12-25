package com.android.wm.shell.compatui;

import android.app.TaskInfo;
import com.android.wm.shell.ShellTaskOrganizer;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda13 implements BiConsumer {
    public /* synthetic */ CompatUIController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f$0.onInitialReachabilityEduDismissed((TaskInfo) obj, (ShellTaskOrganizer.TaskListener) obj2);
    }
}
