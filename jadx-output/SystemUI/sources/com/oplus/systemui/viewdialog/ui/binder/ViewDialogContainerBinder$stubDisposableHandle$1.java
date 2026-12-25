package com.oplus.systemui.viewdialog.ui.binder;

import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewDialogContainerBinder$stubDisposableHandle$1 implements DisposableHandle {
    public static final ViewDialogContainerBinder$stubDisposableHandle$1 INSTANCE = new ViewDialogContainerBinder$stubDisposableHandle$1();

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        LogUtil.i$default(LogUtil.TAG_QS, "ViewDialogContainerBinder", "the view dialogContainer is null!", null, 8);
    }
}
