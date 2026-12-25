package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.IOplusExService;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.InputChannel;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import android.view.MotionEvent;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InputEventHelper {
    private static final String TAG = "InputEventHelper";
    private static IQuickLaunchEventCallback callback;
    private static IOplusExService exService;
    private static InputManager inputManager;
    private static Context mContext;
    public static int mDisplayId;
    private static InputEventReceiver mInputEventReceiver;
    private static InputMonitor mInputMonitor;
    public static boolean registered;
    public static final InputEventHelper INSTANCE = new InputEventHelper();
    private static final Lazy uiHandler$delegate = LazyKt__LazyJVMKt.lazy(new InputEventHelper$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface IQuickLaunchEventCallback {
        void onTouchCancel(MotionEvent motionEvent);

        void onTouchDown(MotionEvent motionEvent);

        void onTouchMove(MotionEvent motionEvent);

        void onTouchUp(MotionEvent motionEvent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SysUiInputEventReceiver extends InputEventReceiver {
        public SysUiInputEventReceiver(InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onInputEvent(android.view.InputEvent r8) {
            /*
                r7 = this;
                boolean r0 = r8 instanceof android.view.MotionEvent
                r1 = 0
                java.lang.String r2 = "InputEventHelper-->"
                java.lang.String r3 = "SystemUi--Keyguard"
                java.lang.String r4 = "Keyguard"
                if (r0 != 0) goto L31
                boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r0 == 0) goto L2d
                boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
                if (r0 == 0) goto L2d
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r4 = "onInputEvent  not MotionEvent "
                r0.<init>(r4)
                r0.append(r8)
                java.lang.String r0 = r0.toString()
                java.lang.String r0 = r2.concat(r0)
                android.util.Log.d(r3, r0)
            L2d:
                r7.finishInputEvent(r8, r1)
                return
            L31:
                r0 = r8
                android.view.MotionEvent r0 = (android.view.MotionEvent) r0
                int r5 = r0.getSource()
                r6 = 2
                r5 = r5 & r6
                if (r5 != 0) goto L62
                boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r0 == 0) goto L5e
                boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
                if (r0 == 0) goto L5e
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r4 = "onInputEvent not SOURCE_CLASS_POINTER "
                r0.<init>(r4)
                r0.append(r8)
                java.lang.String r0 = r0.toString()
                java.lang.String r0 = r2.concat(r0)
                android.util.Log.d(r3, r0)
            L5e:
                r7.finishInputEvent(r8, r1)
                return
            L62:
                boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r5 == 0) goto L78
                boolean r4 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
                if (r4 == 0) goto L78
                int r4 = r0.getAction()
                java.lang.String r5 = "onInputEvent  - "
                com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r4, r5, r2, r3)
            L78:
                int r2 = r0.getActionMasked()
                r3 = 1
                if (r2 == 0) goto Laf
                if (r2 == r3) goto La4
                r4 = 3
                if (r2 == r6) goto L99
                if (r2 == r4) goto L8e
                r4 = 5
                if (r2 == r4) goto Laf
                r1 = 6
                if (r2 == r1) goto La4
                r1 = 0
                goto Lb9
            L8e:
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper r1 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.INSTANCE
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper$uiHandler$2$1 r1 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.access$getUiHandler(r1)
                android.os.Message r1 = r1.obtainMessage(r6)
                goto Lb9
            L99:
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper r1 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.INSTANCE
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper$uiHandler$2$1 r1 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.access$getUiHandler(r1)
                android.os.Message r1 = r1.obtainMessage(r4)
                goto Lb9
            La4:
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper r1 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.INSTANCE
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper$uiHandler$2$1 r1 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.access$getUiHandler(r1)
                android.os.Message r1 = r1.obtainMessage(r3)
                goto Lb9
            Laf:
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper r2 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.INSTANCE
                com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper$uiHandler$2$1 r2 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.access$getUiHandler(r2)
                android.os.Message r1 = r2.obtainMessage(r1)
            Lb9:
                if (r1 == 0) goto Lc4
                android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r0)
                r1.obj = r0
                r1.sendToTarget()
            Lc4:
                r7.finishInputEvent(r8, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper.SysUiInputEventReceiver.onInputEvent(android.view.InputEvent):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputEventHelper$uiHandler$2$1 getUiHandler() {
        return (InputEventHelper$uiHandler$2$1) uiHandler$delegate.getValue();
    }

    public final void addEventListener(IQuickLaunchEventCallback iQuickLaunchEventCallback) {
        callback = iQuickLaunchEventCallback;
    }

    public final boolean getRegistered() {
        return registered;
    }

    public final void init(Context context) {
        mDisplayId = context.getDisplayId();
        mContext = context;
    }

    public final void registerKgdInputReceiver() throws RemoteException {
        boolean z;
        if (registered) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "InputEventHelper-->registerKgdInputReceiver  has registered");
                return;
            }
            return;
        }
        try {
            InputEventReceiver inputEventReceiver = mInputEventReceiver;
            if (inputEventReceiver != null) {
                inputEventReceiver.dispose();
                mInputEventReceiver = null;
            }
            InputMonitor inputMonitor = mInputMonitor;
            if (inputMonitor != null) {
                inputMonitor.dispose();
                mInputMonitor = null;
            }
            if (inputManager == null) {
                Context context = mContext;
                inputManager = context != null ? (InputManager) context.getSystemService(InputManager.class) : null;
            }
            InputManager inputManager2 = inputManager;
            if (inputManager2 != null) {
                mInputMonitor = inputManager2.monitorGestureInput("fp-quick-launch", mDisplayId);
            }
        } catch (RemoteException e) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "InputEventHelper-->".concat("Failing registerInputEvent:" + e));
            }
            z = false;
        }
        if (mInputMonitor == null) {
            throw new RemoteException("mInputMonitor is null");
        }
        InputMonitor inputMonitor2 = mInputMonitor;
        inputMonitor2.getClass();
        mInputEventReceiver = new SysUiInputEventReceiver(inputMonitor2.getInputChannel(), getUiHandler().getLooper());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "InputEventHelper-->registerKgdInputReceiver");
        }
        z = true;
        registered = z;
    }

    public final void setRegistered(boolean z) {
        registered = z;
    }

    public final void unregisterKgdInputReceiver(boolean z) {
        if (!registered) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "InputEventHelper-->unregisterKgdInputReceiver  has unregistered");
                return;
            }
            return;
        }
        try {
            try {
                InputEventReceiver inputEventReceiver = mInputEventReceiver;
                if (inputEventReceiver != null) {
                    inputEventReceiver.dispose();
                    mInputEventReceiver = null;
                }
                InputMonitor inputMonitor = mInputMonitor;
                if (inputMonitor != null) {
                    inputMonitor.dispose();
                    mInputMonitor = null;
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "InputEventHelper-->unregisterKgdInputReceiver");
                }
            } catch (RemoteException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "InputEventHelper-->".concat("Failing unregisterInputEvent:" + e));
                }
            }
            registered = false;
            getUiHandler().removeMessages(0);
            getUiHandler().removeMessages(1);
            getUiHandler().removeMessages(2);
            getUiHandler().removeMessages(3);
            if (z) {
                Message messageObtainMessage = getUiHandler().obtainMessage(2);
                long jUptimeMillis = SystemClock.uptimeMillis();
                messageObtainMessage.obj = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                messageObtainMessage.sendToTarget();
            }
        } catch (Throwable th) {
            registered = false;
            throw th;
        }
    }
}
