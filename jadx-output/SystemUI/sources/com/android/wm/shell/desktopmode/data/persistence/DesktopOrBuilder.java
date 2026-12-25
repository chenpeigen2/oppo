package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DesktopOrBuilder extends MessageLiteOrBuilder {
    boolean containsTasksByTaskId(int i);

    int getDesktopId();

    @Deprecated
    int getDisplayId();

    @Deprecated
    Map<Integer, DesktopTask> getTasksByTaskId();

    int getTasksByTaskIdCount();

    Map<Integer, DesktopTask> getTasksByTaskIdMap();

    DesktopTask getTasksByTaskIdOrDefault(int i, DesktopTask desktopTask);

    DesktopTask getTasksByTaskIdOrThrow(int i);

    String getUniqueDisplayId();

    ByteString getUniqueDisplayIdBytes();

    int getZOrderedTasks(int i);

    int getZOrderedTasksCount();

    List<Integer> getZOrderedTasksList();

    boolean hasDesktopId();

    @Deprecated
    boolean hasDisplayId();

    boolean hasUniqueDisplayId();
}
