package androidx.compose.runtime.composer;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface GroupSourceInformation {
    boolean getClosed();

    int getDataEndOffset();

    int getDataStartOffset();

    ArrayList<Object> getGroups();

    int getKey();

    String getSourceInformation();
}
