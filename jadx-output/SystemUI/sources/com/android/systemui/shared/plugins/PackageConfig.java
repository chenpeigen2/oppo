package com.android.systemui.shared.plugins;

import android.content.ComponentName;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PackageConfig {
    private final Set<ComponentName> privilegedComponents;
    private final Set<String> privilegedPackages;

    public PackageConfig(String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (String str : strArr) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
            if (componentNameUnflattenFromString != null) {
                linkedHashSet2.add(componentNameUnflattenFromString);
                linkedHashSet.add(componentNameUnflattenFromString.getPackageName());
            } else {
                linkedHashSet.add(str);
            }
        }
        this.privilegedPackages = linkedHashSet;
        this.privilegedComponents = linkedHashSet2;
    }

    public final boolean isPackagePrivileged(String str) {
        return this.privilegedPackages.contains(str);
    }

    public final boolean isPrivileged(ComponentName componentName) {
        return this.privilegedComponents.contains(componentName) || isPackagePrivileged(componentName.getPackageName());
    }
}
