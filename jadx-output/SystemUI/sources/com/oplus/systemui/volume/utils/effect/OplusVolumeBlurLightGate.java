package com.oplus.systemui.volume.utils.effect;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.oplus.systemui.volume.utils.material.VolumeMaterialCapability;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusVolumeBlurLightGate {
    public static final OplusVolumeBlurLightGate INSTANCE = new OplusVolumeBlurLightGate();
    private static final String MATERIAL_STROKE_ENABLE_KEY = "system_material_stroke_enable";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.utils.effect.OplusVolumeBlurLightGate$registerEnableStateObserver$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $appContext;
        public /* synthetic */ OplusVolumeBlurLightGate$registerEnableStateObserver$observer$1 $observer;

        @Override // java.lang.Runnable
        public final void run() {
            this.$appContext.getContentResolver().unregisterContentObserver(this.$observer);
        }
    }

    public static final boolean isMaterialStrokeSettingEnabled(Context context) {
        return VolumeMaterialCapability.Companion.isMaterialStrokeSettingEnabled(context);
    }

    public static final boolean isVolumeBlurLightEnabled(Context context, boolean z) {
        return VolumeMaterialCapability.Companion.isLightPackageEnabled(context, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.ContentObserver, com.oplus.systemui.volume.utils.effect.OplusVolumeBlurLightGate$registerEnableStateObserver$observer$1] */
    public static final Runnable registerEnableStateObserver(Context context, final Runnable runnable) {
        Context applicationContext = context.getApplicationContext();
        final Handler handler = new Handler(Looper.getMainLooper());
        ?? r1 = new ContentObserver(handler) { // from class: com.oplus.systemui.volume.utils.effect.OplusVolumeBlurLightGate$registerEnableStateObserver$observer$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                runnable.run();
            }
        };
        applicationContext.getContentResolver().registerContentObserver(Settings.System.getUriFor(MATERIAL_STROKE_ENABLE_KEY), false, r1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$appContext = applicationContext;
        anonymousClass1.$observer = r1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
