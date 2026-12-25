package com.oplus.systemui.statusbar.notification.stack;

import android.os.Handler;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQsColorManagerEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SectionHeaderViewExImpl$qsColorStateObserver$1 implements OplusQsColorManagerEx.QsColorStateObserver {
    public /* synthetic */ SectionHeaderViewExImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.stack.SectionHeaderViewExImpl$qsColorStateObserver$1$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $qsColorState;
        public /* synthetic */ SectionHeaderViewExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "SectionHeaderViewExImpl", ListPopupWindow$$ExternalSyntheticOutline0.m(this.$qsColorState, "onQsColorStateChanged updateTextColor qsColorState: "), null, 8);
            this.this$0.updateSectionHeaderColor();
        }
    }

    @Override // com.android.systemui.qs.OplusQsColorManagerEx.QsColorStateObserver
    public final void onQsColorStateChanged(int i) {
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        SectionHeaderViewExImpl sectionHeaderViewExImpl = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$qsColorState = i;
        anonymousClass1.this$0 = sectionHeaderViewExImpl;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass1);
    }
}
