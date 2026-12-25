package com.android.systemui.keyguard.data.quickaffordance;

import java.util.List;
import java.util.Map;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardQuickAffordanceSelectionManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String FILE_NAME = "quick_affordance_selections";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String FILE_NAME = "quick_affordance_selections";
    }

    void clearSelections();

    Map<String, List<String>> getSelections();

    /* renamed from: getSelections */
    Flow mo5956getSelections();

    void setSelections(String str, List<String> list);
}
