package androidx.core.flagging;

import android.os.flagging.AconfigPackage;
import android.os.flagging.AconfigStorageReadException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Flags {
    public static final Companion Companion = new Companion();
    private static final Map<String, AconfigPackage> aconfigCache = new ConcurrentHashMap();
    private static final Set<String> missingPackageCache = new CopyOnWriteArraySet();

    public static final boolean getBooleanFlagValue(String str, String str2) {
        return Companion.getBooleanFlagValue(str, str2);
    }

    public static final boolean getBooleanFlagValue(String str, String str2, boolean z) {
        return Companion.getBooleanFlagValue(str, str2, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getBooleanFlagValue(String str, String str2, boolean z) {
            AconfigPackage aconfigPackage;
            Map map = Flags.aconfigCache;
            map.getClass();
            Set set = Flags.missingPackageCache;
            set.getClass();
            if (map.containsKey(str)) {
                aconfigPackage = (AconfigPackage) map.get(str);
            } else if (set.contains(str)) {
                aconfigPackage = null;
            } else {
                try {
                    AconfigPackage aconfigPackageLoad = AconfigPackage.load(str);
                    map.put(str, aconfigPackageLoad);
                    aconfigPackage = aconfigPackageLoad;
                } catch (AconfigStorageReadException unused) {
                    set.add(str);
                }
            }
            return aconfigPackage != null ? aconfigPackage.getBooleanFlagValue(str2, z) : z;
        }

        public final boolean getBooleanFlagValue(String str, String str2) {
            return getBooleanFlagValue(str, str2, false);
        }
    }
}
