package com.android.systemui.volume.panel.component.anc;

import com.android.systemui.volume.panel.component.anc.ui.viewmodel.AncSettingViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class AncModule$Companion$provideVolumePanelUiComponent$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((AncSettingViewModel.Factory) this.receiver).create();
    }
}
