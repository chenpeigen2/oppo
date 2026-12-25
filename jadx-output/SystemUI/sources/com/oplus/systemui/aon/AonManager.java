package com.oplus.systemui.aon;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.aiunit.aon.common.AONUnit;
import com.aiunit.aon.common.ConnectionCallback;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.aon.AonAuthManager;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonManager {
    private static final String TAG = "AonManager";
    private final CopyOnWriteArraySet<BaseAonController> aonActivatedControllers = new CopyOnWriteArraySet<>();
    public final Handler backgroundHandler;
    private final ConnectionCallback connectionCallback;
    private final Runnable destroyAction;
    private final Runnable shutDownAction;
    private final Runnable startUpAction;
    private final KeyguardUpdateMonitorCallback userSwitchingCallback;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new AonManager$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aon.AonManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AonManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AONUnit aonUnit;
            switch (this.$r8$classId) {
                case 0:
                    KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
                    if (keyguardUpdateMonitor != null) {
                        keyguardUpdateMonitor.registerCallback(this.this$0.userSwitchingCallback);
                        break;
                    }
                    break;
                case 1:
                    if (!this.this$0.aonActivatedControllers.isEmpty()) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        BaseAonController baseAonController = null;
                        for (BaseAonController baseAonController2 : this.this$0.aonActivatedControllers) {
                            if (baseAonController2.isAvailable()) {
                                baseAonController2.onStop();
                            }
                            if (baseAonController2.isReady()) {
                                baseAonController2.onUnReady();
                            }
                            if (baseAonController2.isReady() || baseAonController2.isAvailable()) {
                                linkedHashSet.add(baseAonController2);
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                                    boolean zIsReady = baseAonController2.isReady();
                                    boolean zIsAvailable = baseAonController2.isAvailable();
                                    StringBuilder sb = new StringBuilder("Aon destroy failed for ");
                                    sb.append(baseAonController2);
                                    sb.append(" -> isReady: ");
                                    sb.append(zIsReady);
                                    sb.append(" isAvailable: ");
                                    SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("AonManager-->", "SystemUi--Notification", sb, zIsAvailable);
                                }
                            } else {
                                baseAonController2.onDestroy();
                                baseAonController = baseAonController2;
                            }
                        }
                        this.this$0.aonActivatedControllers.clear();
                        if (!linkedHashSet.isEmpty()) {
                            this.this$0.aonActivatedControllers.addAll(linkedHashSet);
                            break;
                        } else if (baseAonController != null && (aonUnit = baseAonController.getAonUnit()) != null) {
                            aonUnit.destroy();
                            break;
                        }
                    }
                    break;
                case 2:
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    for (BaseAonController baseAonController3 : this.this$0.aonActivatedControllers) {
                        if (baseAonController3.isAbandoned()) {
                            if (baseAonController3.isAvailable()) {
                                baseAonController3.onStop();
                            }
                            if (baseAonController3.isReady()) {
                                baseAonController3.onUnReady();
                            }
                            if (!baseAonController3.isReady() && !baseAonController3.isAvailable()) {
                                linkedHashSet2.add(baseAonController3);
                            }
                        }
                    }
                    this.this$0.aonActivatedControllers.removeAll(linkedHashSet2);
                    break;
                default:
                    for (BaseAonController baseAonController4 : this.this$0.aonActivatedControllers) {
                        if (!baseAonController4.isAbandoned()) {
                            if (!baseAonController4.isReady()) {
                                baseAonController4.onReady();
                            }
                            if (baseAonController4.isReady() && !baseAonController4.isAvailable()) {
                                baseAonController4.onStart();
                            }
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AonManager getInstance() {
            return (AonManager) AonManager.instance$delegate.getValue();
        }
    }

    public AonManager() {
        Handler handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startUpAction = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.shutDownAction = anonymousClass12;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(1);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.destroyAction = anonymousClass13;
        AonManager$connectionCallback$1 aonManager$connectionCallback$1 = new AonManager$connectionCallback$1();
        aonManager$connectionCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.connectionCallback = aonManager$connectionCallback$1;
        AonManager$userSwitchingCallback$1 aonManager$userSwitchingCallback$1 = new AonManager$userSwitchingCallback$1();
        aonManager$userSwitchingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userSwitchingCallback = aonManager$userSwitchingCallback$1;
        AonAuthManager aonAuthManager = (AonAuthManager) DependencyEx.sDependency.getDependency(AonAuthManager.class);
        if (aonAuthManager != null) {
            Log.d(TAG, "aon face work thread already exist");
            handler = new Handler(aonAuthManager.getAonBgHandler().getLooper());
        } else {
            Log.e(TAG, "common aon face work handler is null");
            handler = new Handler(OplusThreadFactoryImpl.INSTANCE.buildNewThread(TAG).getLooper());
        }
        this.backgroundHandler = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(0);
        anonymousClass14.this$0 = this;
        VarHandle.storeStoreFence();
        handler2.post(anonymousClass14);
    }

    public final void destroyAon() {
        if (this.aonActivatedControllers.isEmpty()) {
            return;
        }
        Handler handler = this.backgroundHandler;
        (handler == null ? null : handler).removeCallbacks(this.startUpAction);
        (handler == null ? null : handler).removeCallbacks(this.shutDownAction);
        if ((handler == null ? null : handler).hasCallbacks(this.destroyAction)) {
            return;
        }
        (handler != null ? handler : null).post(this.destroyAction);
    }

    public void startAon(Context context, BaseAonController baseAonController) {
        NotificationFeatureOption.INSTANCE.getClass();
        if (!NotificationFeatureOption.isHardwareAonEnable() || baseAonController == null) {
            return;
        }
        try {
            this.aonActivatedControllers.add(baseAonController);
            AONUnit aonUnit = baseAonController.getAonUnit();
            if (aonUnit != null) {
                aonUnit.init(context, this.connectionCallback);
            }
        } catch (Exception e) {
            Log.e(TAG, "start error!!-->" + Log.getStackTraceString(e));
        }
    }

    public void stopAon(BaseAonController baseAonController) {
        if (baseAonController != null && baseAonController.isAbandoned() && this.aonActivatedControllers.contains(baseAonController)) {
            Handler handler = this.backgroundHandler;
            if ((handler == null ? null : handler).hasCallbacks(this.shutDownAction)) {
                return;
            }
            (handler != null ? handler : null).post(this.shutDownAction);
        }
    }
}
