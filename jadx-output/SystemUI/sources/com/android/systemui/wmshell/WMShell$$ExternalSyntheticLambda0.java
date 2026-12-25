package com.android.systemui.wmshell;

import android.util.Log;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.splitscreen.SplitScreen;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WMShell$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WMShell f$0;

    public /* synthetic */ WMShell$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        WMShell wMShell = this.f$0;
        switch (i) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    Log.d("WMShell", "Reset disable_gesture_pip_animating on pip exit");
                    wMShell.mSysUiState.setFlag(17179869184L, false).commitUpdate();
                    break;
                }
                break;
            case 1:
                wMShell.initPip((Pip) obj);
                break;
            case 2:
                wMShell.initSplitScreen((SplitScreen) obj);
                break;
            case 3:
                wMShell.initOneHanded((OneHanded) obj);
                break;
            case 4:
                DesktopMode desktopMode = (DesktopMode) obj;
                WMShell.AnonymousClass16 anonymousClass16 = new WMShell.AnonymousClass16();
                anonymousClass16.this$0 = wMShell;
                VarHandle.storeStoreFence();
                desktopMode.addDeskChangeListener(anonymousClass16, wMShell.mSysUiMainExecutor);
                CommandQueue commandQueue = wMShell.mCommandQueue;
                WMShell.AnonymousClass17 anonymousClass17 = new WMShell.AnonymousClass17();
                anonymousClass17.val$desktopMode = desktopMode;
                VarHandle.storeStoreFence();
                commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass17);
                break;
            default:
                wMShell.initRecentTasks((RecentTasks) obj);
                break;
        }
    }
}
