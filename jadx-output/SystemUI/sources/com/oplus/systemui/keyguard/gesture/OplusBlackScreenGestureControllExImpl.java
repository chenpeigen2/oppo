package com.oplus.systemui.keyguard.gesture;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.hardware.input.OplusInputManager;
import android.os.Handler;
import android.os.IOplusExService;
import android.os.Looper;
import android.os.Message;
import android.os.OplusGestureMonitorManager;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusBlackScreenGestureControllEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.OCDMessageQueue;
import com.oplus.dispatch.QueueAttr;
import com.oplus.dispatch.QueueManager;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.subdisplay.OplusPuttUtils;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.touchnode.OplusTouchNodeManager;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBlackScreenGestureControllExImpl extends OplusBlackScreenGestureControllEx implements DeviceStateController.StateChangedListener {
    private static final String BLACK_GESTURE_QUEUE_NAME = "BlackGestureQueue";
    public static final Companion Companion = new Companion();
    private static final String FEATURE_LCD_TP = "oplus.lcd.first.tp.last.support";
    private static final String FEATURE_PROXIMITY_UNDER_LCD = "oplus.proximity.under.lcd";
    private static final String GESTURE_STATE_CLOSE = "0";
    private static final String KEY_AOD_MEDIA_SUPPORT = "aod_media_support";
    private static final String REASON_ON_STATE_CHANGED = "onStateChanged";
    private static final String SPLIT_POINT = ",";
    private static final String SPLIT_X_Y = ":";
    private static final String TAG = "OplusBlackScreenGestureControllExImpl";
    private final CopyOnWriteArrayList<OplusBlackScreenGestureCallback> callbacks;
    public int checkCount;
    public Context context;
    private String coordinateFromObserver;
    public int curGestureMode;
    public volatile int curTapGestureMode;
    public OplusBlackScreenGestureDoubleTapController doubleTapController;
    private IOplusExService exManager;
    private final OplusGestureMonitorManager.OnGestureWithCoordsObserver gestureWithCoordsObserver;
    private final Lazy handlerWrapper$delegate;
    public boolean hasFeatureGestureProximity;
    public boolean hasFeatureLcdTp;
    public boolean hasProximityUnderLcdFeature;
    public boolean hasResetConfigForFoldDevice;
    private final Lazy isAodFullScreenSingleTapScreenOnAllowed$delegate;
    public boolean isInitialized;
    private Method isLockDeviceModeMethod;
    private AtomicBoolean isRegisterSensor;
    public boolean isStateNotConsume;
    public volatile int lastNodeDisableState;
    private OplusBlackScreenGestureEvent lastSingleTapEvent;
    private LockPatternUtils mLockPatternUtils;
    private final Lazy mainHandler$delegate;
    private Object oplusActivityTaskManager;
    private final Runnable reInflateAction;
    private final Runnable requestGestureWhenDeviceFolded;
    public float samePointDistanceSquare;
    public boolean screenOff;
    public boolean screenOffGestureRegistered;
    public boolean screenWakefulnessInit;
    private OplusBlackScreenGestureControllExImpl$sensorListener$1 sensorListener;
    private SensorManager sensorManager;
    private PowerManager.WakeLock wakeLock;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;
    private WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HandlerWrapper {
        private ThreadHandler asyncHandler;
        private OCDMessageQueue messageQueue;
        public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

        public final Boolean hasCallbacks(Runnable runnable) {
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                return Boolean.valueOf(threadHandler.hasCallbacks(runnable));
            }
            return null;
        }

        public final void insureBlackGestureThreadAlive() {
            ThreadHandler threadHandler = this.asyncHandler;
            if ((threadHandler != null ? threadHandler.getOcdMessageQueue() : null) == null) {
                LogUtil.i$default(LogUtil.TAG_AOD, OplusBlackScreenGestureControllExImpl.TAG, "insureBlackGestureThreadAlive, create BlackGestureThread", null, 8);
                synchronized (this) {
                    ThreadHandler threadHandler2 = this.asyncHandler;
                    if ((threadHandler2 != null ? threadHandler2.getOcdMessageQueue() : null) != null) {
                        return;
                    }
                    LogUtil.i$default(LogUtil.TAG_AOD, OplusBlackScreenGestureControllExImpl.TAG, "initBlackGestureThread", null, 8);
                    OCDMessageQueue oCDMessageQueueMessageQueueCreate = QueueManager.messageQueueCreate(OplusBlackScreenGestureControllExImpl.BLACK_GESTURE_QUEUE_NAME, QueueAttr.QUEUE_SERIAL_TIME, (DispatchQueue) null);
                    this.messageQueue = oCDMessageQueueMessageQueueCreate;
                    if (oCDMessageQueueMessageQueueCreate != null) {
                        this.asyncHandler = this.this$0.new ThreadHandler(oCDMessageQueueMessageQueueCreate);
                    }
                }
            }
        }

        public final Message obtainMessage(int i) {
            Message messageObtainMessage;
            ThreadHandler threadHandler = this.asyncHandler;
            return (threadHandler == null || (messageObtainMessage = threadHandler.obtainMessage(i)) == null) ? new Message() : messageObtainMessage;
        }

        public final void post(Runnable runnable) {
            insureBlackGestureThreadAlive();
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.post(runnable);
            }
        }

        public final void postDelayed(Runnable runnable, long j) {
            insureBlackGestureThreadAlive();
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.postDelayed(runnable, j);
            }
        }

        public final void removeCallbacks(Runnable runnable) {
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.removeCallbacks(runnable);
            }
        }

        public final void removeMessages(int i) {
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.removeMessages(i);
            }
        }

        public final void runOnBlackGestureThread(Runnable runnable) {
            insureBlackGestureThreadAlive();
            if (KeyguardThreadUtil.Companion.canRunOnCurrentThread(this.asyncHandler)) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        public final void sendEmptyMessage() {
            insureBlackGestureThreadAlive();
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.sendEmptyMessage(10011);
            }
        }

        public final void sendEmptyMessageDelayed() {
            insureBlackGestureThreadAlive();
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.sendEmptyMessageDelayed(10016, 1000L);
            }
        }

        public final void sendMessage(Message message) {
            insureBlackGestureThreadAlive();
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.sendMessage(message);
            }
        }

        public final void sendMessageDelayed(Message message, long j) {
            insureBlackGestureThreadAlive();
            ThreadHandler threadHandler = this.asyncHandler;
            if (threadHandler != null) {
                threadHandler.sendMessageDelayed(message, j);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MessageData {
        public int closeType;
        public boolean enableWriteNode;
        public int requestType;
        public int requireWakeLock;

        public MessageData(int i, int i2, int i3, boolean z) {
            this.enableWriteNode = z;
            this.closeType = i;
            this.requireWakeLock = i2;
            this.requestType = i3;
        }

        public final MessageData copy(boolean z, int i, int i2, int i3) {
            return new MessageData(i, i2, i3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MessageData)) {
                return false;
            }
            MessageData messageData = (MessageData) obj;
            return this.enableWriteNode == messageData.enableWriteNode && this.closeType == messageData.closeType && this.requireWakeLock == messageData.requireWakeLock && this.requestType == messageData.requestType;
        }

        public final int getCloseType() {
            return this.closeType;
        }

        public final boolean getEnableWriteNode() {
            return this.enableWriteNode;
        }

        public final int getRequestType() {
            return this.requestType;
        }

        public final int getRequireWakeLock() {
            return this.requireWakeLock;
        }

        public final int hashCode() {
            return Integer.hashCode(this.requestType) + MonoSpline$$ExternalSyntheticOutline0.m(this.requireWakeLock, MonoSpline$$ExternalSyntheticOutline0.m(this.closeType, Boolean.hashCode(this.enableWriteNode) * 31, 31), 31);
        }

        public final void setCloseType(int i) {
            this.closeType = i;
        }

        public final void setEnableWriteNode(boolean z) {
            this.enableWriteNode = z;
        }

        public final void setRequestType(int i) {
            this.requestType = i;
        }

        public final void setRequireWakeLock(int i) {
            this.requireWakeLock = i;
        }

        public String toString() {
            boolean z = this.enableWriteNode;
            return TimerSpan$$ExternalSyntheticOutline0.m(this.requireWakeLock, this.requestType, ", requestType=", ")", OplusLockIconView$$ExternalSyntheticOutline0.m("MessageData(enableWriteNode=", this.closeType, ", closeType=", ", requireWakeLock=", z));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ThreadHandler extends OCDHandler {
        public ThreadHandler(OCDMessageQueue oCDMessageQueue) {
            super(oCDMessageQueue);
        }

        public void handleMessage(Message message) {
            Object obj = message.obj;
            MessageData messageData = obj instanceof MessageData ? (MessageData) obj : null;
            int i = message.what;
            if (i == 10009) {
                OplusBlackScreenGestureControllExImpl.access$handleSensorMsg(OplusBlackScreenGestureControllExImpl.this, messageData != null && messageData.getRequireWakeLock() == 1, 10009, (messageData == null || messageData.getEnableWriteNode()) ? false : true);
            } else if (i == 10010) {
                OplusBlackScreenGestureControllExImpl.access$handleSensorMsg(OplusBlackScreenGestureControllExImpl.this, messageData != null && messageData.getRequireWakeLock() == 1, 10010, messageData != null && messageData.getEnableWriteNode());
            } else if (i == 10014) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusBlackScreenGestureControllExImpl-->handleMessage MSG_WRITE_GESTURE_NODE_ENABLE");
                }
                Object obj2 = message.obj;
                MessageData messageData2 = obj2 instanceof MessageData ? (MessageData) obj2 : null;
                OplusBlackScreenGestureControllExImpl.access$writeGestureNodeFile(OplusBlackScreenGestureControllExImpl.this, messageData2 != null ? messageData2.getEnableWriteNode() : false, messageData2 != null ? messageData2.getCloseType() : 0, messageData2 != null ? messageData2.getRequestType() : 3);
            } else if (i == 10016) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusBlackScreenGestureControllExImpl-->handleMessage MSG_REGISTER_SENOR");
                }
                boolean zHasEnableCallback = OplusBlackScreenGestureControllExImpl.this.hasEnableCallback();
                OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl = OplusBlackScreenGestureControllExImpl.this;
                if (zHasEnableCallback) {
                    OplusBlackScreenGestureControllExImpl.access$registerSensor(oplusBlackScreenGestureControllExImpl);
                } else {
                    oplusBlackScreenGestureControllExImpl.unregisterSensor();
                }
            }
            super.handleMessage(message);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl$init$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:110:0x0215  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0218  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x015f  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0184  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x0187  */
        /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r0v30 */
        /* JADX WARN: Type inference failed for: r0v32 */
        /* JADX WARN: Type inference failed for: r0v53 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 614
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl.AnonymousClass1.run():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl$onEnableChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC20721 implements Runnable {
        public /* synthetic */ boolean $forceUpdate;
        public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusBlackScreenGestureControllExImpl.access$checkUpdateRegisterScreenOffGestureStatus(this.this$0, this.$forceUpdate);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl$requestGestureMode$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC20731 implements Runnable {
        public /* synthetic */ int $mode;
        public /* synthetic */ String $reason;
        public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

        /* JADX WARN: Removed duplicated region for block: B:9:0x0015 A[PHI: r0
  0x0015: PHI (r0v6 boolean) = (r0v4 boolean), (r0v4 boolean), (r0v14 boolean) binds: [B:24:0x0044, B:25:0x0046, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            /*
                r10 = this;
                com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl r0 = r10.this$0
                int r1 = r0.curGestureMode
                int r2 = r10.$mode
                r3 = 16
                r4 = 0
                r5 = 1
                if (r2 == r5) goto L17
                if (r2 == r3) goto L14
                r0 = 23
                if (r2 == r0) goto L14
                r0 = r4
                goto L49
            L14:
                r0 = r4
            L15:
                r4 = r5
                goto L49
            L17:
                java.util.concurrent.CopyOnWriteArrayList r0 = com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl.access$getCallbacks$p(r0)
                if (r0 == 0) goto L25
                boolean r2 = r0.isEmpty()
                if (r2 == 0) goto L25
            L23:
                r0 = r5
                goto L42
            L25:
                java.util.Iterator r0 = r0.iterator()
            L29:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L23
                java.lang.Object r2 = r0.next()
                com.android.systemui.keyguard.OplusBlackScreenGestureCallback r2 = (com.android.systemui.keyguard.OplusBlackScreenGestureCallback) r2
                boolean r6 = r2.isSupportGesture(r1)
                if (r6 == 0) goto L29
                boolean r2 = r2.isEnable()
                if (r2 == 0) goto L29
                r0 = r4
            L42:
                int r2 = r10.$mode
                if (r2 == r1) goto L15
                if (r0 == 0) goto L49
                goto L15
            L49:
                int r2 = r10.$mode
                java.lang.String r6 = r10.$reason
                java.lang.String r7 = " oldMode="
                java.lang.String r8 = " , reason="
                java.lang.String r9 = "requestGestureMode: mode="
                java.lang.StringBuilder r1 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r9, r2, r1, r7, r8)
                r1.append(r6)
                java.lang.String r2 = ", doubleTapCallbackNotInUse = "
                r1.append(r2)
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                java.lang.String r1 = "OplusBlackScreenGestureControllExImpl"
                com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)
                if (r4 == 0) goto L82
                com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl r0 = r10.this$0
                int r1 = r10.$mode
                r0.curGestureMode = r1
                if (r1 == r3) goto L78
                if (r1 != r5) goto L7a
            L78:
                r0.curTapGestureMode = r1
            L7a:
                com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl r0 = r10.this$0
                int r10 = r10.$mode
                com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl.access$tryUpdateBlackScreenConfig(r0, r10)
                return
            L82:
                java.lang.String r0 = r10.$reason
                java.lang.String r1 = "onStateChanged"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L94
                com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl r10 = r10.this$0
                int r0 = r10.curGestureMode
                com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl.access$tryUpdateBlackScreenConfig(r10, r0)
            L94:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl.RunnableC20731.run():void");
        }
    }

    public OplusBlackScreenGestureControllExImpl() {
        final int i = 0;
        this.isAodFullScreenSingleTapScreenOnAllowed$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(SystemProperties.getBoolean("persist.debug.aod_fullscreen_single_tap_screen_on", false));
                    default:
                        return new Handler(Looper.getMainLooper());
                }
            }
        });
        OplusBlackScreenGestureControllExImpl$$ExternalSyntheticLambda1 oplusBlackScreenGestureControllExImpl$$ExternalSyntheticLambda1 = new OplusBlackScreenGestureControllExImpl$$ExternalSyntheticLambda1();
        oplusBlackScreenGestureControllExImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.handlerWrapper$delegate = LazyKt__LazyJVMKt.lazy(oplusBlackScreenGestureControllExImpl$$ExternalSyntheticLambda1);
        final int i2 = 1;
        this.mainHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(SystemProperties.getBoolean("persist.debug.aod_fullscreen_single_tap_screen_on", false));
                    default:
                        return new Handler(Looper.getMainLooper());
                }
            }
        });
        this.isRegisterSensor = new AtomicBoolean(false);
        this.lastNodeDisableState = -1;
        this.curGestureMode = 1;
        this.curTapGestureMode = 1;
        this.callbacks = new CopyOnWriteArrayList<>();
        this.samePointDistanceSquare = 1000.0f;
        this.coordinateFromObserver = "";
        OplusBlackScreenGestureControllExImpl$wakefulnessObserver$1 oplusBlackScreenGestureControllExImpl$wakefulnessObserver$1 = new OplusBlackScreenGestureControllExImpl$wakefulnessObserver$1();
        oplusBlackScreenGestureControllExImpl$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = oplusBlackScreenGestureControllExImpl$wakefulnessObserver$1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(5);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.reInflateAction = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(6);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.requestGestureWhenDeviceFolded = anonymousClass12;
        OplusBlackScreenGestureControllExImpl$sensorListener$1 oplusBlackScreenGestureControllExImpl$sensorListener$1 = new OplusBlackScreenGestureControllExImpl$sensorListener$1();
        oplusBlackScreenGestureControllExImpl$sensorListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sensorListener = oplusBlackScreenGestureControllExImpl$sensorListener$1;
        OplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1 oplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1 = new OplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1();
        oplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.gestureWithCoordsObserver = oplusBlackScreenGestureControllExImpl$gestureWithCoordsObserver$1;
    }

    public static final void access$checkUpdateRegisterScreenOffGestureStatus(OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl, boolean z) {
        boolean zHasEnableCallback = oplusBlackScreenGestureControllExImpl.hasEnableCallback();
        if (zHasEnableCallback != oplusBlackScreenGestureControllExImpl.screenOffGestureRegistered || z) {
            if (zHasEnableCallback) {
                KgdLogUtil.i(TAG, "registerScreenOffGesture");
                if (oplusBlackScreenGestureControllExImpl.screenOffGestureRegistered) {
                    oplusBlackScreenGestureControllExImpl.sendGestureMessageWithCheck(1, 1, false);
                } else {
                    IOplusExService iOplusExServiceAsInterface = IOplusExService.Stub.asInterface(ServiceManager.getService("OPLUSExService"));
                    oplusBlackScreenGestureControllExImpl.exManager = iOplusExServiceAsInterface;
                    if (iOplusExServiceAsInterface != null) {
                        try {
                            iOplusExServiceAsInterface.setGestureState(16, true);
                            iOplusExServiceAsInterface.setGestureState(1, true);
                            iOplusExServiceAsInterface.setGestureState(23, true);
                            oplusBlackScreenGestureControllExImpl.sendGestureWrite(true, false);
                            OplusGestureMonitorManager.getInstance().registerScreenoffGestureWithCoords(oplusBlackScreenGestureControllExImpl.gestureWithCoordsObserver);
                            oplusBlackScreenGestureControllExImpl.screenOffGestureRegistered = true;
                            KgdLogUtil.i(TAG, "registerScreenOffGesture: screenOffGestureRegistered=true");
                        } catch (RemoteException e) {
                            KgdLogUtil.e(TAG, "Failing registerScreenoffGesture" + e);
                        }
                    }
                }
            } else {
                oplusBlackScreenGestureControllExImpl.sendGestureMessageWithCheck(1, 1, false);
                oplusBlackScreenGestureControllExImpl.getHandlerWrapper().removeMessages(10016);
                oplusBlackScreenGestureControllExImpl.unregisterSensor();
                KgdLogUtil.i(TAG, "unregisterScreenOffGesture");
                if (oplusBlackScreenGestureControllExImpl.screenOffGestureRegistered) {
                    oplusBlackScreenGestureControllExImpl.screenOffGestureRegistered = false;
                    OplusGestureMonitorManager.getInstance().unregisterScreenoffGestureWithCoords(oplusBlackScreenGestureControllExImpl.gestureWithCoordsObserver);
                }
            }
        }
        OlockStateUtil$$ExternalSyntheticOutline0.m("checkUpdateRegisterScreenOffGestureStatus existEnableCallback = ", ", screenOffGestureRegistered = ", TAG, zHasEnableCallback, oplusBlackScreenGestureControllExImpl.screenOffGestureRegistered);
    }

    public static final void access$handleSensorMsg(OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl, boolean z, int i, boolean z2) {
        boolean zIsScreenOn = oplusBlackScreenGestureControllExImpl.isScreenOn();
        boolean z3 = oplusBlackScreenGestureControllExImpl.hasProximityUnderLcdFeature;
        int i2 = oplusBlackScreenGestureControllExImpl.lastNodeDisableState;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("handleSensorMsg, sensor message:", i, ", hasProximityUnderLcdFeature=", ", isScreenOn=", z3);
        sbM.append(zIsScreenOn);
        sbM.append(", lastNodeDisableState=");
        sbM.append(i2);
        KgdLogUtil.i(TAG, sbM.toString());
        if (i == 10009 || i == 10010) {
            if (oplusBlackScreenGestureControllExImpl.hasProximityUnderLcdFeature) {
                oplusBlackScreenGestureControllExImpl.getHandlerWrapper().removeMessages(10014);
            }
            if (zIsScreenOn) {
                oplusBlackScreenGestureControllExImpl.isStateNotConsume = true;
                return;
            }
            if (z) {
                oplusBlackScreenGestureControllExImpl.acquireWakeLockOnce();
            }
            Message messageObtainMessage = oplusBlackScreenGestureControllExImpl.getHandlerWrapper().obtainMessage(10014);
            messageObtainMessage.obj = new MessageData(oplusBlackScreenGestureControllExImpl.hasFeatureLcdTp ? 2 : 0, 1, 1, z2);
            if (oplusBlackScreenGestureControllExImpl.hasProximityUnderLcdFeature) {
                oplusBlackScreenGestureControllExImpl.getHandlerWrapper().sendMessageDelayed(messageObtainMessage, 500L);
            } else {
                oplusBlackScreenGestureControllExImpl.getHandlerWrapper().sendMessage(messageObtainMessage);
            }
            oplusBlackScreenGestureControllExImpl.isStateNotConsume = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x038f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$onReceiveGesture(com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl r18, int r19) throws java.lang.ClassNotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl.access$onReceiveGesture(com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$registerSensor(com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl r7) {
        /*
            java.util.concurrent.CopyOnWriteArrayList<com.android.systemui.keyguard.OplusBlackScreenGestureCallback> r0 = r7.callbacks
            int r0 = r0.size()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L1d
            java.util.concurrent.CopyOnWriteArrayList<com.android.systemui.keyguard.OplusBlackScreenGestureCallback> r0 = r7.callbacks
            java.lang.Object r0 = r0.get(r2)
            com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureDoubleTapController r3 = r7.doubleTapController
            if (r3 != 0) goto L15
            r3 = 0
        L15:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L1d
            r0 = r1
            goto L1e
        L1d:
            r0 = r2
        L1e:
            java.util.concurrent.atomic.AtomicBoolean r3 = r7.isRegisterSensor
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "registerSensor isRegisterSensor="
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = ", isOnlyDoubleTapCallback="
            r4.append(r3)
            r4.append(r0)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "OplusBlackScreenGestureControllExImpl"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r4, r3)
            com.oplusos.systemui.common.feature.FeatureOption r3 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r3.getClass()
            boolean r3 = com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding()
            if (r3 == 0) goto L52
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r3 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()
            boolean r3 = r3.isFolding()
            if (r3 != 0) goto L52
            goto La6
        L52:
            java.util.concurrent.atomic.AtomicBoolean r3 = r7.isRegisterSensor
            boolean r2 = r3.compareAndSet(r2, r1)
            if (r2 == 0) goto La6
            if (r0 != 0) goto La6
            android.hardware.SensorManager r0 = r7.sensorManager
            if (r0 != 0) goto L61
            goto La6
        L61:
            r2 = 33171066(0x1fa267a, float:9.189071E-38)
            android.hardware.Sensor r1 = r0.getDefaultSensor(r2, r1)
            if (r1 != 0) goto L73
            r1 = 8
            android.hardware.Sensor r1 = r0.getDefaultSensor(r1)
            if (r1 != 0) goto L73
            goto La6
        L73:
            java.lang.String r2 = r1.getName()
            int r3 = r1.getType()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "registerSensor sensorName="
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = " type: "
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r4, r2)
            boolean r2 = r7.hasProximityUnderLcdFeature
            com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl$sensorListener$1 r7 = r7.sensorListener
            if (r2 == 0) goto La2
            r2 = 50000(0xc350, float:7.0065E-41)
            r0.registerListener(r7, r1, r2)
            return
        La2:
            r2 = 3
            r0.registerListener(r7, r1, r2)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl.access$registerSensor(com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl):void");
    }

    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final void access$tryUpdateBlackScreenConfig(OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl, int i) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        int i2;
        ?? r1;
        int iApplyGestureMode;
        int iApplyGestureMode2;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            String nodeFileByDevice = BlackScreenGestureUtil.readNodeFileByDevice(21, 0);
            String nodeFileByDevice2 = BlackScreenGestureUtil.readNodeFileByDevice(21, 1);
            int config = parseConfig(nodeFileByDevice);
            int config2 = parseConfig(nodeFileByDevice2);
            if (oplusBlackScreenGestureControllExImpl.hasResetConfigForFoldDevice) {
                iApplyGestureMode = config;
                iApplyGestureMode2 = config2;
            } else {
                iApplyGestureMode2 = (-8454147) & config2;
                oplusBlackScreenGestureControllExImpl.hasResetConfigForFoldDevice = true;
                iApplyGestureMode = config & (-8454147);
            }
            if (DeviceStateController.getInstance().isFolding()) {
                iApplyGestureMode2 = oplusBlackScreenGestureControllExImpl.applyGestureMode(iApplyGestureMode2, i);
            } else {
                iApplyGestureMode = oplusBlackScreenGestureControllExImpl.applyGestureMode(iApplyGestureMode, i);
                if (i == 1 && OplusPuttUtils.enableBlackGesture()) {
                    iApplyGestureMode2 |= 2;
                }
            }
            Context context = oplusBlackScreenGestureControllExImpl.context;
            if (!AODDisplayUtil.getInstance(context == null ? null : context).isPanoramicPerformType()) {
                iApplyGestureMode &= -8388609;
                iApplyGestureMode2 &= -8388609;
            }
            String strValueOf = String.valueOf(iApplyGestureMode);
            String strValueOf2 = String.valueOf(iApplyGestureMode2);
            int state = DeviceStateController.getInstance().getState();
            String hexString = Integer.toHexString(config2);
            String hexString2 = Integer.toHexString(config);
            String hexString3 = Integer.toHexString(iApplyGestureMode2);
            String hexString4 = Integer.toHexString(iApplyGestureMode);
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("tryUpdateBlackScreenConfig: mode=", i, state, ", scene=0, foldState=", ", readCloseFoldConfig=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, nodeFileByDevice2, ", hex=", hexString, ", readOpenFoldConfig=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, nodeFileByDevice, ", hex=", hexString2, ", writeCloseFoldConfig=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strValueOf2, ", hex=", hexString3, ", writeOpenFoldConfig=");
            sbM.append(strValueOf);
            sbM.append(", hex=");
            sbM.append(hexString4);
            KgdLogUtil.i(TAG, sbM.toString());
            if (!Intrinsics.areEqual(strValueOf, nodeFileByDevice)) {
                writeNodeFileByFoldDevice(0, strValueOf);
            }
            if (!Intrinsics.areEqual(strValueOf2, nodeFileByDevice2)) {
                writeNodeFileByFoldDevice(1, strValueOf2);
            }
        } else {
            String nodeFile = OplusTouchNodeManager.getInstance().readNodeFile(21);
            int config3 = parseConfig(nodeFile);
            if (i == 1) {
                i2 = (config3 | 2) & (-65537);
            } else if (i == 16) {
                i2 = (65536 | config3) & (-3);
            } else if (i != 23) {
                i2 = config3;
            } else {
                int currentUser = KeyguardUpdateMonitor.getCurrentUser();
                LockPatternUtils lockPatternUtils = oplusBlackScreenGestureControllExImpl.mLockPatternUtils;
                i2 = lockPatternUtils != null ? lockPatternUtils.isSecure(currentUser) : false ? 8388608 | config3 : config3 & (-8388609);
            }
            Context context2 = oplusBlackScreenGestureControllExImpl.context;
            if (!AODDisplayUtil.getInstance(context2 == null ? null : context2).isPanoramicPerformType()) {
                i2 &= -8388609;
            }
            String strValueOf3 = String.valueOf(i2);
            String hexString5 = Integer.toHexString(config3);
            String hexString6 = Integer.toHexString(i2);
            StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "tryUpdateBlackScreenConfig: mode=", ", readConfig=", nodeFile, ", hex=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM2, hexString5, ", writeConfig=", strValueOf3, " hex=");
            sbM2.append(hexString6);
            KgdLogUtil.i(TAG, sbM2.toString());
            if (!Intrinsics.areEqual(strValueOf3, nodeFile)) {
                OplusTouchNodeManager.getInstance().writeNodeFile(21, strValueOf3);
            }
        }
        IOplusExService iOplusExService = oplusBlackScreenGestureControllExImpl.exManager;
        if (iOplusExService != null) {
            if (iOplusExService.getGestureState(16)) {
                r1 = 1;
            } else {
                KgdLogUtil.i(TAG, "tryToConfirmGestureState--GESTURE_TAP");
                r1 = 1;
                iOplusExService.setGestureState(16, true);
            }
            if (!iOplusExService.getGestureState((int) r1)) {
                KgdLogUtil.i(TAG, "tryToConfirmGestureState--GESTURE_DOUBLE_TAP");
                iOplusExService.setGestureState((int) r1, (boolean) r1);
            }
            if (iOplusExService.getGestureState(23)) {
                return;
            }
            KgdLogUtil.i(TAG, "tryToConfirmGestureState--GESTURE_SWIPE_UP");
            iOplusExService.setGestureState(23, (boolean) r1);
        }
    }

    public static final void access$writeGestureNodeFile(OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl, boolean z, int i, int i2) {
        Display defaultDisplay;
        String str;
        oplusBlackScreenGestureControllExImpl.getClass();
        if (z) {
            SuperPowerSaveRepositoryImpl.Companion.getClass();
            if (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
                return;
            }
        }
        String strValueOf = z ? "1" : String.valueOf(i);
        FeatureOption.INSTANCE.getClass();
        String str2 = "0";
        if (FeatureOption.isFoldDevice()) {
            String nodeFileByDevice = BlackScreenGestureUtil.readNodeFileByDevice(1, 0);
            String nodeFileByDevice2 = BlackScreenGestureUtil.readNodeFileByDevice(1, 1);
            if (DeviceStateController.getInstance().isFolding()) {
                str = strValueOf;
            } else if (OplusPuttUtils.INSTANCE.getInPuttMode()) {
                str2 = strValueOf;
                str = str2;
            } else {
                str = "0";
                str2 = strValueOf;
            }
            boolean zIsFolding = DeviceStateController.getInstance().isFolding();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("writeGestureNodeFile: state=", strValueOf, " preOpenFoldState=", nodeFileByDevice, " preCloseFoldState=");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(nodeFileByDevice2, " isFolding=", " nodeFlag =1 requestType =", sbM, zIsFolding);
            sbM.append(i2);
            KgdLogUtil.i(TAG, sbM.toString());
            if (!Intrinsics.areEqual(str2, nodeFileByDevice)) {
                OplusInputManager.getInstance().writeDoubleTapEnableNodeByDevice(i2, 0, str2);
            }
            if (Intrinsics.areEqual(str, nodeFileByDevice2)) {
                return;
            }
            OplusInputManager.getInstance().writeDoubleTapEnableNodeByDevice(i2, 1, str);
            return;
        }
        String nodeFile = OplusTouchNodeManager.getInstance().readNodeFile(1);
        Integer numValueOf = null;
        String string = nodeFile != null ? StringsKt__StringsKt.trim(nodeFile).toString() : null;
        StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("writeGestureNodeFile: state=", strValueOf, " preState=", string, " closeType=");
        sbM2.append(i);
        sbM2.append(" nodeFlag =1 requestType =");
        sbM2.append(i2);
        KgdLogUtil.i(TAG, sbM2.toString());
        AodFeatureOption.INSTANCE.getClass();
        if (!AodFeatureOption.isLcdScreenAodModeSupport()) {
            if (Intrinsics.areEqual(strValueOf, string)) {
                return;
            }
            OplusInputManager.getInstance().writeDoubleTapEnableNode(i2, strValueOf);
            return;
        }
        WindowManager windowManager = oplusBlackScreenGestureControllExImpl.windowManager;
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            numValueOf = Integer.valueOf(defaultDisplay.getState());
        }
        KgdLogUtil.i(TAG, "screenState=" + numValueOf);
        if ((numValueOf != null && numValueOf.intValue() == 3 && Intrinsics.areEqual(strValueOf, "0")) || Intrinsics.areEqual(strValueOf, string)) {
            return;
        }
        OplusInputManager.getInstance().writeDoubleTapEnableNode(i2, strValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HandlerWrapper getHandlerWrapper() {
        return (HandlerWrapper) this.handlerWrapper$delegate.getValue();
    }

    private final Handler getMainHandler() {
        return (Handler) this.mainHandler$delegate.getValue();
    }

    public static int parseConfig(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(StringsKt__StringsJVMKt.replace(StringsKt__StringsKt.trim(str).toString(), OplusKeyguardSimInputViewController.LINE_BREAKS, "", false), 16);
            } catch (NumberFormatException e) {
                KgdLogUtil.e(TAG, "parseConfig: parseInt exception = " + e.getMessage() + ", value =" + str);
            }
        }
        return 0;
    }

    public static void writeNodeFileByFoldDevice(int i, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.oplus.touchnode.OplusTouchNodeManager");
            Class<?> cls2 = Integer.TYPE;
            cls.getDeclaredMethod("writeNodeFileByDevice", cls2, cls2, String.class).invoke(OplusTouchNodeManager.getInstance(), Integer.valueOf(i), 21, str);
        } catch (Exception e) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("writeNodeFile: error = ", Log.getStackTraceString(e), TAG);
        }
    }

    public final void acquireWakeLockOnce() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock == null || wakeLock.isHeld()) {
            KgdLogUtil.w(TAG, "acquireWakeLockOnce: WakeLock already held, skip acquire");
            return;
        }
        try {
            PowerManager.WakeLock wakeLock2 = this.wakeLock;
            if (wakeLock2 != null) {
                wakeLock2.acquire(600L);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusBlackScreenGestureControllExImpl-->acquireWakeLockOnce: WakeLock acquired, timeout=600ms");
            }
        } catch (IllegalArgumentException e) {
            Context context = this.context;
            if (context == null) {
                context = null;
            }
            this.wakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "OplusBlackScreenGestureControllExImpl: sensorWakeLock");
            KgdLogUtil.e(TAG, "acquireWakeLockOnce" + e);
        }
    }

    public final int applyGestureMode(int i, int i2) {
        if (i2 == 1) {
            return i | 2;
        }
        if (i2 == 16) {
            return i | OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (i2 != 23) {
            return i;
        }
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
        int i3 = lockPatternUtils != null ? lockPatternUtils.isSecure(currentUser) : false ? i | 8388608 : i & (-8388609);
        return this.curTapGestureMode == 16 ? i3 | OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS : i3;
    }

    public final void checkTabIndepNode() {
        if (((Boolean) this.isAodFullScreenSingleTapScreenOnAllowed$delegate.getValue()).booleanValue()) {
            HandlerWrapper handlerWrapper = getHandlerWrapper();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            handlerWrapper.postDelayed(anonymousClass1, 500L);
        }
    }

    public final void dispatchEvent(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent, OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        KgdLogUtil.i(TAG, "dispatchEvent = " + oplusBlackScreenGestureEvent + ", switchTargetThread = true");
        OplusBlackScreenGestureControllExImpl$preDispatchEvent$2 oplusBlackScreenGestureControllExImpl$preDispatchEvent$2 = new OplusBlackScreenGestureControllExImpl$preDispatchEvent$2(1);
        oplusBlackScreenGestureControllExImpl$preDispatchEvent$2.$event = oplusBlackScreenGestureEvent;
        oplusBlackScreenGestureControllExImpl$preDispatchEvent$2.$callback = oplusBlackScreenGestureCallback;
        oplusBlackScreenGestureControllExImpl$preDispatchEvent$2.this$0 = this;
        VarHandle.storeStoreFence();
        getMainHandler().post(oplusBlackScreenGestureControllExImpl$preDispatchEvent$2);
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public final void enterSubDisplayFullscreenAodScene() {
        CopyOnWriteArrayList<OplusBlackScreenGestureCallback> copyOnWriteArrayList = this.callbacks;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (((OplusBlackScreenGestureCallback) it.next()).isEnable()) {
                    HandlerWrapper handlerWrapper = getHandlerWrapper();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    handlerWrapper.runOnBlackGestureThread(anonymousClass1);
                    return;
                }
            }
        }
        KgdLogUtil.i(TAG, "enterSubDisplayFullscreenAodScene: no callback");
    }

    public final OplusBlackScreenGestureCallback findTargetCallback(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent, int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.callbacks.size(), "findTargetCallback: callbacksCount: ", "OplusBlackScreenGestureControllExImpl-->", "SystemUi--Keyguard");
        }
        Object[] array = this.callbacks.toArray();
        int length = array.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return null;
            }
            OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback = (OplusBlackScreenGestureCallback) array[length];
            boolean zIsEnable = oplusBlackScreenGestureCallback.isEnable();
            boolean zIsInCallbackRegion = oplusBlackScreenGestureCallback.isInCallbackRegion(oplusBlackScreenGestureEvent);
            boolean zIsSupportGesture = oplusBlackScreenGestureCallback.isSupportGesture(i);
            StringBuilder sb = new StringBuilder("findTargetCallback is: ");
            sb.append(oplusBlackScreenGestureCallback);
            sb.append(" it.isEnable(): ");
            sb.append(zIsEnable);
            sb.append(" isInCallbackRegion: ");
            UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(" isSupportGesture: ", TAG, sb, zIsInCallbackRegion, zIsSupportGesture);
            if (oplusBlackScreenGestureCallback.isEnable() && oplusBlackScreenGestureCallback.isInCallbackRegion(oplusBlackScreenGestureEvent) && oplusBlackScreenGestureCallback.isSupportGesture(i)) {
                return oplusBlackScreenGestureCallback;
            }
        }
    }

    public final boolean hasEnableCallback() {
        Iterator<OplusBlackScreenGestureCallback> it = this.callbacks.iterator();
        while (it.hasNext()) {
            if (it.next().isEnable()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public void init(Context context) throws Resources.NotFoundException {
        this.context = context;
        if (context == null) {
            context = null;
        }
        OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = new OplusBlackScreenGestureDoubleTapController(context);
        this.doubleTapController = oplusBlackScreenGestureDoubleTapController;
        int i = 0;
        registerBlackScreenGestureCallback(oplusBlackScreenGestureDoubleTapController, false);
        Context context2 = this.context;
        if (context2 == null) {
            context2 = null;
        }
        float dimension = context2.getResources().getDimension(R.dimen.oplus_black_screen_gesture_two_tap_distance);
        this.samePointDistanceSquare = dimension * dimension;
        WakefulnessLifecycle wakefulnessLifecycle = (WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class);
        if (wakefulnessLifecycle != null) {
            wakefulnessLifecycle.addObserver(this.wakefulnessObserver);
        }
        DeviceStateController.getInstance().addCallback(this);
        if (this.windowManager == null) {
            Context context3 = this.context;
            if (context3 == null) {
                context3 = null;
            }
            Object systemService = context3.getSystemService("window");
            this.windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        }
        if (this.isInitialized) {
            return;
        }
        HandlerWrapper handlerWrapper = getHandlerWrapper();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handlerWrapper.post(anonymousClass1);
        Context context4 = this.context;
        this.mLockPatternUtils = new LockPatternUtils(context4 != null ? context4 : null);
        this.isInitialized = true;
    }

    public final boolean isSamePoint(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent, OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent2) {
        int iAbs = Math.abs(oplusBlackScreenGestureEvent.getX() - oplusBlackScreenGestureEvent2.getX());
        int iAbs2 = Math.abs(oplusBlackScreenGestureEvent.getY() - oplusBlackScreenGestureEvent2.getY());
        return ((float) ((iAbs2 * iAbs2) + (iAbs * iAbs))) <= this.samePointDistanceSquare;
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public final boolean isScreenOn() {
        Context context = this.context;
        if (context == null) {
            context = null;
        }
        return ((PowerManager) context.getSystemService("power")).isInteractive();
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public final void onEnableChanged(boolean z) {
        HandlerWrapper handlerWrapper = getHandlerWrapper();
        RunnableC20721 runnableC20721 = new RunnableC20721();
        runnableC20721.this$0 = this;
        runnableC20721.$forceUpdate = z;
        VarHandle.storeStoreFence();
        handlerWrapper.runOnBlackGestureThread(runnableC20721);
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public void onReInflate(Context context) {
        if (Intrinsics.areEqual(getHandlerWrapper().hasCallbacks(this.reInflateAction), Boolean.TRUE)) {
            return;
        }
        getHandlerWrapper().post(this.reInflateAction);
    }

    public final void onScreenOff() {
        if (this.screenOff && this.screenWakefulnessInit) {
            return;
        }
        this.screenWakefulnessInit = true;
        this.screenOff = true;
        if (Intrinsics.areEqual(getHandlerWrapper().hasCallbacks(this.requestGestureWhenDeviceFolded), Boolean.TRUE)) {
            getHandlerWrapper().removeCallbacks(this.requestGestureWhenDeviceFolded);
        }
        if (hasEnableCallback()) {
            getHandlerWrapper().sendEmptyMessageDelayed();
        }
        if (this.isStateNotConsume) {
            getHandlerWrapper().sendEmptyMessage();
        }
        OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = this.doubleTapController;
        if (oplusBlackScreenGestureDoubleTapController == null) {
            oplusBlackScreenGestureDoubleTapController = null;
        }
        if (oplusBlackScreenGestureDoubleTapController.isEnable()) {
            requestGestureMode(1, "onScreenOff");
        }
    }

    public final void onScreenOn() {
        if (this.screenOff || !this.screenWakefulnessInit) {
            this.screenWakefulnessInit = true;
            this.screenOff = false;
            this.hasResetConfigForFoldDevice = false;
            getHandlerWrapper().removeMessages(10016);
            sendGestureMessageWithCheck(1, 1, true);
            OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = this.doubleTapController;
            if (oplusBlackScreenGestureDoubleTapController == null) {
                oplusBlackScreenGestureDoubleTapController = null;
            }
            if (oplusBlackScreenGestureDoubleTapController.isEnable()) {
                requestGestureMode(1, "onScreenOn");
            }
        }
    }

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(DeviceStateController.getInstance().getState(), "onStateChanged state:", TAG);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding() && DeviceStateController.getInstance().isFolding()) {
            HandlerWrapper handlerWrapper = getHandlerWrapper();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            handlerWrapper.post(anonymousClass1);
        }
        if (!Intrinsics.areEqual(getHandlerWrapper().hasCallbacks(this.reInflateAction), Boolean.TRUE)) {
            Context context = this.context;
            if (context == null) {
                context = null;
            }
            onReInflate(context);
        }
        if (i == 0 && !FeatureOption.isFoldRemapDisabled()) {
            getHandlerWrapper().postDelayed(this.requestGestureWhenDeviceFolded, 800L);
        }
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        Context context2 = this.context;
        if (context2 == null) {
            context2 = null;
        }
        if (companion.getInstance(context2).getSubDisplayShow() && ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getSubFullscreenController().isFullscreenEnabled()) {
            OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = this.doubleTapController;
            if ((oplusBlackScreenGestureDoubleTapController != null ? oplusBlackScreenGestureDoubleTapController : null).isEnable()) {
                this.checkCount = 0;
                checkTabIndepNode();
            }
        }
    }

    public final void registerBlackScreenGestureCallback(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback, boolean z) {
        if (!this.callbacks.contains(oplusBlackScreenGestureCallback)) {
            this.callbacks.add(oplusBlackScreenGestureCallback);
            if (z) {
                onEnableChanged(false);
            }
        }
        if (hasEnableCallback()) {
            getHandlerWrapper().sendEmptyMessageDelayed();
        } else {
            getHandlerWrapper().removeMessages(10016);
            unregisterSensor();
        }
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public void requestGestureMode(int i, String str) {
        HandlerWrapper handlerWrapper = getHandlerWrapper();
        RunnableC20731 runnableC20731 = new RunnableC20731();
        runnableC20731.this$0 = this;
        runnableC20731.$mode = i;
        runnableC20731.$reason = str;
        VarHandle.storeStoreFence();
        handlerWrapper.runOnBlackGestureThread(runnableC20731);
    }

    public final void sendGestureMessageWithCheck(int i, int i2, boolean z) {
        boolean z2 = false;
        boolean z3 = i == 1;
        boolean z4 = i2 == 1;
        boolean z5 = this.hasFeatureGestureProximity;
        boolean z6 = this.screenOffGestureRegistered;
        boolean zHasEnableCallback = hasEnableCallback();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("sendGestureMessageWithCheck:  hasFeatureGestureProximity=", " screenOffGestureRegistered=", " mIsGestureSwitchOn=", z5, z6);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" unregisterSensor=", " writeGesture=", sbM, zHasEnableCallback, z3);
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, sbM, z4);
        if (z3) {
            HandlerWrapper handlerWrapper = getHandlerWrapper();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(7);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            handlerWrapper.post(anonymousClass1);
        }
        if (z4) {
            Context context = this.context;
            if (context == null) {
                context = null;
            }
            if (BlackScreenGestureUtil.isBlackGestureOpen(context) || hasEnableCallback()) {
                if (!hasEnableCallback()) {
                    return;
                } else {
                    z2 = true;
                }
            }
            sendGestureWrite(z2, z);
        }
    }

    public final void sendGestureWrite(boolean z, boolean z2) {
        acquireWakeLockOnce();
        Message messageObtainMessage = getHandlerWrapper().obtainMessage(10014);
        messageObtainMessage.obj = new MessageData(0, 1, z2 ? 2 : 3, z);
        getHandlerWrapper().sendMessage(messageObtainMessage);
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public void unregisterBlackScreenGestureCallback(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        if (this.callbacks.contains(oplusBlackScreenGestureCallback)) {
            this.callbacks.remove(oplusBlackScreenGestureCallback);
            onEnableChanged(false);
            if (this.callbacks.size() == 1) {
                OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback2 = this.callbacks.get(0);
                OplusBlackScreenGestureDoubleTapController oplusBlackScreenGestureDoubleTapController = this.doubleTapController;
                if (oplusBlackScreenGestureDoubleTapController == null) {
                    oplusBlackScreenGestureDoubleTapController = null;
                }
                if (Intrinsics.areEqual(oplusBlackScreenGestureCallback2, oplusBlackScreenGestureDoubleTapController)) {
                    sendGestureMessageWithCheck(1, 0, false);
                }
            }
        }
    }

    public final void unregisterSensor() {
        SensorManager sensorManager;
        KgdLogUtil.i(TAG, "unregisterSensor isRegisterSensor=" + this.isRegisterSensor);
        if (!this.isRegisterSensor.compareAndSet(true, false) || (sensorManager = this.sensorManager) == null) {
            return;
        }
        sensorManager.unregisterListener(this.sensorListener);
        this.lastNodeDisableState = -1;
    }

    @Override // com.android.keyguard.OplusBlackScreenGestureControllEx
    public void registerBlackScreenGestureCallback(OplusBlackScreenGestureCallback oplusBlackScreenGestureCallback) {
        registerBlackScreenGestureCallback(oplusBlackScreenGestureCallback, true);
    }
}
