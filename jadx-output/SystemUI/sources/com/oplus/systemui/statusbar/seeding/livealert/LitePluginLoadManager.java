package com.oplus.systemui.statusbar.seeding.livealert;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.statusbar.seeding.Listener;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LitePluginLoadManager {
    private static final String KEY_SBN = "content";
    private static final String TAG = "LitePluginLoadManager";
    private final SeedlingPluginManager seedlingPluginManager;
    public static final Companion Companion = new Companion();
    private static final Lazy AUTO_LOAD_METHOD_LIST$delegate = LazyKt__LazyJVMKt.lazy(new LitePluginLoadManager$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> getAUTO_LOAD_METHOD_LIST() {
            return (List) LitePluginLoadManager.AUTO_LOAD_METHOD_LIST$delegate.getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.seeding.livealert.LitePluginLoadManager$call$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $desc;
        public /* synthetic */ String $method;
        public /* synthetic */ Runnable $runnable;
        public /* synthetic */ LitePluginLoadManager this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.seeding.livealert.LitePluginLoadManager$call$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        public final class C09751 implements Listener {
            public /* synthetic */ Runnable $runnable;
            public /* synthetic */ LitePluginLoadManager this$0;

            @Override // com.oplus.systemui.statusbar.seeding.Listener
            public /* bridge */ /* synthetic */ void onDispatchTouchEvent(MotionEvent motionEvent) {
                super.onDispatchTouchEvent(motionEvent);
            }

            @Override // com.oplus.systemui.statusbar.seeding.Listener
            public final void onPluginAdded(SeedlingPlugin seedlingPlugin, Context context) {
                Runnable runnable = this.$runnable;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "LitePluginLoadManager-->".concat("plugin added, run callback: " + runnable));
                }
                this.$runnable.run();
                this.this$0.seedlingPluginManager.removeCallback(this);
            }

            @Override // com.oplus.systemui.statusbar.seeding.Listener
            public final void onPluginRemove(SeedlingPlugin seedlingPlugin) {
                this.this$0.seedlingPluginManager.removeCallback(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.seedlingPluginManager.isPluginAvailable || !LitePluginLoadManager.Companion.getAUTO_LOAD_METHOD_LIST().contains(this.$method)) {
                return;
            }
            SeedlingPluginManager seedlingPluginManager = this.this$0.seedlingPluginManager;
            Runnable runnable = this.$runnable;
            LitePluginLoadManager litePluginLoadManager = this.this$0;
            C09751 c09751 = new C09751();
            c09751.$runnable = runnable;
            c09751.this$0 = litePluginLoadManager;
            VarHandle.storeStoreFence();
            seedlingPluginManager.addCallback(c09751);
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, LitePluginLoadManager.TAG, "request load plugin for ".concat(this.$desc), null, 8);
            this.this$0.seedlingPluginManager.requestLoadPlugin(this.$desc);
        }
    }

    public LitePluginLoadManager(SeedlingPluginManager seedlingPluginManager) {
        this.seedlingPluginManager = seedlingPluginManager;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "LitePluginLoadManager-->LitePluginLoadManager init");
        }
    }

    public final void call(String str, Bundle bundle, Runnable runnable) {
        StatusBarNotification statusBarNotification;
        int callingPid = Binder.getCallingPid();
        String key = (bundle == null || (statusBarNotification = (StatusBarNotification) bundle.getParcelable(KEY_SBN, StatusBarNotification.class)) == null) ? null : statusBarNotification.getKey();
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(callingPid, "default call ", str, " from ", " ");
        sbM4621m.append(key);
        String string = sbM4621m.toString();
        Handler main = Handler.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$method = str;
        anonymousClass1.$desc = string;
        anonymousClass1.$runnable = runnable;
        VarHandle.storeStoreFence();
        main.post(anonymousClass1);
    }
}
