package com.android.systemui;

import android.content.Context;
import com.android.systemui.settings.UserFileManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusSystemUiCrashAvoidDependencyEx {
    private final Lazy sysUiCrashHandler$delegate = LazyKt__LazyJVMKt.lazy(new OplusSystemUiCrashAvoidDependencyEx$$ExternalSyntheticLambda0());
    private final UserFileManager userFileManager;

    public OplusSystemUiCrashAvoidDependencyEx(Context context) {
    }

    public SysUiCrashHandlerEx getSysUiCrashHandler() {
        return (SysUiCrashHandlerEx) this.sysUiCrashHandler$delegate.getValue();
    }

    public UserFileManager getUserFileManager() {
        return this.userFileManager;
    }
}
