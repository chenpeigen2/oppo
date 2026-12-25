package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Optional;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WMShellModule$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ Transitions f$0;
    public /* synthetic */ ShellTaskOrganizer f$1;
    public /* synthetic */ Optional f$2;
    public /* synthetic */ DesktopWallpaperActivityTokenProvider f$3;
    public /* synthetic */ DisplayController f$4;
    public /* synthetic */ Optional f$5;
    public /* synthetic */ DesktopState f$6;
    public /* synthetic */ ShellInit f$7;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return WMShellModule.lambda$provideDesktopTasksTransitionObserver$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (DesktopUserRepositories) obj);
    }
}
