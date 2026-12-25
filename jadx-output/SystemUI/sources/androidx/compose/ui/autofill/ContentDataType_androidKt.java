package androidx.compose.ui.autofill;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ContentDataType_androidKt {
    public static final ContentDataType ContentDataType(int i) {
        AndroidContentDataType androidContentDataType = new AndroidContentDataType();
        androidContentDataType.androidAutofillType = i;
        VarHandle.storeStoreFence();
        return androidContentDataType;
    }

    public static final int getDataType(ContentDataType contentDataType) {
        return ((AndroidContentDataType) contentDataType).androidAutofillType;
    }
}
