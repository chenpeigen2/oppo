package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.wm.shell.windowdecor.viewholder.AppHandles;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AppHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Optional f$0;
    public /* synthetic */ AppHandlesViewModel$_appHandleBounds$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Optional optional = this.f$0;
        ((AppHandles) optional.get()).removeListener(this.f$1);
        return Unit.INSTANCE;
    }
}
