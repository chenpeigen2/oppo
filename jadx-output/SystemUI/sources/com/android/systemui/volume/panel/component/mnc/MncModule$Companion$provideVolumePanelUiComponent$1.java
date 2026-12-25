package com.android.systemui.volume.panel.component.mnc;

import com.android.systemui.volume.panel.component.mnc.ui.viewmodel.MncViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class MncModule$Companion$provideVolumePanelUiComponent$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((MncViewModel) this.receiver).setIsMncEnabled(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
