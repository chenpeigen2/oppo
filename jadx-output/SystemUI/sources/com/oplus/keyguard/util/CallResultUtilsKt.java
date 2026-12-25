package com.oplus.keyguard.util;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CallResultUtilsKt {
    public static final Bundle buildHandledResultAndReturn(Function1 function1) {
        Bundle bundle = new Bundle();
        function1.invoke(bundle);
        return markHandled(bundle);
    }

    public static final boolean isHandled(Bundle bundle) {
        return bundle.getBoolean("isHandled");
    }

    public static final Bundle markHandled(Bundle bundle) {
        bundle.putBoolean("isHandled", true);
        return bundle;
    }

    public static final <T> Bundle runAndReturnHandledResult(T t, Function1 function1) {
        Bundle bundle;
        if (t == null || (bundle = (Bundle) function1.invoke(t)) == null) {
            bundle = new Bundle();
        }
        return markHandled(bundle);
    }

    public static final <T> Bundle runAndReturnIfHandled(T t, Function1 function1) {
        Bundle bundle;
        if (t == null || (bundle = (Bundle) function1.invoke(t)) == null || !isHandled(bundle)) {
            return null;
        }
        return bundle;
    }

    public static final <T, K> T runAndReturnNull(K k, Function1 function1) {
        if (k == null) {
            return null;
        }
        function1.invoke(k);
        return null;
    }

    public static final <T> T runAndReturnNull(Function0 function0) {
        function0.invoke();
        return null;
    }

    public static final <T> Bundle buildHandledResultAndReturn(T t, Function2 function2) {
        Bundle bundle = new Bundle();
        function2.invoke(t, bundle);
        return markHandled(bundle);
    }

    public static final Bundle runAndReturnHandledResult(Function0 function0) {
        Bundle bundle = (Bundle) function0.invoke();
        if (bundle == null) {
            bundle = new Bundle();
        }
        return markHandled(bundle);
    }

    public static final Bundle runAndReturnIfHandled(Function0 function0) {
        Bundle bundle = (Bundle) function0.invoke();
        if (bundle == null || !isHandled(bundle)) {
            return null;
        }
        return bundle;
    }
}
