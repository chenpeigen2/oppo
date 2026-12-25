package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ViewConfiguration f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ OffsetProvider f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ViewConfiguration viewConfiguration = this.f$0;
        long j = this.f$1;
        boolean z = this.f$2;
        Modifier modifier = this.f$3;
        OffsetProvider offsetProvider = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1365123137, iIntValue, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)");
            }
            ProvidedValue providedValueProvides = CompositionLocalsKt.getLocalViewConfiguration().provides(viewConfiguration);
            AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda6 androidSelectionHandles_androidKt$$ExternalSyntheticLambda6 = new AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda6();
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda6.f$0 = j;
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda6.f$1 = z;
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda6.f$2 = modifier;
            androidSelectionHandles_androidKt$$ExternalSyntheticLambda6.f$3 = offsetProvider;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1260045569, true, androidSelectionHandles_androidKt$$ExternalSyntheticLambda6, composer, 54), composer, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
