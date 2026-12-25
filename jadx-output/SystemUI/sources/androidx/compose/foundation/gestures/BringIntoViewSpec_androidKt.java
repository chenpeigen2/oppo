package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BringIntoViewSpec_androidKt {
    private static final ProvidableCompositionLocal<BringIntoViewSpec> LocalBringIntoViewSpec = CompositionLocalKt.compositionLocalWithComputedDefaultOf(new BringIntoViewSpec_androidKt$$ExternalSyntheticLambda0());
    private static final BringIntoViewSpec PivotBringIntoViewSpec;

    public static BringIntoViewSpec $r8$lambda$lbSkQPMnOnyRphmzxrISs6Weab8(CompositionLocalAccessorScope compositionLocalAccessorScope) {
        return !((Context) compositionLocalAccessorScope.getCurrentValue(AndroidCompositionLocals_androidKt.getLocalContext())).getPackageManager().hasSystemFeature("android.software.leanback") ? BringIntoViewSpec.Companion.getDefaultBringIntoViewSpec$foundation() : PivotBringIntoViewSpec;
    }

    static {
        BringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1 bringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1 = new BringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1();
        VarHandle.storeStoreFence();
        PivotBringIntoViewSpec = bringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1;
    }

    public static final ProvidableCompositionLocal<BringIntoViewSpec> getLocalBringIntoViewSpec() {
        return LocalBringIntoViewSpec;
    }

    public static /* synthetic */ void getLocalBringIntoViewSpec$annotations() {
    }

    public static final BringIntoViewSpec getPivotBringIntoViewSpec() {
        return PivotBringIntoViewSpec;
    }

    public static /* synthetic */ void getPivotBringIntoViewSpec$annotations() {
    }
}
