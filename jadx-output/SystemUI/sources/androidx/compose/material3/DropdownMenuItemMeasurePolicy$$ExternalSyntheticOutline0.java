package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.util.ListUtilsKt;
import kotlin.KotlinNothingValueException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0 {
    public static boolean m(Composer composer) {
        composer.endNode();
        composer.endNode();
        return ComposerKt.isTraceInProgress();
    }

    public static KotlinNothingValueException m(String str) {
        ListUtilsKt.throwNoSuchElementException(str);
        return new KotlinNothingValueException();
    }

    public static int m(Placeable placeable, int i, int i2) {
        return (i - placeable.getHeight()) / i2;
    }
}
