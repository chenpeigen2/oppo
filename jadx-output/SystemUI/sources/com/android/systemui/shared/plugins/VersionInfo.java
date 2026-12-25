package com.android.systemui.shared.plugins;

import com.android.systemui.plugins.annotations.Dependencies;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.annotations.Requirements;
import com.android.systemui.plugins.annotations.Requires;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class VersionInfo {
    public static final Companion Companion = new Companion();
    public final int defaultVersion;
    public final boolean hasVersionInfo;
    private final Map<Class<?>, Version> versions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static void addClass(Map map, Class cls, boolean z) {
            if (map.containsKey(cls)) {
                return;
            }
            ProvidesInterface providesInterface = (ProvidesInterface) cls.getDeclaredAnnotation(ProvidesInterface.class);
            if (providesInterface != null) {
                map.put(cls, new Version(providesInterface.version(), true));
            }
            Requires requires = (Requires) cls.getDeclaredAnnotation(Requires.class);
            if (requires != null) {
                map.put(requires.target(), new Version(requires.version(), z));
            }
            Requirements requirements = (Requirements) cls.getDeclaredAnnotation(Requirements.class);
            if (requirements != null) {
                for (Requires requires2 : requirements.value()) {
                    map.put(requires2.target(), new Version(requires2.version(), z));
                }
            }
            DependsOn dependsOn = (DependsOn) cls.getDeclaredAnnotation(DependsOn.class);
            if (dependsOn != null) {
                Companion companion = VersionInfo.Companion;
                Class<?> clsTarget = dependsOn.target();
                companion.getClass();
                addClass(map, clsTarget, true);
            }
            Dependencies dependencies = (Dependencies) cls.getDeclaredAnnotation(Dependencies.class);
            if (dependencies != null) {
                for (DependsOn dependsOn2 : dependencies.value()) {
                    Companion companion2 = VersionInfo.Companion;
                    Class<?> clsTarget2 = dependsOn2.target();
                    companion2.getClass();
                    addClass(map, clsTarget2, true);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Version {
        public final boolean isRequired;
        public final int version;

        public Version(int i, boolean z) {
            this.version = i;
            this.isRequired = z;
        }

        public final Version copy(int i, boolean z) {
            return new Version(i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Version)) {
                return false;
            }
            Version version = (Version) obj;
            return this.version == version.version && this.isRequired == version.isRequired;
        }

        public final int getVersion() {
            return this.version;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isRequired) + (Integer.hashCode(this.version) * 31);
        }

        public String toString() {
            return "Version(version=" + this.version + ", isRequired=" + this.isRequired + ")";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VersionInfo(java.util.List<? extends java.lang.Class<?>> r6) {
        /*
            r5 = this;
            r5.<init>()
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 != 0) goto L5c
            java.util.Map r0 = kotlin.collections.MapsKt__MapsJVMKt.createMapBuilder()
            r2 = r6
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L15:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()
            java.lang.Class r3 = (java.lang.Class) r3
            com.android.systemui.shared.plugins.VersionInfo$Companion r4 = com.android.systemui.shared.plugins.VersionInfo.Companion
            r4.getClass()
            r4 = 0
            com.android.systemui.shared.plugins.VersionInfo.Companion.addClass(r0, r3, r4)
            goto L15
        L2b:
            java.util.Map r0 = kotlin.collections.MapsKt__MapsJVMKt.build(r0)
            r5.versions = r0
            boolean r2 = r0.isEmpty()
            r2 = r2 ^ 1
            r5.hasVersionInfo = r2
            java.lang.Object r6 = kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull(r6)
            java.lang.Class r6 = (java.lang.Class) r6
            if (r6 == 0) goto L58
            java.lang.Object r6 = r0.get(r6)
            com.android.systemui.shared.plugins.VersionInfo$Version r6 = (com.android.systemui.shared.plugins.VersionInfo.Version) r6
            if (r6 == 0) goto L51
            int r6 = r6.getVersion()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
        L51:
            if (r1 == 0) goto L58
            int r6 = r1.intValue()
            goto L59
        L58:
            r6 = -1
        L59:
            r5.defaultVersion = r6
            return
        L5c:
            java.lang.String r5 = "Must specify at least one class"
            okio.Path$$ExternalSyntheticBUOutline0.m(r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.plugins.VersionInfo.<init>(java.util.List):void");
    }

    public final void checkVersion(VersionInfo versionInfo) {
        Class<?> key;
        Version value;
        Version version;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(this.versions);
        Iterator<Map.Entry<Class<?>, Version>> it = versionInfo.versions.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                for (Map.Entry entry : mutableMap.entrySet()) {
                    Class cls = (Class) entry.getKey();
                    if (((Version) entry.getValue()).isRequired) {
                        throw new InvalidVersionException("Missing required dependency ".concat(cls.getSimpleName()), false, 0, 0);
                    }
                }
                return;
            }
            Map.Entry<Class<?>, Version> next = it.next();
            key = next.getKey();
            value = next.getValue();
            version = (Version) mutableMap.remove(key);
            if (version == null) {
                ProvidesInterface providesInterface = (ProvidesInterface) key.getDeclaredAnnotation(ProvidesInterface.class);
                version = providesInterface != null ? new Version(providesInterface.version(), false) : null;
                if (version == null) {
                    throw new InvalidVersionException(key.getSimpleName().concat(" does not provide an interface"), false, 0, 0);
                }
            }
        } while (version.getVersion() == value.getVersion());
        throw new InvalidVersionException(key, version.getVersion() < value.getVersion(), version.getVersion(), value.getVersion());
    }

    public final int getDefaultVersion() {
        return this.defaultVersion;
    }

    public final boolean getHasVersionInfo() {
        return this.hasVersionInfo;
    }

    public final <T> boolean hasClass(Class<T> cls) {
        return this.versions.containsKey(cls);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class InvalidVersionException extends RuntimeException {
        private final int actualVersion;
        private final int expectedVersion;
        private final boolean isTooNew;

        public InvalidVersionException(Class<?> cls, boolean z, int i, int i2) {
            this(cls.getSimpleName() + " expected version " + i + " but had " + i2, z, i, i2);
        }

        public final int getActualVersion() {
            return this.actualVersion;
        }

        public final int getExpectedVersion() {
            return this.expectedVersion;
        }

        public final boolean isTooNew() {
            return this.isTooNew;
        }

        public InvalidVersionException(String str, boolean z, int i, int i2) {
            super(str);
            this.isTooNew = z;
            this.expectedVersion = i;
            this.actualVersion = i2;
        }
    }

    public VersionInfo(Class<?> cls) {
        this((List<? extends Class<?>>) CollectionsKt__CollectionsJVMKt.listOf(cls));
    }
}
