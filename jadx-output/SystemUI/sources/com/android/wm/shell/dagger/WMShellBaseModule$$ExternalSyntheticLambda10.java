package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.back.BackAnimationBackground;
import com.android.wm.shell.back.ShellBackAnimationRegistry;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WMShellBaseModule$$ExternalSyntheticLambda10 implements Function {
    public /* synthetic */ ShellInit f$0;
    public /* synthetic */ ShellController f$1;
    public /* synthetic */ ShellExecutor f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ BackAnimationBackground f$4;
    public /* synthetic */ ShellCommandHandler f$5;
    public /* synthetic */ Transitions f$6;
    public /* synthetic */ Handler f$7;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return WMShellBaseModule.lambda$provideBackAnimationController$2(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (ShellBackAnimationRegistry) obj);
    }
}
