package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DesktopRepositoryStateOrBuilder extends MessageLiteOrBuilder {
    boolean containsActiveDeskByUniqueDisplayId(String str);

    boolean containsDesktop(int i);

    boolean containsPackageStateByPackageName(String str);

    boolean containsPreservedDisplayByUniqueId(String str);

    @Deprecated
    Map<String, Integer> getActiveDeskByUniqueDisplayId();

    int getActiveDeskByUniqueDisplayIdCount();

    Map<String, Integer> getActiveDeskByUniqueDisplayIdMap();

    int getActiveDeskByUniqueDisplayIdOrDefault(String str, int i);

    int getActiveDeskByUniqueDisplayIdOrThrow(String str);

    @Deprecated
    Map<Integer, Desktop> getDesktop();

    int getDesktopCount();

    Map<Integer, Desktop> getDesktopMap();

    Desktop getDesktopOrDefault(int i, Desktop desktop);

    Desktop getDesktopOrThrow(int i);

    @Deprecated
    Map<String, PackageState> getPackageStateByPackageName();

    int getPackageStateByPackageNameCount();

    Map<String, PackageState> getPackageStateByPackageNameMap();

    PackageState getPackageStateByPackageNameOrDefault(String str, PackageState packageState);

    PackageState getPackageStateByPackageNameOrThrow(String str);

    @Deprecated
    Map<String, PreservedDisplay> getPreservedDisplayByUniqueId();

    int getPreservedDisplayByUniqueIdCount();

    Map<String, PreservedDisplay> getPreservedDisplayByUniqueIdMap();

    PreservedDisplay getPreservedDisplayByUniqueIdOrDefault(String str, PreservedDisplay preservedDisplay);

    PreservedDisplay getPreservedDisplayByUniqueIdOrThrow(String str);
}
