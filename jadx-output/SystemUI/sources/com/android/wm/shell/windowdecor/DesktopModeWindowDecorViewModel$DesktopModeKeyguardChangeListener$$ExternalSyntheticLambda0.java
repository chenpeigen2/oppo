package com.android.wm.shell.windowdecor;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((WindowDecorationWrapper) obj).onKeyguardStateChanged(this.f$0, this.f$1);
    }
}
