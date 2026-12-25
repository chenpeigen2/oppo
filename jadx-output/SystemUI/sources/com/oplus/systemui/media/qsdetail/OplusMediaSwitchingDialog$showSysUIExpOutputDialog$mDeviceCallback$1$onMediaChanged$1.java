package com.oplus.systemui.media.qsdetail;

import android.content.res.Resources;
import com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider;
import com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1 implements Runnable {
    public /* synthetic */ OplusThemeSystemUiDialog.ILifeCycleCallback $detailAdapter;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                ((OplusExpMediaOutputAdapter) this.$detailAdapter).refresh(false);
                break;
            case 1:
                ((OplusExpMediaOutputAdapter) this.$detailAdapter).refresh(false);
                break;
            default:
                ((OplusQSDetailDialogProvider) this.$detailAdapter).destroy(true);
                break;
        }
    }
}
