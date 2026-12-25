package com.android.wm.shell.pinnedlayer.phone;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PinnedLayerLogs {
    public static final PinnedLayerLogs INSTANCE = new PinnedLayerLogs();
    private static final String TAG = "PinnedLayer";

    private PinnedLayerLogs() {
    }

    public static final void logD$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOWING_LAYER;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static final void logV$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOWING_LAYER;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static final void logW$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOWING_LAYER;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }
}
