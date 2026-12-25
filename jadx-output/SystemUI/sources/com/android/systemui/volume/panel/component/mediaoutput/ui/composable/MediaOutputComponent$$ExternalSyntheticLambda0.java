package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ MediaOutputComponent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        MediaOutputComponent mediaOutputComponent = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4074getButtono7Vup1c());
        SemanticsPropertiesKt.m4090setLiveRegionhR3wRGc(semanticsPropertyReceiver, LiveRegionMode.Companion.m4071getPolite0phEisY());
        MediaOutputComponent$$ExternalSyntheticLambda4 mediaOutputComponent$$ExternalSyntheticLambda4 = new MediaOutputComponent$$ExternalSyntheticLambda4(1);
        mediaOutputComponent$$ExternalSyntheticLambda4.f$0 = mediaOutputComponent;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, str, mediaOutputComponent$$ExternalSyntheticLambda4);
        return Unit.INSTANCE;
    }
}
