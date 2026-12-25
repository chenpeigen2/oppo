package com.oplus.splitscreen;

import android.util.Log;
import android.widget.Toast;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitToggleHelper$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Toast f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Toast toast = this.f$0;
        switch (i) {
            case 0:
                if (toast != null) {
                    Log.d("SplitToggleHelper", "backgroundExecutor executeDelayed to cancel toast");
                    toast.cancel();
                    break;
                }
                break;
            default:
                toast.show();
                break;
        }
    }
}
