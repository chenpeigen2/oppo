package com.android.keyguard.mediator;

import com.android.systemui.unfold.SysUIUnfoldComponent;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenOnCoordinator$foldAodAnimationController$1 implements Function {
    public static final ScreenOnCoordinator$foldAodAnimationController$1 INSTANCE = new ScreenOnCoordinator$foldAodAnimationController$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((SysUIUnfoldComponent) obj).getFoldAodAnimationController();
    }
}
