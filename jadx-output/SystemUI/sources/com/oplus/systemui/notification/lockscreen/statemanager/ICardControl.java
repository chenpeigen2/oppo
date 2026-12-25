package com.oplus.systemui.notification.lockscreen.statemanager;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ICardControl {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    static /* synthetic */ void getViewTypeFlag$annotations() {
    }

    ExpandableView findSeedingView(String str);

    int getViewTypeFlag();

    void hide(int i, int i2, boolean z, String str);

    void show(int i, int i2, boolean z, String str);

    /* renamed from: switch */
    void mo10309switch(int i, int i2, boolean z, String str);

    default void updateViewStateToExtState(int i, List<Object> list) {
    }
}
