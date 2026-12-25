package androidx.media3.common;

import android.os.Bundle;
import com.google.common.base.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Format$$ExternalSyntheticLambda0 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString(Label.FIELD_LANGUAGE_INDEX);
        String string2 = bundle.getString(Label.FIELD_VALUE_INDEX);
        string2.getClass();
        return new Label(string, string2);
    }
}
