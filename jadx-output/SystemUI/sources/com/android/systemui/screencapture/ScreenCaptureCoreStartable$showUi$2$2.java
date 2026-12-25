package com.android.systemui.screencapture;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCoreStartable$showUi$2$2 implements Function1 {
    public /* synthetic */ SystemUIDialog $dialog;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$dialog.dismiss();
        return Unit.INSTANCE;
    }
}
