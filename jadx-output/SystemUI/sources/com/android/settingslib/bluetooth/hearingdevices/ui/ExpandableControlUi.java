package com.android.settingslib.bluetooth.hearingdevices.ui;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ExpandableControlUi {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final List<Integer> VALID_SIDES = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{999, 0, 1, 3, 2});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void setControlExpandable(boolean z);

    void setControlExpanded(boolean z);

    void setVisible(boolean z);
}
