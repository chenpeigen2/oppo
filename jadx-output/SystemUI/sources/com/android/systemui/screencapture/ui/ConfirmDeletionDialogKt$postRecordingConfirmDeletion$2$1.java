package com.android.systemui.screencapture.ui;

import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConfirmDeletionDialogKt$postRecordingConfirmDeletion$2$1 implements Function1 {
    public /* synthetic */ ComponentSystemUIDialog $dialog;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$dialog.dismiss();
        return Unit.INSTANCE;
    }
}
