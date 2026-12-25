package androidx.compose.material3.internal;

import androidx.compose.runtime.Composer;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class TextFieldImplKt$$ExternalSyntheticOutline0 {
    public static StringBuilder m(String str, String str2, String str3, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
        sb.append(str3);
        return sb;
    }

    public static NoWhenBranchMatchedException m(Composer composer, int i) {
        composer.startReplaceGroup(i);
        composer.endReplaceGroup();
        return new NoWhenBranchMatchedException();
    }
}
