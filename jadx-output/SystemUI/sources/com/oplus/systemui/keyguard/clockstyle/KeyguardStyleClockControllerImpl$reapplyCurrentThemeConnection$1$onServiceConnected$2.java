package com.oplus.systemui.keyguard.clockstyle;

import android.os.Handler;
import android.os.IBinder;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.wallpapers.aidl.IInspirationThemeApplyService;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2 implements Runnable {
    public /* synthetic */ String $pendingVersion;
    public /* synthetic */ IBinder $service;
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1$onServiceConnected$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $pendingVersion;
        public /* synthetic */ boolean $success;
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardStyleClockControllerImpl.access$handleReapplyCurrentThemeClockResult(this.this$0, this.$success, this.$pendingVersion);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        boolean zBooleanValue;
        IBinder iBinder = this.$service;
        if (iBinder == null) {
            KgdLogUtil.w("KeyguardStyleClockController", "invokeReapplyCurrentThemeClock: service is null");
            zBooleanValue = false;
        } else {
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(IInspirationThemeApplyService.Stub.asInterface(iBinder).reapplyCurrentThemeClock()));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            boolean z = objM10817constructorimpl instanceof Result.Failure;
            if (!z) {
                boolean zBooleanValue2 = ((Boolean) objM10817constructorimpl).booleanValue();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("invokeReapplyCurrentThemeClock: result=", "KeyguardStyleClockController-->", "SystemUi--Keyguard", zBooleanValue2);
                }
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("invokeReapplyCurrentThemeClock failed: ", "KeyguardStyleClockController", thM10818exceptionOrNullimpl);
            }
            Boolean bool = Boolean.FALSE;
            if (z) {
                objM10817constructorimpl = bool;
            }
            zBooleanValue = ((Boolean) objM10817constructorimpl).booleanValue();
        }
        Handler handler = this.this$0.mainHandler;
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        String str = this.$pendingVersion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = keyguardStyleClockControllerImpl;
        anonymousClass1.$success = zBooleanValue;
        anonymousClass1.$pendingVersion = str;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
