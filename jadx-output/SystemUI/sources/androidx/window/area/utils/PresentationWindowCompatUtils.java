package androidx.window.area.utils;

import android.annotation.SuppressLint;
import android.view.Window;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PresentationWindowCompatUtils {
    public static final PresentationWindowCompatUtils INSTANCE = new PresentationWindowCompatUtils();

    private PresentationWindowCompatUtils() {
    }

    @SuppressLint({"BanUncheckedReflection"})
    public final Window getWindowBeforeVendorApiLevel4(ExtensionWindowAreaPresentation extensionWindowAreaPresentation) throws SecurityException {
        Method method;
        Method[] methods = extensionWindowAreaPresentation.getClass().getMethods();
        int length = methods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = methods[i];
            if (Intrinsics.areEqual(method != null ? method.getName() : null, "getWindow") && Intrinsics.areEqual(method.getReturnType(), Window.class)) {
                break;
            }
            i++;
        }
        if (method == null) {
            return null;
        }
        return (Window) method.invoke(extensionWindowAreaPresentation, null);
    }
}
