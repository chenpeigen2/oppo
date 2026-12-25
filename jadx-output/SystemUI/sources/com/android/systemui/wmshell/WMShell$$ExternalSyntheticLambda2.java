package com.android.systemui.wmshell;

import android.graphics.Color;
import com.android.systemui.statusbar.CommandQueue;
import com.android.wm.shell.recents.RecentTasks;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WMShell$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((CommandQueue) obj2).onRecentsAnimationStateChanged(((Boolean) obj).booleanValue());
                break;
            default:
                ((RecentTasks) obj2).setTransitionBackgroundColor((Color) obj);
                break;
        }
    }
}
