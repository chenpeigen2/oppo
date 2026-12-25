package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.MessageLiteOrBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DesktopTaskOrBuilder extends MessageLiteOrBuilder {
    Rect getBoundsBeforeSnapOrMaximize();

    DesktopTaskState getDesktopTaskState();

    DesktopTaskTilingState getDesktopTaskTilingState();

    Rect getTaskBounds();

    int getTaskId();

    boolean hasBoundsBeforeSnapOrMaximize();

    boolean hasDesktopTaskState();

    boolean hasDesktopTaskTilingState();

    boolean hasTaskBounds();

    boolean hasTaskId();
}
