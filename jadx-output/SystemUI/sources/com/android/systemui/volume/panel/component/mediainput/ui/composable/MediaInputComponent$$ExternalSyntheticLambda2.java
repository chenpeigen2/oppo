package com.android.systemui.volume.panel.component.mediainput.ui.composable;

import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.volume.panel.component.mediainput.ui.viewmodel.MediaInputViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MediaInputComponent$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ MediaInputViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        MediaInputViewModel mediaInputViewModel = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4074getButtono7Vup1c());
        SemanticsPropertiesKt.m4090setLiveRegionhR3wRGc(semanticsPropertyReceiver, LiveRegionMode.Companion.m4071getPolite0phEisY());
        MediaInputComponent$$ExternalSyntheticLambda0 mediaInputComponent$$ExternalSyntheticLambda0 = new MediaInputComponent$$ExternalSyntheticLambda0(1);
        mediaInputComponent$$ExternalSyntheticLambda0.f$0 = mediaInputViewModel;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, str, mediaInputComponent$$ExternalSyntheticLambda0);
        return Unit.INSTANCE;
    }
}
