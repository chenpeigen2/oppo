package com.android.wm.shell.bubbles.logging;

import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.logging.DebugLogger;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BubbleProtoLog implements DebugLogger {
    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void d(String str, Object[] objArr, String str2) {
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void e(String str, Object[] objArr, String str2) {
        ProtoLog.e(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void i(String str, Object[] objArr, String str2) {
        ProtoLog.i(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void v(String str, Object[] objArr, String str2) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void w(String str, Object[] objArr, String str2) {
        ProtoLog.w(ShellProtoLogGroup.WM_SHELL_BUBBLES, str, Arrays.copyOf(objArr, objArr.length));
    }
}
