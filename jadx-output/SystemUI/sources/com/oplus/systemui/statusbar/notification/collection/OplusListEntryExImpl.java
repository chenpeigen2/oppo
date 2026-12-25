package com.oplus.systemui.statusbar.notification.collection;

import android.content.Context;
import com.android.systemui.statusbar.notification.collection.OplusListEntryEx;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusListEntryExImpl implements OplusListEntryEx {
    private PipelineEntry base;
    private final Context context;
    public boolean hasBeShowed;

    public OplusListEntryExImpl(Context context) {
        this.context = context;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    /* renamed from: bind, reason: merged with bridge method [inline-methods] */
    public void bind$1(PipelineEntry pipelineEntry) {
        setBase((Object) pipelineEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public /* bridge */ /* synthetic */ String getEncryptionKey() {
        return super.getEncryptionKey();
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public boolean getHasBeShowed() {
        return this.hasBeShowed;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public /* bridge */ /* synthetic */ long getUpdateTime() {
        return super.getUpdateTime();
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public void setHasBeShowed(boolean z) {
        this.hasBeShowed = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx, com.oplusos.systemui.common.BaseBinder
    public PipelineEntry getBase() {
        return this.base;
    }

    @Override // com.android.systemui.statusbar.notification.collection.OplusListEntryEx, com.oplusos.systemui.common.BaseBinder
    public void setBase(PipelineEntry pipelineEntry) {
        this.base = pipelineEntry;
    }
}
