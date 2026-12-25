package androidx.compose.ui.internal;

import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InlineClassHelperKt {
    public static final void checkPrecondition(boolean z, Function0 function0) {
        if (z) {
            return;
        }
        throwIllegalStateException((String) function0.invoke());
    }

    public static final <T> T checkPreconditionNotNull(T t, Function0 function0) {
        if (t != null) {
            return t;
        }
        throw AndroidAutofill$$ExternalSyntheticOutline0.m((String) function0.invoke());
    }

    public static final void requirePrecondition(boolean z, Function0 function0) {
        if (z) {
            return;
        }
        throwIllegalArgumentException((String) function0.invoke());
    }

    public static final <T> T requirePreconditionNotNull(T t, Function0 function0) {
        if (t != null) {
            return t;
        }
        throwIllegalArgumentExceptionForNullCheck((String) function0.invoke());
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public static final void throwIllegalArgumentException(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final Void throwIllegalArgumentExceptionForNullCheck(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void throwIllegalStateException(String str) {
        throw new IllegalStateException(str);
    }

    public static final Void throwIllegalStateExceptionForNullCheck(String str) {
        throw new IllegalStateException(str);
    }

    public static final void throwIndexOutOfBoundsException(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void throwUnsupportedOperationException(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static final <T> T checkPreconditionNotNull(T t) {
        if (t != null) {
            return t;
        }
        throw AndroidAutofill$$ExternalSyntheticOutline0.m("Required value was null.");
    }
}
