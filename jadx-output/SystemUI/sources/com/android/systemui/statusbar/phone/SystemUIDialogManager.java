package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.Dumpable;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.model.StateChange;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SystemUIDialogManager implements Dumpable {
    public static final StateChange SYSUI_STATE_DIALOG_SHOWING_FLAG = new StateChange().setFlag(32768, true);
    public final KeyguardViewController mKeyguardViewController;
    public final SysUIStateDisplaysInteractor mSysUIStateDisplaysInteractor;
    public final Set mDialogsShowing = new HashSet();
    public final Set mListeners = new HashSet();

    public SystemUIDialogManager(DumpManager dumpManager, KeyguardViewController keyguardViewController, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor) {
        dumpManager.registerDumpable(this);
        this.mKeyguardViewController = keyguardViewController;
        this.mSysUIStateDisplaysInteractor = sysUIStateDisplaysInteractor;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("listeners:");
        Iterator it = ((HashSet) this.mListeners).iterator();
        while (it.hasNext()) {
            printWriter.println("\t" + ((SystemUIDialogManagerExtKt$hideAffordancesRequest$1$callback$1) it.next()));
        }
        printWriter.println("dialogs tracked:");
        Iterator it2 = ((HashSet) this.mDialogsShowing).iterator();
        while (it2.hasNext()) {
            printWriter.println("\t" + ((Dialog) it2.next()));
        }
    }

    public final void setShowing(Dialog dialog, boolean z) {
        boolean zShouldHideAffordance = shouldHideAffordance();
        Set set = this.mDialogsShowing;
        if (z) {
            set.add(dialog);
        } else {
            set.remove(dialog);
        }
        if (zShouldHideAffordance != shouldHideAffordance()) {
            if (shouldHideAffordance()) {
                ((StatusBarKeyguardViewManager) this.mKeyguardViewController).hideAlternateBouncer(true);
            }
            Iterator it = ((HashSet) this.mListeners).iterator();
            while (it.hasNext()) {
                ChannelExt.INSTANCE.trySendWithFailureLogging(((SystemUIDialogManagerExtKt$hideAffordancesRequest$1$callback$1) it.next()).$$this$conflatedCallbackFlow, Boolean.valueOf(shouldHideAffordance()), "dialogHideAffordancesRequest", "updated state");
            }
        }
        this.mSysUIStateDisplaysInteractor.setFlagsExclusivelyToDisplays((Set) this.mDialogsShowing.stream().map(new SystemUIDialogManager$$ExternalSyntheticLambda0()).collect(Collectors.toSet()), SYSUI_STATE_DIALOG_SHOWING_FLAG);
    }

    public final boolean shouldHideAffordance() {
        return !this.mDialogsShowing.isEmpty();
    }
}
