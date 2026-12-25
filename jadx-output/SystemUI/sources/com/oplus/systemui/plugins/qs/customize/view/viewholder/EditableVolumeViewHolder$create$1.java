package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.content.Context;
import com.oplus.systemui.plugins.qs.OplusQSSpecialModeProvider;
import com.oplus.systemui.qs.base.util.QsUserContextProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EditableVolumeViewHolder$create$1 implements QsUserContextProvider {
    public /* synthetic */ EditableVolumeViewHolder this$0;

    @Override // com.oplus.systemui.qs.base.util.QsUserContextProvider
    public Context getCurrentUserContext() {
        Context userContext = OplusQSSpecialModeProvider.Companion.getInstance().getUserContext();
        return userContext == null ? this.this$0.context : userContext;
    }
}
