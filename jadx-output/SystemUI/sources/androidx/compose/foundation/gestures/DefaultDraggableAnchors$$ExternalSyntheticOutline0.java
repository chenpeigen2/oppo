package androidx.compose.foundation.gestures;

import androidx.compose.runtime.collection.MutableVector;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class DefaultDraggableAnchors$$ExternalSyntheticOutline0 {
    public static Object m(int i, MutableVector mutableVector) {
        return mutableVector.removeAt(mutableVector.getSize() - i);
    }

    public static int m(float[] fArr, int i, int i2) {
        return (Arrays.hashCode(fArr) + i) * i2;
    }

    public static Ref$ObjectRef m(Object obj) {
        ResultKt.throwOnFailure(obj);
        return new Ref$ObjectRef();
    }
}
