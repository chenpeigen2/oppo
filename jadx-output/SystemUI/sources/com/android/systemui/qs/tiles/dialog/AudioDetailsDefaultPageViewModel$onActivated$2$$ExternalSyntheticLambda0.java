package com.android.systemui.qs.tiles.dialog;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AudioDetailsDefaultPageViewModel$onActivated$2$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((VolumeDialogStateModel) obj).getShouldShowA11ySlider());
    }
}
