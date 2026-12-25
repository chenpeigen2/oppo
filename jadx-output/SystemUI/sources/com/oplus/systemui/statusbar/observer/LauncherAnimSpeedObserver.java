package com.oplus.systemui.statusbar.observer;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LauncherAnimSpeedObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final Lazy INSTANCE$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new LauncherAnimSpeedObserver$$ExternalSyntheticLambda0());
    public static final String SETTINGS_LAUNCHER_ANIM_SPEED = "setting_app_startup_anim_speed";
    private static final String TAG = "LauncherAnimSpeedObserver";
    public boolean isLauncherAnimEnhanceMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final LauncherAnimSpeedObserver getINSTANCE() {
            return (LauncherAnimSpeedObserver) LauncherAnimSpeedObserver.INSTANCE$delegate.getValue();
        }

        public final LauncherAnimSpeedObserver getInstance() {
            return getINSTANCE();
        }
    }

    public static final LauncherAnimSpeedObserver getInstance() {
        return Companion.getInstance();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "setting_app_startup_anim_speed";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        updateValue();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        updateValue();
    }

    public final void updateValue() {
        ContentResolver contentResolver;
        Context context = getContext();
        int i = -1;
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            i = Settings.Secure.getInt(contentResolver, "setting_app_startup_anim_speed", -1);
            this.isLauncherAnimEnhanceMode = i == 0;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", MobileInputLogger$$ExternalSyntheticOutline0.m("updateValue settings: ", i, ", isLauncherAnimEnhanceMode: ", "LauncherAnimSpeedObserver-->", this.isLauncherAnimEnhanceMode));
        }
    }
}
