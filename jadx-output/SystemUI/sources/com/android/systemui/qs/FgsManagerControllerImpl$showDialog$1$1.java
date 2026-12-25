package com.android.systemui.qs;

import android.content.DialogInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.qs.FgsManagerController;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FgsManagerControllerImpl$showDialog$1$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ RecyclerView $recyclerView;
    public /* synthetic */ FgsManagerControllerImpl this$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        FgsManagerControllerImpl fgsManagerControllerImpl = this.this$0;
        fgsManagerControllerImpl.newChangesSinceDialogWasDismissed = false;
        Object obj = fgsManagerControllerImpl.lock;
        FgsManagerControllerImpl fgsManagerControllerImpl2 = this.this$0;
        RecyclerView recyclerView = this.$recyclerView;
        synchronized (obj) {
            fgsManagerControllerImpl2.dialog = null;
            recyclerView.setAdapter(null);
            fgsManagerControllerImpl2.updateAppItemsLocked(false);
        }
        Set<FgsManagerController.OnDialogDismissedListener> set = this.this$0.onDialogDismissedListeners;
        FgsManagerControllerImpl fgsManagerControllerImpl3 = this.this$0;
        for (FgsManagerController.OnDialogDismissedListener onDialogDismissedListener : set) {
            Executor executor = fgsManagerControllerImpl3.mainExecutor;
            FgsManagerControllerImpl$updateAppItems$4 fgsManagerControllerImpl$updateAppItems$4 = new FgsManagerControllerImpl$updateAppItems$4(2);
            fgsManagerControllerImpl$updateAppItems$4.this$0 = onDialogDismissedListener;
            VarHandle.storeStoreFence();
            executor.execute(fgsManagerControllerImpl$updateAppItems$4);
        }
    }
}
