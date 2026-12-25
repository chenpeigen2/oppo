package androidx.room.util;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KClassUtil {
    public static final <T, C> T findAndInstantiateDatabaseImpl(Class<C> cls, String str) {
        String name;
        String str2;
        Package r0 = cls.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strM = DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), StringsKt__StringsJVMKt.replace(canonicalName, '.', '_', false), str);
        try {
            if (name.length() == 0) {
                str2 = strM;
            } else {
                str2 = name + '.' + strM;
            }
            Class[] clsArr = new Class[0];
            return (T) Class.forName(str2, true, cls.getClassLoader()).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strM + " does not exist. Is Room annotation processor correctly configured?", e);
        } catch (IllegalAccessException e2) {
            KClassUtil$$ExternalSyntheticBUOutline0.m("Cannot access the constructor ", cls.getCanonicalName(), e2);
            return null;
        } catch (InstantiationException e3) {
            KClassUtil$$ExternalSyntheticBUOutline0.m("Failed to create an instance of ", cls.getCanonicalName(), e3);
            return null;
        }
    }
}
