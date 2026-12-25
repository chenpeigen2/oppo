package com.android.wm.shell.desktopmode;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ DesktopTasksController f$2;
    public /* synthetic */ WindowContainerTransaction f$3;
    public /* synthetic */ List f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ DisplayLayout f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DesktopTasksController.addOnDisplayDisconnectChanges$lambda$9(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (DesktopRepository) obj);
    }
}
