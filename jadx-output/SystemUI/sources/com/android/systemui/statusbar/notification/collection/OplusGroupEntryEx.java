package com.android.systemui.statusbar.notification.collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusGroupEntryEx extends OplusListEntryEx {
    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* bridge */ /* synthetic */ default String getEncryptionKey() {
        return super.getEncryptionKey();
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* synthetic */ boolean getHasBeShowed();

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* bridge */ /* synthetic */ default long getUpdateTime() {
        return super.getUpdateTime();
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    /* synthetic */ void setHasBeShowed(boolean z);
}
