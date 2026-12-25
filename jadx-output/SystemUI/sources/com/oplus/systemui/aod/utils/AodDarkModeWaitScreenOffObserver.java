package com.oplus.systemui.aod.utils;

import android.app.UiModeManager;
import android.content.Context;
import android.net.Uri;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodDarkModeWaitScreenOffObserver extends AbstractObserver {
    public static final String TAG = "AodDarkModeWaitScreenOffObserver";
    private static volatile AodDarkModeWaitScreenOffObserver instance;
    public static volatile boolean isDarkModeWaitScreenOffState;
    private static UiModeManager uiModeManager;
    public static final Companion Companion = new Companion();
    private static final Lazy method$delegate = LazyKt__LazyJVMKt.lazy(new AodDarkModeWaitScreenOffObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        private final Method getMethod() {
            return (Method) AodDarkModeWaitScreenOffObserver.method$delegate.getValue();
        }

        public final AodDarkModeWaitScreenOffObserver getInstance(Context context) {
            AodDarkModeWaitScreenOffObserver aodDarkModeWaitScreenOffObserver;
            Context applicationContext = context.getApplicationContext();
            if (AodDarkModeWaitScreenOffObserver.uiModeManager == null) {
                AodDarkModeWaitScreenOffObserver.uiModeManager = (UiModeManager) applicationContext.getSystemService(UiModeManager.class);
            }
            AodDarkModeWaitScreenOffObserver aodDarkModeWaitScreenOffObserver2 = AodDarkModeWaitScreenOffObserver.instance;
            if (aodDarkModeWaitScreenOffObserver2 != null) {
                return aodDarkModeWaitScreenOffObserver2;
            }
            synchronized (this) {
                aodDarkModeWaitScreenOffObserver = AodDarkModeWaitScreenOffObserver.instance;
                if (aodDarkModeWaitScreenOffObserver == null) {
                    aodDarkModeWaitScreenOffObserver = new AodDarkModeWaitScreenOffObserver(context.getApplicationContext());
                    AodDarkModeWaitScreenOffObserver.instance = aodDarkModeWaitScreenOffObserver;
                }
            }
            return aodDarkModeWaitScreenOffObserver;
        }

        public final boolean isNeedChangeDarkMode() {
            if (AodDarkModeWaitScreenOffObserver.isDarkModeWaitScreenOffState) {
                Method method = getMethod();
                Object objInvoke = method != null ? method.invoke(AodDarkModeWaitScreenOffObserver.uiModeManager, null) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.utils.AodDarkModeWaitScreenOffObserver$onChange$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AodDarkModeWaitScreenOffObserver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Companion companion = AodDarkModeWaitScreenOffObserver.Companion;
            String systemStringValueForCurUser = AbsSettingsValueProxy.getSystemStringValueForCurUser(this.this$0.getContext(), "dark_mode_wait_screen_off_state");
            boolean z = false;
            if (systemStringValueForCurUser != null && systemStringValueForCurUser.equals("1")) {
                z = true;
            }
            AodDarkModeWaitScreenOffObserver.isDarkModeWaitScreenOffState = z;
            LogUtil.i$default(LogUtil.TAG_AOD, AodDarkModeWaitScreenOffObserver.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isDarkModeWaitScreenOffState : ", AodDarkModeWaitScreenOffObserver.isDarkModeWaitScreenOffState), null, 8);
        }
    }

    public AodDarkModeWaitScreenOffObserver(Context context) {
        Companion.getClass();
        if (uiModeManager == null) {
            uiModeManager = (UiModeManager) context.getSystemService(UiModeManager.class);
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "dark_mode_wait_screen_off_state";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        OCDHandler oCDHandler = AodThreadUtil.getsWorkHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oCDHandler.post(anonymousClass1);
    }
}
