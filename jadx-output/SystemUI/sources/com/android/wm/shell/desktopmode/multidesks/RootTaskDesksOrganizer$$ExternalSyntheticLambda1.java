package com.android.wm.shell.desktopmode.multidesks;

import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RootTaskDesksOrganizer$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ RootTaskDesksOrganizer f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(RootTaskDesksOrganizer.firstUnassignedDesk$lambda$4(this.f$0, (RootTaskDesksOrganizer.DeskRoot) obj));
    }
}
