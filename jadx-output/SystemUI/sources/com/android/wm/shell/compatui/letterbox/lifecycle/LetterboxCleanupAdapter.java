package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxDataKt;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.sysui.ShellInit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class LetterboxCleanupAdapter implements ShellTaskOrganizer.TaskVanishedListener {
    private final MixedLetterboxController letterboxController;
    private final TransactionSupplier transactionSupplier;

    public LetterboxCleanupAdapter(ShellInit shellInit, final ShellTaskOrganizer shellTaskOrganizer, TransactionSupplier transactionSupplier, MixedLetterboxController mixedLetterboxController) {
        this.transactionSupplier = transactionSupplier;
        this.letterboxController = mixedLetterboxController;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxCleanupAdapter.1
            @Override // java.lang.Runnable
            public final void run() {
                shellTaskOrganizer.addTaskVanishedListener(this);
            }
        }, this);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        this.letterboxController.destroyLetterboxSurface(LetterboxDataKt.letterboxKey(runningTaskInfo), transaction);
        transaction.apply();
        this.letterboxController.dump();
    }
}
