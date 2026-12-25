package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.PageType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPopupKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.setValue(PageType.MAIN);
        return Unit.INSTANCE;
    }
}
