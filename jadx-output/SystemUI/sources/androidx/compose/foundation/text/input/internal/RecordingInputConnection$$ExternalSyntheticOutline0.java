package androidx.compose.foundation.text.input.internal;

import android.util.Log;
import androidx.compose.ui.text.TextStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class RecordingInputConnection$$ExternalSyntheticOutline0 {
    public static void m(int i, String str, String str2) {
        Log.w(str2, str + i);
    }

    public static int m(TextStyle textStyle, int i, int i2) {
        return (textStyle.hashCode() + i) * i2;
    }
}
