package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.personalcontext.ace.visualizer.templates.utils.TintableIcon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ MessageVisualizerTemplate f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ TintableIcon f$4;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MessageVisualizerTemplate messageVisualizerTemplate = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        String str3 = this.f$3;
        TintableIcon tintableIcon = this.f$4;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        messageVisualizerTemplate.MessageRowContent(str, str2, str3, tintableIcon, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i);
        return Unit.INSTANCE;
    }
}
