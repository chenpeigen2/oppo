package com.android.wm.shell.apptoweb.data;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AppToWebProtoOrBuilder extends MessageLiteOrBuilder {
    boolean containsAppToWebRepoByUser(int i);

    @Deprecated
    Map<Integer, AppToWebUserRepository> getAppToWebRepoByUser();

    int getAppToWebRepoByUserCount();

    Map<Integer, AppToWebUserRepository> getAppToWebRepoByUserMap();

    AppToWebUserRepository getAppToWebRepoByUserOrDefault(int i, AppToWebUserRepository appToWebUserRepository);

    AppToWebUserRepository getAppToWebRepoByUserOrThrow(int i);
}
