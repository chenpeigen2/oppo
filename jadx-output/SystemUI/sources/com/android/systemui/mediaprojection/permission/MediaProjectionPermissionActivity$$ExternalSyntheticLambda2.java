package com.android.systemui.mediaprojection.permission;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                MediaProjectionPermissionActivity mediaProjectionPermissionActivity = (MediaProjectionPermissionActivity) obj;
                List list = MediaProjectionPermissionActivity.DEFAULT_DISPLAY_BLACK_LIST;
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "MediaProjectionPermissionActivity", "onDialogDismissedOrCancelled");
                }
                if (!mediaProjectionPermissionActivity.isFinishing()) {
                    mediaProjectionPermissionActivity.finish();
                    break;
                }
                break;
            case 1:
                MediaProjectionPermissionActivity.$r8$lambda$FMhQR47ABU9uUA4J2sGJktlFOvo((MediaProjectionPermissionActivity) obj);
                break;
            case 2:
                List list2 = MediaProjectionPermissionActivity.DEFAULT_DISPLAY_BLACK_LIST;
                ((MediaProjectionPermissionActivity) obj).finish(0, null);
                break;
            default:
                ((SystemUIDialog) obj).show();
                break;
        }
    }
}
