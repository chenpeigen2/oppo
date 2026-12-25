package androidx.window;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.window.core.ExtensionsUtil;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowSdkExtensions {
    public static final Companion Companion = new Companion(0);
    private static WindowSdkExtensionsDecorator decorator = EmptyDecoratorWindowSdk.INSTANCE;
    public final int extensionVersion = ExtensionsUtil.INSTANCE.getSafeVendorApiLevel();

    public static final WindowSdkExtensions getInstance() {
        return Companion.getInstance();
    }

    public int getExtensionVersion() {
        return this.extensionVersion;
    }

    public final void requireExtensionVersion$window(IntRange intRange) {
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int extensionVersion = getExtensionVersion();
        if (first > extensionVersion || extensionVersion > last) {
            StringBuilder sb = new StringBuilder("This API requires extension version ");
            sb.append(intRange);
            int extensionVersion2 = getExtensionVersion();
            sb.append(", but the device is on ");
            sb.append(extensionVersion2);
            throw new UnsupportedOperationException(sb.toString());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final WindowSdkExtensions getInstance() {
            return WindowSdkExtensions.decorator.decorate(new WindowSdkExtensions() { // from class: androidx.window.WindowSdkExtensions$Companion$getInstance$1
            });
        }

        public final void overrideDecorator(WindowSdkExtensionsDecorator windowSdkExtensionsDecorator) {
            WindowSdkExtensions.decorator = windowSdkExtensionsDecorator;
        }

        private Companion() {
        }
    }

    public final void requireExtensionVersion$window(int i) {
        if (getExtensionVersion() >= i) {
            return;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "This API requires extension version ", ", but the device is on ");
        sbM.append(getExtensionVersion());
        throw new UnsupportedOperationException(sbM.toString());
    }
}
