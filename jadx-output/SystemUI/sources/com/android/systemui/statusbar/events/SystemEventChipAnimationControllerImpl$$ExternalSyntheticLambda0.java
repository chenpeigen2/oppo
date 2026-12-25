package com.android.systemui.statusbar.events;

import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SystemEventChipAnimationControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SystemEventChipAnimationControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.f$0;
        return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().createSystemEventChipAnimationControllerEx(systemEventChipAnimationControllerImpl.context, systemEventChipAnimationControllerImpl.statusBarWindowController);
    }
}
