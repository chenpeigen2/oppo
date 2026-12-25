package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda21 implements Function2 {
    public /* synthetic */ MessageVisualizerTemplate f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MessageVisualizerTemplate messageVisualizerTemplate = this.f$0;
        String str = this.f$1;
        int i = this.f$2;
        Modifier modifier = this.f$3;
        int i2 = this.f$4;
        int i3 = this.f$5;
        ((Integer) obj2).getClass();
        messageVisualizerTemplate.SuggestionText(str, i, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
