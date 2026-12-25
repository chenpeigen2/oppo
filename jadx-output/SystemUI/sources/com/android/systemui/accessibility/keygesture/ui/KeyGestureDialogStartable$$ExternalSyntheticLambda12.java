package com.android.systemui.accessibility.keygesture.ui;

import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda12 implements Function0 {
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate f$0;
    public /* synthetic */ KeyGestureConfirmInfo f$1;
    public /* synthetic */ SystemUIDialog f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyGestureDialogStartable.BaseDialogDelegate baseDialogDelegate = this.f$0;
        KeyGestureConfirmInfo keyGestureConfirmInfo = this.f$1;
        SystemUIDialog systemUIDialog = this.f$2;
        KeyGestureDialogStartable.Companion companion = KeyGestureDialogStartable.Companion;
        baseDialogDelegate.onPositiveButtonClick(keyGestureConfirmInfo);
        systemUIDialog.dismiss();
        return Unit.INSTANCE;
    }
}
