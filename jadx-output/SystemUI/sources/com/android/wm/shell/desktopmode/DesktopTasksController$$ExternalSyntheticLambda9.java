package com.android.wm.shell.desktopmode;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ DesktopTasksController f$2;
    public /* synthetic */ WindowContainerTransaction f$3;
    public /* synthetic */ DisplayLayout f$4;
    public /* synthetic */ DisplayLayout f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DesktopTasksController.onDisplayResolutionOrSizeChanging$lambda$11(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (DesktopRepository) obj);
    }
}
