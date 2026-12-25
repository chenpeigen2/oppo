package com.android.systemui.statusbar.notification.collection;

import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusListEntryEx extends BaseBinder {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TAG = "OplusListEntryEx";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TAG = "OplusListEntryEx";
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    default String getEncryptionKey() {
        return "";
    }

    boolean getHasBeShowed();

    default long getUpdateTime() {
        return 0L;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    void setHasBeShowed(boolean z);
}
