package com.android.systemui.keyboard.backlight.ui;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new KeyboardBacklightDialog(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), R.style.Theme_SystemUI_Dialog);
    }
}
