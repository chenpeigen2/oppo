package com.android.systemui.desktop;

import com.android.wm.shell.desktopmode.api.DesktopMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DesktopModeRepository$desktopModeFlow$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DesktopMode f$0;
    public /* synthetic */ DesktopModeRepository$desktopModeFlow$1$1$deskChangeListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeDeskChangeListener(this.f$1);
        return Unit.INSTANCE;
    }
}
