package com.oplus.systemui.statusbar.phone.policy;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.policy.CallbackController;
import com.oplus.evolution.EvolutionConnector;
import com.oplus.evolution.EvolutionException;
import com.oplus.evolution.SatelliteCallback;
import com.oplus.evolution.SatelliteProxy;
import com.oplus.evolution.SatelliteReadyCallback;
import com.oplus.evolution.SatelliteReadyInfo;
import com.oplus.evolution.SatelliteServiceState;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SatellitePolicy implements IconBlockPolicy, CallbackController {
    public static final Companion Companion = new Companion();
    private static final String KEY_CARRIER_NAME = "SATELLITE_CARRIER_NAME";
    private static final String TAG = "SatellitePolicy";
    private final Executor bgExecutor;
    private final Handler bgHandler;
    private final CopyOnWriteArrayList<IConnectionCallback> callbacks = new CopyOnWriteArrayList<>();
    private String carrierName = "";
    private final SatellitePolicy$carrierNameObserver$1 carrierNameObserver = new SatellitePolicy$carrierNameObserver$1();
    private final Context context;
    private EvolutionConnector evolutionConnector;
    public boolean inservice;
    private final Handler mainHandler;
    private final OplusPolicyObserver oplusPolicyObserver;
    private SatelliteCallback satelliteCallback;
    public boolean satelliteEnable;
    private SatelliteProxy satelliteProxy;
    public boolean satelliteReady;
    private SatelliteReadyCallback satelliteReadyCallback;
    private final String slot;
    private StatusBarIconController statusBarIconController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IConnectionCallback {
        default void onCarrierNameChanged(String str) {
        }

        void onSatelliteConnected();

        void onSatelliteDisConnected();

        default void onServiceStateChanged(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class InnerSatelliteCallback extends SatelliteCallback implements SatelliteCallback.ModeStateChangedListener, SatelliteCallback.ServiceStateChangedListener {
        public InnerSatelliteCallback() {
        }

        public final void onModeStateStateChanged(int i, boolean z) {
            Handler handler = SatellitePolicy.this.mainHandler;
            SatellitePolicy satellitePolicy = SatellitePolicy.this;
            SatellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1 satellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1 = new SatellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1();
            satellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1.$mode = i;
            satellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1.$enable = z;
            satellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1.this$0 = satellitePolicy;
            VarHandle.storeStoreFence();
            handler.post(satellitePolicy$InnerSatelliteCallback$onModeStateStateChanged$1);
        }

        public void onServiceStateChanged(SatelliteServiceState satelliteServiceState) {
            SatellitePolicy.this.inservice = satelliteServiceState.isInservice();
            SatellitePolicy satellitePolicy = SatellitePolicy.this;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("onServiceStateChanged inservice: ", "SatellitePolicy-->", "SystemUi--Statusbar", satellitePolicy.inservice);
            }
            CopyOnWriteArrayList<IConnectionCallback> copyOnWriteArrayList = SatellitePolicy.this.callbacks;
            SatellitePolicy satellitePolicy2 = SatellitePolicy.this;
            for (IConnectionCallback iConnectionCallback : copyOnWriteArrayList) {
                if (iConnectionCallback != null) {
                    iConnectionCallback.onServiceStateChanged(satellitePolicy2.inservice);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.policy.SatellitePolicy$init$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SatellitePolicy this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.phone.policy.SatellitePolicy$init$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements EvolutionConnector.ISatelliteConnectCallback {
            public /* synthetic */ SatellitePolicy this$0;

            public final void onSatelliteConnectFail() {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "SatellitePolicy-->onSatelliteConnectFail");
                }
                super.onSatelliteConnectFail();
            }

            public final void onSatelliteConnected(SatelliteProxy satelliteProxy) {
                SatellitePolicy satellitePolicy;
                SatelliteProxy satelliteProxy2;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "SatellitePolicy-->".concat("proxy: " + satelliteProxy));
                }
                this.this$0.satelliteProxy = satelliteProxy;
                SatelliteProxy satelliteProxy3 = this.this$0.satelliteProxy;
                if (satelliteProxy3 != null) {
                    satelliteProxy3.setSatelliteReadyCallback(this.this$0.satelliteReadyCallback);
                }
                SatelliteCallback satelliteCallback = this.this$0.satelliteCallback;
                if (satelliteCallback == null || (satelliteProxy2 = (satellitePolicy = this.this$0).satelliteProxy) == null) {
                    return;
                }
                satelliteProxy2.registerStatelliteCallback(satellitePolicy.bgExecutor, satelliteCallback);
            }

            public final void onSatelliteDisConnected() {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "SatellitePolicy-->onSatelliteDisConnected");
                }
                super.onSatelliteDisConnected();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.phone.policy.SatellitePolicy$init$1$3, reason: invalid class name */
        public final class AnonymousClass3 implements IObserverListener {
            public /* synthetic */ SatellitePolicy this$0;

            @Override // com.oplusos.systemui.common.observer.IObserverListener
            public final void onChange(boolean z) {
                MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
                SatellitePolicy satellitePolicy = this.this$0;
                String globalStringValue = companion.getGlobalStringValue(satellitePolicy.context, SatellitePolicy.KEY_CARRIER_NAME);
                if (globalStringValue == null) {
                    globalStringValue = "";
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("carrierNameObserver value: ", globalStringValue, ", carrierName: ", satellitePolicy.carrierName, "SatellitePolicy-->"));
                }
                if (TextUtils.equals(satellitePolicy.carrierName, globalStringValue)) {
                    return;
                }
                satellitePolicy.carrierName = globalStringValue;
                for (IConnectionCallback iConnectionCallback : satellitePolicy.callbacks) {
                    if (iConnectionCallback != null) {
                        iConnectionCallback.onCarrierNameChanged(satellitePolicy.carrierName);
                    }
                }
            }
        }

        /* JADX WARN: Type inference failed for: r5v6, types: [com.oplus.systemui.statusbar.phone.policy.SatellitePolicy$init$1$1] */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (this.this$0.evolutionConnector == null) {
                    this.this$0.evolutionConnector = new EvolutionConnector(this.this$0.context, this.this$0.bgHandler.getLooper());
                    this.this$0.satelliteCallback = this.this$0.new InnerSatelliteCallback();
                    SatellitePolicy satellitePolicy = this.this$0;
                    final SatellitePolicy satellitePolicy2 = this.this$0;
                    satellitePolicy.satelliteReadyCallback = new SatelliteReadyCallback() { // from class: com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.init.1.1
                        public final void onSatelliteReady(int i, SatelliteReadyInfo satelliteReadyInfo) {
                            Handler handler = satellitePolicy2.mainHandler;
                            SatellitePolicy satellitePolicy3 = satellitePolicy2;
                            SatellitePolicy$init$1$1$onSatelliteReady$1 satellitePolicy$init$1$1$onSatelliteReady$1 = new SatellitePolicy$init$1$1$onSatelliteReady$1();
                            satellitePolicy$init$1$1$onSatelliteReady$1.$type = i;
                            satellitePolicy$init$1$1$onSatelliteReady$1.this$0 = satellitePolicy3;
                            VarHandle.storeStoreFence();
                            handler.post(satellitePolicy$init$1$1$onSatelliteReady$1);
                        }
                    };
                }
                EvolutionConnector evolutionConnector = this.this$0.evolutionConnector;
                if (evolutionConnector != null) {
                    SatellitePolicy satellitePolicy3 = this.this$0;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = satellitePolicy3;
                    VarHandle.storeStoreFence();
                    evolutionConnector.connect(anonymousClass2);
                }
                SatellitePolicy$carrierNameObserver$1 satellitePolicy$carrierNameObserver$1 = this.this$0.carrierNameObserver;
                SatellitePolicy satellitePolicy4 = this.this$0;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = satellitePolicy4;
                VarHandle.storeStoreFence();
                satellitePolicy$carrierNameObserver$1.addListener(anonymousClass3);
                this.this$0.carrierNameObserver.register(this.this$0.context, false);
            } catch (EvolutionException e) {
                LogUtil.e$default(LogUtil.TAG_STATUSBAR, SatellitePolicy.TAG, "EvolutionException error: " + e, null, 8);
            } catch (Exception e2) {
                LogUtil.e$default(LogUtil.TAG_STATUSBAR, SatellitePolicy.TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("other Exception: ", e2), null, 8);
            } catch (NoClassDefFoundError e3) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "SatellitePolicy-->".concat("NoClassDefFoundError error: " + e3));
                }
            }
        }
    }

    public SatellitePolicy(Context context, OplusPolicyObserver oplusPolicyObserver, StatusBarIconController statusBarIconController, Handler handler, Handler handler2, Executor executor) {
        this.context = context;
        this.oplusPolicyObserver = oplusPolicyObserver;
        this.statusBarIconController = statusBarIconController;
        this.bgHandler = handler;
        this.mainHandler = handler2;
        this.bgExecutor = executor;
        this.slot = context.getResources().getString(R.string.status_bar_satellite_slot);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(IConnectionCallback iConnectionCallback) {
        if (FeatureOption.isOplusSatelliteSupport() && !this.callbacks.contains(iConnectionCallback)) {
            this.callbacks.add(iConnectionCallback);
            if (this.satelliteReady) {
                iConnectionCallback.onSatelliteConnected();
            } else {
                iConnectionCallback.onSatelliteDisConnected();
            }
            for (IConnectionCallback iConnectionCallback2 : this.callbacks) {
                if (iConnectionCallback2 != null) {
                    iConnectionCallback2.onServiceStateChanged(this.inservice);
                }
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SatellitePolicy:");
        printWriter.println("  isSupport: " + FeatureOption.isOplusSatelliteSupport() + " " + FeatureOption.isOplusSatelliteSupport());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  satelliteEnable: ", this.satelliteEnable);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  satelliteReady: ", this.satelliteReady);
        printWriter.println("  evolutionConnector: " + this.evolutionConnector);
        printWriter.println("  callbacks: " + this.callbacks);
    }

    @Override // com.oplus.systemui.statusbar.phone.policy.IconBlockPolicy
    public List<String> getBlockList() {
        return this.satelliteEnable ? ArraysKt___ArraysKt.toList(this.context.getResources().getStringArray(R.array.config_satellite_ready_blocklist)) : super.getBlockList();
    }

    public final void init() {
        if (!FeatureOption.isOplusSatelliteSupport()) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, "not support satellite feature", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, " init:SatelliteObserver", null, 8);
        Handler handler = this.bgHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(IConnectionCallback iConnectionCallback) {
        this.callbacks.remove(iConnectionCallback);
    }
}
