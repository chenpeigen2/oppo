package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import com.airbnb.lottie.LottieDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$1 implements Function1 {
    public /* synthetic */ VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$listener$1 $listener;
    public /* synthetic */ LottieDrawable $this_awaitFinish;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$this_awaitFinish.removeAnimatorListener(this.$listener);
        return Unit.INSTANCE;
    }
}
