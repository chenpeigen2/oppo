package androidx.datastore.preferences.protobuf;

import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExtensionRegistryLite {
    public static final ExtensionRegistryLite EMPTY_REGISTRY_LITE;
    public static volatile ExtensionRegistryLite emptyRegistry;
    public Map extensionsByNumber;

    static {
        ExtensionRegistryLite extensionRegistryLite = new ExtensionRegistryLite();
        extensionRegistryLite.extensionsByNumber = Collections.EMPTY_MAP;
        VarHandle.storeStoreFence();
        EMPTY_REGISTRY_LITE = extensionRegistryLite;
    }

    public static ExtensionRegistryLite getEmptyRegistry() {
        ExtensionRegistryLite extensionRegistryLite;
        Class cls = Android.MEMORY_CLASS;
        ExtensionRegistryLite extensionRegistryLite2 = emptyRegistry;
        if (extensionRegistryLite2 != null) {
            return extensionRegistryLite2;
        }
        synchronized (ExtensionRegistryLite.class) {
            try {
                extensionRegistryLite = emptyRegistry;
                if (extensionRegistryLite == null) {
                    Class cls2 = ExtensionRegistryFactory.EXTENSION_REGISTRY_CLASS;
                    ExtensionRegistryLite extensionRegistryLite3 = null;
                    if (cls2 != null) {
                        try {
                            Class[] clsArr = new Class[0];
                            extensionRegistryLite3 = (ExtensionRegistryLite) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    extensionRegistryLite = extensionRegistryLite3 != null ? extensionRegistryLite3 : EMPTY_REGISTRY_LITE;
                    emptyRegistry = extensionRegistryLite;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return extensionRegistryLite;
    }

    public static void setEagerlyParseMessageSets(boolean z) {
    }

    public ExtensionRegistryLite getUnmodifiable() {
        ExtensionRegistryLite extensionRegistryLite = new ExtensionRegistryLite();
        if (this == EMPTY_REGISTRY_LITE) {
            extensionRegistryLite.extensionsByNumber = Collections.EMPTY_MAP;
            return extensionRegistryLite;
        }
        extensionRegistryLite.extensionsByNumber = Collections.unmodifiableMap(this.extensionsByNumber);
        return extensionRegistryLite;
    }
}
