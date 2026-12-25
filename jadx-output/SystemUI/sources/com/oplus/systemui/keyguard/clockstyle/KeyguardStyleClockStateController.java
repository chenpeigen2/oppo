package com.oplus.systemui.keyguard.clockstyle;

import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardStyleClockStateController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardStyleClockStateController";
    private static volatile KeyguardStyleClockStateController instance;
    private final ConcurrentHashMap<String, KeyguardStyleClockStateClient> clientMap = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final KeyguardStyleClockStateController getInstance() {
            KeyguardStyleClockStateController keyguardStyleClockStateController;
            KeyguardStyleClockStateController keyguardStyleClockStateController2 = KeyguardStyleClockStateController.instance;
            if (keyguardStyleClockStateController2 != null) {
                return keyguardStyleClockStateController2;
            }
            synchronized (KeyguardStyleClockStateController.class) {
                keyguardStyleClockStateController = KeyguardStyleClockStateController.instance;
                if (keyguardStyleClockStateController == null) {
                    keyguardStyleClockStateController = new KeyguardStyleClockStateController();
                    KeyguardStyleClockStateController.instance = keyguardStyleClockStateController;
                }
            }
            return keyguardStyleClockStateController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockStateController$notifyLiveClockUnlockTouchUp$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements BiConsumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ float $vel;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    ((KeyguardStyleClockStateClient) obj2).notifyLiveClockUnlockTouchUp(this.$vel);
                    break;
                default:
                    ((KeyguardStyleClockStateClient) obj2).notifyLiveClockUnlockProgress(this.$vel);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockStateController$updateSystemClockTime$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements BiConsumer {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((KeyguardStyleClockStateClient) obj2).updateSystemClockTime();
        }
    }

    public final void cleanInvalidateClients(String str) {
        if (str == null) {
            KgdLogUtil.e(TAG, "null token");
        } else {
            this.clientMap.remove(str);
        }
    }

    public final void notifyLiveClockUnlockProgress(float f) {
        ConcurrentHashMap<String, KeyguardStyleClockStateClient> concurrentHashMap = this.clientMap;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$vel = f;
        VarHandle.storeStoreFence();
        concurrentHashMap.forEach(anonymousClass1);
    }

    public final void notifyLiveClockUnlockTouchUp(float f) {
        ConcurrentHashMap<String, KeyguardStyleClockStateClient> concurrentHashMap = this.clientMap;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$vel = f;
        VarHandle.storeStoreFence();
        concurrentHashMap.forEach(anonymousClass1);
    }

    public final int registerClockStateCallback(IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback, String str) {
        if (iOplusKeyguardStyleClockServiceCallback == null || str == null) {
            KgdLogUtil.e(TAG, "null callback or null token");
            return 2;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockStateController-->".concat("registerClockStateCallback callback:" + iOplusKeyguardStyleClockServiceCallback));
        }
        if (this.clientMap.containsKey(str)) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                return 1;
            }
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockStateController-->callback has been registered already!");
            return 1;
        }
        KeyguardStyleClockStateClient keyguardStyleClockStateClient = new KeyguardStyleClockStateClient(iOplusKeyguardStyleClockServiceCallback, str);
        this.clientMap.put(str, keyguardStyleClockStateClient);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        KeyguardStyleClockStateController$updateInitialState$1 keyguardStyleClockStateController$updateInitialState$1 = new KeyguardStyleClockStateController$updateInitialState$1();
        keyguardStyleClockStateController$updateInitialState$1.$client = keyguardStyleClockStateClient;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(keyguardStyleClockStateController$updateInitialState$1);
        return 1;
    }

    public final void unregisterClockStateCallback(String str) {
        if (str == null) {
            KgdLogUtil.e(TAG, "null token");
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardSettingProvider$$ExternalSyntheticOutline0.m("unregisterClockStateCallback token:", str, "KeyguardStyleClockStateController-->", "SystemUi--Keyguard");
        }
        if (this.clientMap.containsKey(str)) {
            this.clientMap.remove(str);
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockStateController-->callback has been not registered!");
        }
    }

    public final void updateSystemClockTime() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.clientMap.size(), "updateSystemClockTime clientMap: ", "KeyguardStyleClockStateController-->", "SystemUi--Keyguard");
        }
        this.clientMap.forEach(AnonymousClass2.INSTANCE);
    }
}
