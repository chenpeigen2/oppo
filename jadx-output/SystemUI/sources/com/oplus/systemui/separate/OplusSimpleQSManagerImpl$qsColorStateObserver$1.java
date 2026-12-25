package com.oplus.systemui.separate;

import android.os.Handler;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQsColorManagerEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSimpleQSManagerImpl$qsColorStateObserver$1 implements OplusQsColorManagerEx.QsColorStateObserver {
    public /* synthetic */ OplusSimpleQSManagerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.OplusSimpleQSManagerImpl$qsColorStateObserver$1$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ OplusSimpleQSManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.refreshColor();
        }
    }

    @Override // com.android.systemui.qs.OplusQsColorManagerEx.QsColorStateObserver
    public final void onQsColorStateChanged(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onQsColorStateChanged updateTextColor qsColorState: ", "OplusSimpleQSManagerImpl-->", "SystemUi--Notification");
        }
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        OplusSimpleQSManagerImpl oplusSimpleQSManagerImpl = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = oplusSimpleQSManagerImpl;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass2);
    }
}
