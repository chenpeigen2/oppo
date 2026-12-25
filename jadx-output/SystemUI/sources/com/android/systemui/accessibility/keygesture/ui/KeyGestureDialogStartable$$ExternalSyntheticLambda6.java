package com.android.systemui.accessibility.keygesture.ui;

import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ SystemUIDialog f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SystemUIDialog systemUIDialog = this.f$0;
        KeyGestureDialogStartable.Companion companion = KeyGestureDialogStartable.Companion;
        systemUIDialog.cancel();
        return Unit.INSTANCE;
    }
}
