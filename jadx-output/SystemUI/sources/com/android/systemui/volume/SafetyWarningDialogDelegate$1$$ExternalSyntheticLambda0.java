package com.android.systemui.volume;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SafetyWarningDialogDelegate$1$$ExternalSyntheticLambda0 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SystemUIDialog) obj).cancel();
    }
}
