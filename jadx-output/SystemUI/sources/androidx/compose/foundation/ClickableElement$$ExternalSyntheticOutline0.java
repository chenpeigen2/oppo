package androidx.compose.foundation;

import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElementSequence;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class ClickableElement$$ExternalSyntheticOutline0 {
    public static String m(int i, String str) {
        return (str + i).toString();
    }

    public static ValueElementSequence m(boolean z, ValueElementSequence valueElementSequence, String str, InspectorInfo inspectorInfo) {
        valueElementSequence.set(str, Boolean.valueOf(z));
        return inspectorInfo.getProperties();
    }

    public static ValueElementSequence m(float f, ValueElementSequence valueElementSequence, String str, InspectorInfo inspectorInfo) {
        valueElementSequence.set(str, Dp.m4512boximpl(f));
        return inspectorInfo.getProperties();
    }

    public static void m(float f, String str, StringBuilder sb) {
        sb.append((Object) Dp.m4516toStringimpl(f));
        sb.append(str);
    }
}
