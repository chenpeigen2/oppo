package com.oplus.systemui.qs.detail.flashlight;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.oplus.systemui.OplusVibrateHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.QsBgThread;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusFlashlightDetailCommandDispatcher implements FlashlightDetailCommandDispatcher {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusFlashlightDetailCmdDispatcher";
    private final OplusFlashlightDetailCommandDispatcher$bgHandler$1 bgHandler;
    private final FlashlightController flashlightController;
    private final AtomicInteger preparedSetFlashlightLevel;
    private final OplusVibrateHelper vibrateHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.flashlight.OplusFlashlightDetailCommandDispatcher$flushPendingLevelOnTrackingEnded$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusFlashlightDetailCommandDispatcher this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int andSet = this.this$0.preparedSetFlashlightLevel.getAndSet(-1);
            this.this$0.clearPendingLevelCommands();
            OplusFlashlightDetailCommandDispatcher.access$applyFlashlightLevelImmediately(this.this$0, andSet);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.systemui.qs.detail.flashlight.OplusFlashlightDetailCommandDispatcher$bgHandler$1] */
    public OplusFlashlightDetailCommandDispatcher(FlashlightController flashlightController, OplusVibrateHelper oplusVibrateHelper) {
        this.flashlightController = flashlightController;
        this.vibrateHelper = oplusVibrateHelper;
        final Looper threadLooper = QsBgThread.INSTANCE.getThreadLooper();
        this.bgHandler = new Handler(threadLooper) { // from class: com.oplus.systemui.qs.detail.flashlight.OplusFlashlightDetailCommandDispatcher$bgHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                OplusFlashlightDetailCommandDispatcher oplusFlashlightDetailCommandDispatcher = this.this$0;
                if (i == 1) {
                    oplusFlashlightDetailCommandDispatcher.setFlashlightEnableInternal(((Boolean) message.obj).booleanValue());
                } else if (i == 2) {
                    oplusFlashlightDetailCommandDispatcher.setFlashlightLevelInternal(message.arg1);
                } else {
                    if (i != 3) {
                        return;
                    }
                    oplusFlashlightDetailCommandDispatcher.setFlashlightLevelInternal(oplusFlashlightDetailCommandDispatcher.preparedSetFlashlightLevel.getAndSet(-1));
                }
            }
        };
        this.preparedSetFlashlightLevel = new AtomicInteger(-1);
    }

    public static final void access$applyFlashlightLevelImmediately(OplusFlashlightDetailCommandDispatcher oplusFlashlightDetailCommandDispatcher, int i) {
        if (i < 1) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "applyFlashlightLevelImmediately: level=", "OplusFlashlightDetailCmdDispatcher-->", "SystemUi--QuickSettings");
        }
        ((FlashlightControllerImpl) oplusFlashlightDetailCommandDispatcher.flashlightController).setFlashlightLevel(i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFlashlightEnableInternal(boolean z) {
        clearPendingLevelCommands();
        this.flashlightController.setFlashlightWithUsageTrack(z);
        if (z) {
            this.vibrateHelper.vibrate(TAG, 1, -1, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFlashlightLevelInternal(int i) {
        if (i < 1) {
            return;
        }
        if (hasMessages(3)) {
            this.preparedSetFlashlightLevel.set(i);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setFlashlightLevelInternal: level="), null, 8);
        OplusFlashlightDetailCommandDispatcher$bgHandler$1 oplusFlashlightDetailCommandDispatcher$bgHandler$1 = this.bgHandler;
        oplusFlashlightDetailCommandDispatcher$bgHandler$1.sendMessageDelayed(oplusFlashlightDetailCommandDispatcher$bgHandler$1.obtainMessage(3), 50L);
        ((FlashlightControllerImpl) this.flashlightController).setFlashlightLevel(i, true);
    }

    public final void clearPendingLevelCommands() {
        removeMessages(2);
        removeMessages(3);
        this.preparedSetFlashlightLevel.set(-1);
    }

    public final void flushPendingLevelOnTrackingEnded() {
        OplusFlashlightDetailCommandDispatcher$bgHandler$1 oplusFlashlightDetailCommandDispatcher$bgHandler$1 = this.bgHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oplusFlashlightDetailCommandDispatcher$bgHandler$1.post(anonymousClass1);
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightDetailCommandDispatcher
    public void setFlashlightEnable(boolean z) {
        removeMessages(1);
        obtainMessage(1, Boolean.valueOf(z)).sendToTarget();
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightDetailCommandDispatcher
    public void setFlashlightLevel(int i, Integer num) {
        if (num != null) {
            this.vibrateHelper.vibrate(TAG, num.intValue(), -1, 5);
        }
        Message messageObtainMessage = obtainMessage(2);
        messageObtainMessage.arg1 = i;
        sendMessage(messageObtainMessage);
    }
}
