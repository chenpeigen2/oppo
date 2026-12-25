package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ Animatable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildersKt.launch$default(this.f$0, null, null, new VolumePanelRadioButtonsKt$VolumePanelRadioButtonBar$1$1$1$1(this.f$1, ((Integer) obj).intValue(), null), 3);
        return Unit.INSTANCE;
    }
}
