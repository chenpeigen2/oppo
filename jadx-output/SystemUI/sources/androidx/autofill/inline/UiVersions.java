package androidx.autofill.inline;

import android.app.slice.Slice;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class UiVersions {
    public static final Set UI_VERSIONS = new HashSet(Arrays.asList("androidx.autofill.inline.ui.version:v1"));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Content {
        Slice getSlice();
    }

    public static Set<String> getUiVersions() {
        return UI_VERSIONS;
    }
}
