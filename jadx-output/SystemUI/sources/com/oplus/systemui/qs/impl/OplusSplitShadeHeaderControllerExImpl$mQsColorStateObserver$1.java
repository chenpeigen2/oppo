package com.oplus.systemui.qs.impl;

import android.os.Handler;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQsColorManagerEx;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSplitShadeHeaderControllerExImpl$mQsColorStateObserver$1 implements OplusQsColorManagerEx.QsColorStateObserver {
    public /* synthetic */ OplusSplitShadeHeaderControllerExImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.impl.OplusSplitShadeHeaderControllerExImpl$mQsColorStateObserver$1$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusSplitShadeHeaderControllerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            TintedIconManager tintedIconManager = this.this$0.iconManager;
            if (tintedIconManager != null) {
                OplusSplitShadeHeaderControllerExImpl oplusSplitShadeHeaderControllerExImpl = this.this$0;
                ViewGroup viewGroup = oplusSplitShadeHeaderControllerExImpl.splitStatusbar;
                if (viewGroup == null) {
                    viewGroup = null;
                }
                oplusSplitShadeHeaderControllerExImpl.applyDarkness(tintedIconManager, viewGroup.getContext());
            }
        }
    }

    @Override // com.android.systemui.qs.OplusQsColorManagerEx.QsColorStateObserver
    public final void onQsColorStateChanged(int i) {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusSplitShadeHeaderControllerExImpl", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onQsColorStateChanged updateTextColor qsColorState: "), null, 8);
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        OplusSplitShadeHeaderControllerExImpl oplusSplitShadeHeaderControllerExImpl = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = oplusSplitShadeHeaderControllerExImpl;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass1);
    }
}
