package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WMShellModule$$ExternalSyntheticLambda4 implements Function {
    public /* synthetic */ Optional f$0;
    public /* synthetic */ Optional f$1;
    public /* synthetic */ DesksOrganizer f$2;
    public /* synthetic */ Transitions f$3;
    public /* synthetic */ DesktopState f$4;
    public /* synthetic */ ShellInit f$5;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return WMShellModule.lambda$provideDesktopBackNavTransitionObserver$1(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (DesktopUserRepositories) obj);
    }
}
