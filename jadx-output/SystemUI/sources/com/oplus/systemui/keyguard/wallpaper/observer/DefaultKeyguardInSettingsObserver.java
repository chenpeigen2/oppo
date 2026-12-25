package com.oplus.systemui.keyguard.wallpaper.observer;

import android.content.Context;
import android.net.Uri;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultKeyguardInSettingsObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DefaultKeyguardInSettingsObserver";
    private final Context context;
    public boolean isDefaultKeyguard;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DefaultKeyguardInSettingsObserver(Context context) {
        this.context = context;
        this.isDefaultKeyguard = KeyguardUtils.Companion.isDefaultKeyguardInSettings(context);
        register(context, false);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Context getContext() {
        return this.context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        boolean zIsDefaultKeyguardInSettings = KeyguardUtils.Companion.isDefaultKeyguardInSettings(this.context);
        this.isDefaultKeyguard = zIsDefaultKeyguardInSettings;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onChange: isDefaultKeyguard = ", TAG, zIsDefaultKeyguardInSettings);
        super.onChange(z);
    }

    public final void onOplusKeyguardLoad() {
        boolean zIsDefaultKeyguardInSettings = KeyguardUtils.Companion.isDefaultKeyguardInSettings(this.context);
        this.isDefaultKeyguard = zIsDefaultKeyguardInSettings;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onOplusKeyguardLoad: isDefaultKeyguard = ", TAG, zIsDefaultKeyguardInSettings);
    }
}
