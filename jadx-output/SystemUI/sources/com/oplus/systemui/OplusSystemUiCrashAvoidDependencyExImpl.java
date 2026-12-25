package com.oplus.systemui;

import android.content.Context;
import com.android.systemui.OplusSystemUiCrashAvoidDependencyEx;
import com.android.systemui.settings.UserFileManager;
import com.oplus.systemui.avoidcrash.SysUiCrashHandlerExImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSystemUiCrashAvoidDependencyExImpl extends OplusSystemUiCrashAvoidDependencyEx {
    private final Context context;
    private final UserFileManager injectedUserFileManager;
    private final Lazy sysUiCrashHandler$delegate;
    private final UserFileManager userFileManager;

    public OplusSystemUiCrashAvoidDependencyExImpl(Context context, UserFileManager userFileManager) {
        super(context);
        this.context = context;
        this.injectedUserFileManager = userFileManager;
        this.sysUiCrashHandler$delegate = LazyKt__LazyJVMKt.lazy(new OplusSystemUiCrashAvoidDependencyExImpl$$ExternalSyntheticLambda0());
        this.userFileManager = userFileManager;
    }

    @Override // com.android.systemui.OplusSystemUiCrashAvoidDependencyEx
    public SysUiCrashHandlerExImpl getSysUiCrashHandler() {
        return (SysUiCrashHandlerExImpl) this.sysUiCrashHandler$delegate.getValue();
    }

    @Override // com.android.systemui.OplusSystemUiCrashAvoidDependencyEx
    public UserFileManager getUserFileManager() {
        return this.userFileManager;
    }
}
