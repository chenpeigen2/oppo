package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.node.Ref;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageAnimatedListItemVisibilityKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ Ref f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Ref ref = this.f$0;
        Function3 function3 = this.f$1;
        int i = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2049832233, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.message.AnimatedVisibilityAfterInitialComposition.<anonymous> (MessageAnimatedListItemVisibility.kt:124)");
        }
        Object value = ref.getValue();
        if (value == null) {
            composer.startReplaceGroup(707060569);
        } else {
            composer.startReplaceGroup(707060570);
            function3.invoke(value, composer, Integer.valueOf(i & 8));
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
