package com.oplus.keyguard.folder;

import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBouncerLocationController$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusBouncerLocationController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ OplusBouncerLocationController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            PowerManager powerManager = this.this$0.powerManager;
            if (powerManager != null) {
                powerManager.userActivity(SystemClock.uptimeMillis(), false);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("User click bouncer change button, tag:", view.getTag(), "OplusBouncerLocationController-->", "SystemUi--Keyguard");
        }
        this.this$0.setBouncerPositionMode((String) view.getTag());
        this.this$0.updateBouncerPosition(true);
        this.this$0.updateButtonAlpha();
        Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
        OplusBouncerLocationController oplusBouncerLocationController = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = oplusBouncerLocationController;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass2);
    }
}
