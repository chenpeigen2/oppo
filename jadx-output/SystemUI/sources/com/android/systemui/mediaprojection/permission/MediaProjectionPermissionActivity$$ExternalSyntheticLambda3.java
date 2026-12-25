package com.android.systemui.mediaprojection.permission;

import android.content.DialogInterface;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaProjectionPermissionActivity$$ExternalSyntheticLambda3 implements DialogInterface.OnCancelListener {
    public /* synthetic */ MediaProjectionPermissionActivity f$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        MediaProjectionPermissionActivity mediaProjectionPermissionActivity = this.f$0;
        List list = MediaProjectionPermissionActivity.DEFAULT_DISPLAY_BLACK_LIST;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_COMMON, "MediaProjectionPermissionActivity", "onDialogDismissedOrCancelled");
        }
        if (mediaProjectionPermissionActivity.isFinishing()) {
            return;
        }
        mediaProjectionPermissionActivity.finish();
    }
}
