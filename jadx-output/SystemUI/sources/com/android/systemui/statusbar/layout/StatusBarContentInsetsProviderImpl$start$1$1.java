package com.android.systemui.statusbar.layout;

import com.android.systemui.StatusBarInsetsCommand;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarContentInsetsProviderImpl$start$1$1 implements StatusBarInsetsCommand.Callback {
    public /* synthetic */ StatusBarContentInsetsProviderImpl this$0;

    @Override // com.android.systemui.StatusBarInsetsCommand.Callback
    public final void onExecute(StatusBarInsetsCommand statusBarInsetsCommand, PrintWriter printWriter) {
        StatusBarContentInsetsProviderImpl.access$executeCommand(this.this$0, statusBarInsetsCommand, printWriter);
    }
}
