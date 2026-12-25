package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DesktopPersistentRepositoriesOrBuilder extends MessageLiteOrBuilder {
    boolean containsDesktopRepoByUser(int i);

    @Deprecated
    Map<Integer, DesktopRepositoryState> getDesktopRepoByUser();

    int getDesktopRepoByUserCount();

    Map<Integer, DesktopRepositoryState> getDesktopRepoByUserMap();

    DesktopRepositoryState getDesktopRepoByUserOrDefault(int i, DesktopRepositoryState desktopRepositoryState);

    DesktopRepositoryState getDesktopRepoByUserOrThrow(int i);
}
