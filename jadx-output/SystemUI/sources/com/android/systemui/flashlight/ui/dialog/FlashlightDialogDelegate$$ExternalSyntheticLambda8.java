package com.android.systemui.flashlight.ui.dialog;

import com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashlightDialogDelegate$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ FlashlightSliderViewModel f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FlashlightSliderViewModel flashlightSliderViewModel = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        flashlightSliderViewModel.setFlashlightLevel(0);
        systemUIDialog.dismiss();
        return Unit.INSTANCE;
    }
}
