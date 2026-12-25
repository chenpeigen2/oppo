package com.oplus.systemui.statusbar.seeding.livealert;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LiteUmsLoader {
    private static final String AUTHORITY = "com.oplus.pantanal.ums.cardservice.provider.CardServiceClientProvider";
    public static final Companion Companion = new Companion();
    private static final String METHOD_PULL_UMS = "pullUmsProcess";
    private static final String RESULT_KEY = "success";
    private static final String TAG = "LiteUmsLoader";
    private final Context context;
    public boolean needRetry;
    private final Lazy networkMonitor$delegate;
    private final Runnable runnable;
    private final Lazy userListener$delegate;
    private final Lazy retryDelayMs$delegate = LazyKt__LazyJVMKt.lazy(new LiteUmsLoader$$ExternalSyntheticLambda0());
    private Handler workHandler = SystemUIThreadUtil.getWorkHandler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NetworkMonitor {
        private final LiteUmsLoader$NetworkMonitor$callback$1 callback;
        private ConnectivityManager connectivityManager;
        public boolean isActive;
        public boolean isRegistered;

        /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader$NetworkMonitor$callback$1] */
        public NetworkMonitor() {
            this.connectivityManager = (ConnectivityManager) LiteUmsLoader.this.context.getSystemService("connectivity");
            this.callback = new ConnectivityManager.NetworkCallback() { // from class: com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader$NetworkMonitor$callback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(Network network) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        Log.d("SystemUi--Statusbar", "LiteUmsLoader-->".concat("NetworkCallback, onAvailable " + network));
                    }
                    LiteUmsLoader.NetworkMonitor.access$notifyIfChanged(this.this$0, network);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        Log.d("SystemUi--Statusbar", "LiteUmsLoader-->NetworkCallback, onLost. delay check.");
                    }
                    Handler handler = liteUmsLoader.workHandler;
                    LiteUmsLoader.NetworkMonitor networkMonitor = this.this$0;
                    LiteUmsLoader.AnonymousClass2 anonymousClass2 = new LiteUmsLoader.AnonymousClass2(2);
                    anonymousClass2.this$0 = networkMonitor;
                    VarHandle.storeStoreFence();
                    handler.postDelayed(anonymousClass2, 1000L);
                }
            };
        }

        public static final void access$notifyIfChanged(NetworkMonitor networkMonitor, Network network) {
            if (network == null) {
                network = networkMonitor.connectivityManager.getActiveNetwork();
            }
            boolean zIsNetworkActive = networkMonitor.isNetworkActive(network);
            if (networkMonitor.isActive != zIsNetworkActive) {
                networkMonitor.isActive = zIsNetworkActive;
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, LiteUmsLoader.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("notifyIfChanged, isActive=", zIsNetworkActive), null, 8);
                LiteUmsLoader.access$onNetworkChanged(LiteUmsLoader.this, networkMonitor.isActive);
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "LiteUmsLoader-->".concat("notifyIfChanged, isActive not changed for " + network + " (" + networkMonitor.isActive + ")."));
            }
        }

        public final boolean isNetworkActive(Network network) {
            NetworkCapabilities networkCapabilities;
            if (network == null || (networkCapabilities = this.connectivityManager.getNetworkCapabilities(network)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(2) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4) || networkCapabilities.hasTransport(5);
        }

        public final void start() {
            boolean zIsNetworkActive = isNetworkActive(this.connectivityManager.getActiveNetwork());
            this.isActive = zIsNetworkActive;
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, LiteUmsLoader.TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("start monitor, isActive: ", ", isRegistered: ", zIsNetworkActive, this.isRegistered), null, 8);
            boolean z = this.isActive;
            LiteUmsLoader liteUmsLoader = LiteUmsLoader.this;
            if (z) {
                LiteUmsLoader.access$onNetworkChanged(liteUmsLoader, true);
            } else {
                if (this.isRegistered) {
                    return;
                }
                this.isRegistered = true;
                this.connectivityManager.registerDefaultNetworkCallback(this.callback, liteUmsLoader.workHandler);
            }
        }

        public final void stop() {
            Object objM10817constructorimpl;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "LiteUmsLoader-->stop monitor");
            }
            if (this.isRegistered) {
                try {
                    this.connectivityManager.unregisterNetworkCallback(this.callback);
                    this.isRegistered = false;
                    this.isActive = false;
                    objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    LogUtil.w$default(LogUtil.TAG_STATUSBAR, LiteUmsLoader.TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("stop monitor error: ", thM10818exceptionOrNullimpl), null, 8);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader$destroy$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r5 = this;
                int r0 = r5.$r8$classId
                r1 = 0
                switch(r0) {
                    case 0: goto L82;
                    case 1: goto Le;
                    default: goto L6;
                }
            L6:
                java.lang.Object r5 = r5.this$0
                com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader$NetworkMonitor r5 = (com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader.NetworkMonitor) r5
                com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader.NetworkMonitor.access$notifyIfChanged(r5, r1)
                return
            Le:
                com.oplusos.systemui.common.multiuser.MultiUserContentHelper$Companion r0 = com.oplusos.systemui.common.multiuser.MultiUserContentHelper.Companion
                java.lang.Object r2 = r5.this$0
                com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader r2 = (com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader) r2
                android.content.Context r2 = com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader.access$getContext$p(r2)
                android.content.Context r0 = r0.getCurrentUserContext(r2)
                java.lang.Object r5 = r5.this$0
                com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader r5 = (com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader) r5
                if (r0 == 0) goto L42
                android.content.ContentResolver r2 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L40
                if (r2 == 0) goto L42
                java.lang.String r3 = "com.oplus.pantanal.ums.cardservice.provider.CardServiceClientProvider"
                java.lang.String r4 = "pullUmsProcess"
                android.os.Bundle r2 = r2.call(r3, r4, r1, r1)     // Catch: java.lang.Throwable -> L40
                if (r2 == 0) goto L42
                java.lang.String r3 = "success"
                boolean r2 = r2.getBoolean(r3)     // Catch: java.lang.Throwable -> L40
                com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader.access$onUmsLoadResult(r5, r2)     // Catch: java.lang.Throwable -> L40
                kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L40
                goto L43
            L40:
                r5 = move-exception
                goto L48
            L42:
                r5 = r1
            L43:
                java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)     // Catch: java.lang.Throwable -> L40
                goto L50
            L48:
                java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
                java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)
            L50:
                java.lang.Throwable r5 = kotlin.Result.m10818exceptionOrNullimpl(r5)
                if (r5 == 0) goto L81
                if (r0 == 0) goto L61
                int r0 = r0.getUserId()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L62
            L61:
                r0 = r1
            L62:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "call ums error for userId: "
                r2.<init>(r3)
                r2.append(r0)
                java.lang.String r0 = ", error: "
                r2.append(r0)
                r2.append(r5)
                java.lang.String r5 = r2.toString()
                r0 = 8
                java.lang.String r2 = "Statusbar"
                java.lang.String r3 = "LiteUmsLoader"
                com.oplusos.systemui.common.util.LogUtil.w$default(r2, r3, r5, r1, r0)
            L81:
                return
            L82:
                java.lang.Object r5 = r5.this$0
                com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader r5 = (com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader) r5
                com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader.access$cleanup(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader.AnonymousClass2.run():void");
        }
    }

    public LiteUmsLoader(Context context) {
        this.context = context;
        LiteUmsLoader$$ExternalSyntheticLambda1 liteUmsLoader$$ExternalSyntheticLambda1 = new LiteUmsLoader$$ExternalSyntheticLambda1(0);
        liteUmsLoader$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.networkMonitor$delegate = LazyKt__LazyJVMKt.lazy(liteUmsLoader$$ExternalSyntheticLambda1);
        int i = 1;
        this.needRetry = true;
        LiteUmsLoader$$ExternalSyntheticLambda1 liteUmsLoader$$ExternalSyntheticLambda12 = new LiteUmsLoader$$ExternalSyntheticLambda1(i);
        liteUmsLoader$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.userListener$delegate = LazyKt__LazyJVMKt.lazy(liteUmsLoader$$ExternalSyntheticLambda12);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.runnable = anonymousClass2;
    }

    public static final void access$cleanup(LiteUmsLoader liteUmsLoader) {
        liteUmsLoader.workHandler.removeCallbacks(liteUmsLoader.runnable);
        liteUmsLoader.getNetworkMonitor().stop();
        liteUmsLoader.needRetry = true;
    }

    public static final void access$onNetworkChanged(LiteUmsLoader liteUmsLoader, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onNetworkChanged isActive: ", ", needRetry: ", "LiteUmsLoader-->", z, liteUmsLoader.needRetry));
        }
        Handler handler = liteUmsLoader.workHandler;
        if (z) {
            liteUmsLoader.needRetry = true;
            handler.post(liteUmsLoader.runnable);
        } else if (z) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        } else {
            handler.removeCallbacks(liteUmsLoader.runnable);
        }
    }

    public static final void access$onUmsLoadResult(LiteUmsLoader liteUmsLoader, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            boolean z2 = liteUmsLoader.needRetry;
            long retryDelayMs = liteUmsLoader.getRetryDelayMs();
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onUmsLoadResult: isSuccess=", ", needRetry=", ", delay: ", z, z2);
            sbM.append(retryDelayMs);
            Log.d("SystemUi--Statusbar", "LiteUmsLoader-->".concat(sbM.toString()));
        }
        if (z || !liteUmsLoader.needRetry) {
            liteUmsLoader.getNetworkMonitor().stop();
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "LiteUmsLoader-->schedule retry");
        }
        liteUmsLoader.workHandler.postDelayed(liteUmsLoader.runnable, liteUmsLoader.getRetryDelayMs());
        liteUmsLoader.needRetry = false;
    }

    public static final void access$resetState(LiteUmsLoader liteUmsLoader) {
        liteUmsLoader.workHandler.removeCallbacks(liteUmsLoader.runnable);
        liteUmsLoader.needRetry = true;
        NetworkMonitor networkMonitor = liteUmsLoader.getNetworkMonitor();
        networkMonitor.stop();
        networkMonitor.isActive = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NetworkMonitor getNetworkMonitor() {
        return (NetworkMonitor) this.networkMonitor$delegate.getValue();
    }

    private final long getRetryDelayMs() {
        return ((Number) this.retryDelayMs$delegate.getValue()).longValue();
    }

    private final LiteUmsLoader$userListener$2$1 getUserListener() {
        return (LiteUmsLoader$userListener$2$1) this.userListener$delegate.getValue();
    }

    public final void destroy() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "LiteUmsLoader-->destroy");
        }
        MultiUserManager.Companion.getInstance().removeListener(getUserListener());
        Handler handler = this.workHandler;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
    }

    public final void init() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "LiteUmsLoader-->init");
        }
        MultiUserManager.Companion.getInstance().addListener(getUserListener());
    }
}
