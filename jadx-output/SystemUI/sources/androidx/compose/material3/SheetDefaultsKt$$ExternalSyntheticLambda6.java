package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SheetDefaultsKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                int iIntValue = num.intValue();
                composer.startReplaceGroup(-1280141503);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1280141503, iIntValue, -1, "androidx.compose.material3.BottomSheet.<anonymous> (SheetDefaults.kt:152)");
                }
                WindowInsets standardWindowInsets = BottomSheetDefaults.INSTANCE.getStandardWindowInsets(composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return standardWindowInsets;
            default:
                int iIntValue2 = num.intValue();
                composer.startReplaceGroup(725322197);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(725322197, iIntValue2, -1, "androidx.compose.material3.BottomSheetImpl.<anonymous> (SheetDefaults.kt:228)");
                }
                WindowInsets standardWindowInsets2 = BottomSheetDefaults.INSTANCE.getStandardWindowInsets(composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return standardWindowInsets2;
        }
    }
}
