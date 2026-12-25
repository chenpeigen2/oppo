package com.oplus.keyguard.settings;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PassWordShowSettingsObserver extends AbstractObserver {
    private static final String TAG = "PassWordShowSettingsObserver";
    private Context appContext;
    public boolean showPasswordEnabled;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new PassWordShowSettingsObserver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final PassWordShowSettingsObserver getInstance() {
            return (PassWordShowSettingsObserver) PassWordShowSettingsObserver.instance$delegate.getValue();
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "show_password";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getSystemUri(getKey());
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            context = this.appContext;
        }
        if (context == null) {
            KgdLogUtil.w(TAG, "onChange no context (never registered?)");
            return;
        }
        boolean z2 = MultiUserContentHelper.Companion.getSystemIntValue(context, getKey(), 1) == 1;
        if (z2 != this.showPasswordEnabled) {
            this.showPasswordEnabled = z2;
            OlockStateUtil$$ExternalSyntheticOutline0.m("onChange selfChange=", " showPasswordEnabled=", TAG, z, z2);
            super.onChange(z);
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        boolean z = MultiUserContentHelper.Companion.getSystemIntValue(context, getKey(), 1) == 1;
        this.showPasswordEnabled = z;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onRegister showPasswordEnabled=", TAG, z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void registerForUserSwitch(Context context, boolean z) {
        this.appContext = context.getApplicationContext();
        super.registerForUserSwitch(context, z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void registerForUserSwitch(Context context, int i, boolean z) {
        this.appContext = context.getApplicationContext();
        super.registerForUserSwitch(context, i, z);
    }
}
