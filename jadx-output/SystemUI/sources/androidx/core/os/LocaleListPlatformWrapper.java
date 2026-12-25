package androidx.core.os;

import android.os.LocaleList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocaleListPlatformWrapper implements LocaleListInterface {
    public LocaleList mLocaleList;

    public final boolean equals(Object obj) {
        return this.mLocaleList.equals(((LocaleListPlatformWrapper) ((LocaleListInterface) obj)).getLocaleList());
    }

    @Override // androidx.core.os.LocaleListInterface
    public Object getLocaleList() {
        return this.mLocaleList;
    }

    public final int hashCode() {
        return this.mLocaleList.hashCode();
    }

    public final String toString() {
        return this.mLocaleList.toString();
    }
}
