package com.android.wm.shell.dagger;

import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.Lazy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WMShellBaseModule$$ExternalSyntheticLambda8 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopState f$0;

    public /* synthetic */ WMShellBaseModule$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        DesktopState desktopState = this.f$0;
        Lazy lazy = (Lazy) obj;
        switch (i) {
            case 0:
                return WMShellBaseModule.lambda$providesDesktopTasksController$9(desktopState, lazy);
            case 1:
                return WMShellBaseModule.lambda$provideDesktopUserRepositories$10(desktopState, lazy);
            case 2:
                return WMShellBaseModule.lambda$provideDesksOrganizer$11(desktopState, lazy);
            default:
                return WMShellBaseModule.lambda$providesDesktopMode$8(desktopState, lazy);
        }
    }
}
