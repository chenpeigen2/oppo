package androidx.window.area.adapter;

import androidx.window.area.WindowAreaCapability;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowAreaAdapter {
    public static final WindowAreaAdapter INSTANCE = new WindowAreaAdapter();

    private WindowAreaAdapter() {
    }

    public final WindowAreaCapability.Status translate$window(int i, boolean z, int i2) {
        return i2 <= 3 ? WindowAreaAdapterApi3.INSTANCE.translate(i, z) : WindowAreaAdapterApi4.INSTANCE.translate(i);
    }
}
