package com.android.systemui.statusbar.phone;

import android.os.Handler;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.doze.DozeLog;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.phone.ScrimController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DozeScrimController implements StatusBarStateController.StateListener {
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public boolean mDozing;
    public final Handler mHandler = new Handler();
    public DozeServiceHost.AnonymousClass1 mPulseCallback;
    public final AnonymousClass2 mPulseOut;
    public final AnonymousClass2 mPulseOutExtended;
    public int mPulseReason;
    public final AnonymousClass1 mScrimCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.DozeScrimController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements ScrimController.Callback {
        public /* synthetic */ DozeScrimController this$0;

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onCancelled() {
            this.this$0.pulseFinished();
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onDisplayBlanked() {
            DozeScrimController dozeScrimController = this.this$0;
            DozeLog dozeLog = dozeScrimController.mDozeLog;
            if (!dozeScrimController.mDozing) {
                dozeLog.tracePulseDropped("onDisplayBlanked - not dozing");
            } else if (dozeScrimController.mPulseCallback != null) {
                dozeLog.mLogger.logPulseStart(dozeScrimController.mPulseReason);
                dozeLog.mPulsing = true;
                dozeScrimController.mPulseCallback.onPulseStarted();
            }
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onFinished() {
            int i;
            DozeScrimController dozeScrimController = this.this$0;
            DozeParameters dozeParameters = dozeScrimController.mDozeParameters;
            Handler handler = dozeScrimController.mHandler;
            dozeScrimController.mDozeLog.mLogger.logPulseEvent("scrimCallback-onFinished", dozeScrimController.mDozing, DozeLog.reasonToString(dozeScrimController.mPulseReason));
            if (!dozeScrimController.mDozing || (i = dozeScrimController.mPulseReason) == 1 || i == 6) {
                return;
            }
            handler.postDelayed(dozeScrimController.mPulseOut, dozeParameters.getPulseVisibleDuration());
            handler.postDelayed(dozeScrimController.mPulseOutExtended, dozeParameters.getPulseVisibleDurationExtended());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.DozeScrimController$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DozeScrimController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    DozeScrimController dozeScrimController = this.this$0;
                    dozeScrimController.mHandler.removeCallbacks(dozeScrimController.mPulseOut);
                    this.this$0.mPulseOut.run();
                    break;
                default:
                    DozeScrimController dozeScrimController2 = this.this$0;
                    dozeScrimController2.mHandler.removeCallbacks(dozeScrimController2.mPulseOut);
                    DozeScrimController dozeScrimController3 = this.this$0;
                    dozeScrimController3.mHandler.removeCallbacks(dozeScrimController3.mPulseOutExtended);
                    DozeScrimController dozeScrimController4 = this.this$0;
                    DozeLog dozeLog = dozeScrimController4.mDozeLog;
                    dozeLog.mLogger.logPulseEvent("out", dozeScrimController4.mDozing, DozeLog.reasonToString(dozeScrimController4.mPulseReason));
                    DozeScrimController dozeScrimController5 = this.this$0;
                    if (dozeScrimController5.mDozing) {
                        dozeScrimController5.pulseFinished();
                        break;
                    }
                    break;
            }
        }
    }

    public DozeScrimController(DozeParameters dozeParameters, DozeLog dozeLog, StatusBarStateController statusBarStateController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScrimCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPulseOutExtended = anonymousClass2;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPulseOut = anonymousClass22;
        this.mDozeParameters = dozeParameters;
        statusBarStateController.addCallback(this);
        this.mDozeLog = dozeLog;
    }

    public ScrimController.Callback getScrimCallback() {
        return this.mScrimCallback;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        if (this.mDozing != z) {
            this.mDozeLog.mLogger.logDozingChanged(z);
        }
        setDozing(z);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
    }

    public final void pulseFinished() {
        if (this.mPulseCallback != null) {
            DozeLog dozeLog = this.mDozeLog;
            dozeLog.mLogger.logPulseFinish();
            dozeLog.mPulsing = false;
            this.mPulseCallback.onPulseFinished();
            this.mPulseCallback = null;
        }
    }

    @VisibleForTesting
    public void setDozing(boolean z) {
        if (this.mDozing == z) {
            return;
        }
        this.mDozing = z;
        if (z || this.mPulseCallback == null) {
            return;
        }
        this.mDozeLog.mLogger.logPulseEvent("cancel", z, DozeLog.reasonToString(this.mPulseReason));
        AnonymousClass2 anonymousClass2 = this.mPulseOut;
        Handler handler = this.mHandler;
        handler.removeCallbacks(anonymousClass2);
        handler.removeCallbacks(this.mPulseOutExtended);
        pulseFinished();
    }
}
