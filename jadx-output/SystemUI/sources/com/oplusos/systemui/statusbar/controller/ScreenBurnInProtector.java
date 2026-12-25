package com.oplusos.systemui.statusbar.controller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScreenBurnInProtector extends BroadcastReceiver {
    private static final String TAG = "ScreenBurnInProtector";
    private final CopyOnWriteArrayList<WeakReference<OnBurnInPreventCallback>> callbacks = new CopyOnWriteArrayList<>();
    public float currentMove;
    public boolean movingLeft;
    private final ScreenBurnInProtector$uiHandler$1 uiHandler;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ScreenBurnInProtector$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final ScreenBurnInProtector getInstance() {
            return (ScreenBurnInProtector) ScreenBurnInProtector.instance$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnBurnInPreventCallback {
        void onBurnInPreventTrigger(float f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.statusbar.controller.ScreenBurnInProtector$removeCallback$1, reason: invalid class name */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ WeakReference $callback;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            OnBurnInPreventCallback onBurnInPreventCallback;
            WeakReference weakReference = (WeakReference) obj;
            if (weakReference == null || (onBurnInPreventCallback = (OnBurnInPreventCallback) weakReference.get()) == null) {
                return true;
            }
            return onBurnInPreventCallback.equals(this.$callback.get());
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Handler, com.oplusos.systemui.statusbar.controller.ScreenBurnInProtector$uiHandler$1] */
    public ScreenBurnInProtector() {
        final Looper mainLooper = Looper.getMainLooper();
        ?? r1 = new Handler(mainLooper) { // from class: com.oplusos.systemui.statusbar.controller.ScreenBurnInProtector$uiHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 1) {
                    ScreenBurnInProtector.access$moveToNext(this.this$0);
                }
            }
        };
        this.uiHandler = r1;
        this.movingLeft = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        BroadcastDispatcher.registerReceiver$default((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), this, intentFilter, null, null, 0, 60);
        r1.sendEmptyMessageDelayed(1, 60000L);
    }

    public static final void access$moveToNext(ScreenBurnInProtector screenBurnInProtector) {
        OnBurnInPreventCallback onBurnInPreventCallback;
        if (Math.abs(screenBurnInProtector.currentMove) >= 10.0f) {
            screenBurnInProtector.movingLeft = !screenBurnInProtector.movingLeft;
        }
        screenBurnInProtector.currentMove += screenBurnInProtector.movingLeft ? -1.0f : 1.0f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("moveToNext ", screenBurnInProtector.currentMove, "ScreenBurnInProtector-->", "SystemUi--Statusbar");
        }
        Iterator<T> it = screenBurnInProtector.callbacks.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && (onBurnInPreventCallback = (OnBurnInPreventCallback) weakReference.get()) != null) {
                onBurnInPreventCallback.onBurnInPreventTrigger(screenBurnInProtector.currentMove);
            }
        }
        screenBurnInProtector.uiHandler.sendEmptyMessageDelayed(1, 60000L);
    }

    public final void addCallback(OnBurnInPreventCallback onBurnInPreventCallback) {
        this.callbacks.add(new WeakReference<>(onBurnInPreventCallback));
    }

    public final float getCurrentMove() {
        return this.currentMove;
    }

    public final boolean hasCallback(OnBurnInPreventCallback onBurnInPreventCallback) {
        OnBurnInPreventCallback onBurnInPreventCallback2;
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && (onBurnInPreventCallback2 = (OnBurnInPreventCallback) weakReference.get()) != null && onBurnInPreventCallback2.equals(onBurnInPreventCallback)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "ScreenBurnInProtector-->".concat("receive action: " + intent + ".action start"));
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -2128145023) {
                if (iHashCode == -1454123155 && action.equals("android.intent.action.SCREEN_ON")) {
                    sendEmptyMessageDelayed(1, 60000L);
                }
            } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                removeCallbacksAndMessages(null);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "ScreenBurnInProtector-->".concat("receive action: " + intent + ".action end"));
        }
    }

    public final void removeCallback(OnBurnInPreventCallback onBurnInPreventCallback) {
        WeakReference weakReference = new WeakReference(onBurnInPreventCallback);
        CopyOnWriteArrayList<WeakReference<OnBurnInPreventCallback>> copyOnWriteArrayList = this.callbacks;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$callback = weakReference;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.removeIf(anonymousClass1);
    }
}
