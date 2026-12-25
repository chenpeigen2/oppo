package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface PreservedDisplayOrBuilder extends MessageLiteOrBuilder {
    boolean containsPreservedDesktop(int i);

    int getActiveDeskId();

    @Deprecated
    Map<Integer, Desktop> getPreservedDesktop();

    int getPreservedDesktopCount();

    Map<Integer, Desktop> getPreservedDesktopMap();

    Desktop getPreservedDesktopOrDefault(int i, Desktop desktop);

    Desktop getPreservedDesktopOrThrow(int i);

    boolean hasActiveDeskId();
}
