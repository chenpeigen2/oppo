package androidx.core.os;

import android.os.LocaleList;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocaleListCompat {
    public static final LocaleListCompat sEmptyLocaleList = wrap(new LocaleList(new Locale[0]));
    public LocaleListPlatformWrapper mImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class Api24Impl {
        public static LocaleList getAdjustedDefault() {
            return LocaleList.getAdjustedDefault();
        }

        public static LocaleList getDefault() {
            return LocaleList.getDefault();
        }
    }

    public static LocaleListCompat getAdjustedDefault() {
        return wrap(Api24Impl.getAdjustedDefault());
    }

    public static LocaleListCompat getDefault() {
        return wrap(Api24Impl.getDefault());
    }

    public static LocaleListCompat getEmptyLocaleList() {
        return sEmptyLocaleList;
    }

    public static LocaleListCompat wrap(LocaleList localeList) {
        LocaleListPlatformWrapper localeListPlatformWrapper = new LocaleListPlatformWrapper();
        localeListPlatformWrapper.mLocaleList = localeList;
        VarHandle.storeStoreFence();
        LocaleListCompat localeListCompat = new LocaleListCompat();
        localeListCompat.mImpl = localeListPlatformWrapper;
        VarHandle.storeStoreFence();
        return localeListCompat;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.mImpl.equals(((LocaleListCompat) obj).mImpl);
    }

    public final int hashCode() {
        return this.mImpl.mLocaleList.hashCode();
    }

    public final String toString() {
        return this.mImpl.mLocaleList.toString();
    }
}
