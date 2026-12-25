package com.android.systemui.dreams.dagger;

import android.R;
import android.annotation.Nullable;
import android.app.DreamManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import com.android.dream.lowlight.dagger.LowLightDreamComponent;
import com.android.settingslib.dream.DreamBackend;
import com.android.systemui.dreams.DreamOverlayService;
import com.android.systemui.dreams.SystemDialogsCloser;
import com.android.systemui.lowlightclock.LowLightClockDreamService;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.user.utils.UserScopedServiceImpl;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DreamModule {
    static DreamBackend providesDreamBackend(Context context) {
        if (DreamBackend.sInstance == null) {
            DreamBackend.sInstance = new DreamBackend(context);
        }
        return DreamBackend.sInstance;
    }

    static DreamManager providesDreamManager(Context context) {
        DreamManager dreamManager = (DreamManager) context.getSystemService(DreamManager.class);
        Objects.requireNonNull(dreamManager);
        return dreamManager;
    }

    static boolean providesDreamOnlyEnabledForDockUser(Resources resources) {
        return resources.getBoolean(R.bool.config_enableMultiUserUI);
    }

    static Boolean providesDreamOverlayEnabled(PackageManager packageManager, ComponentName componentName) {
        try {
            return Boolean.valueOf(packageManager.getServiceInfo(componentName, 128).enabled);
        } catch (PackageManager.NameNotFoundException unused) {
            return Boolean.FALSE;
        }
    }

    static Optional<Object> providesDreamOverlayNotificationCountProvider() {
        return Optional.empty();
    }

    static ComponentName providesDreamOverlayService(Context context) {
        return new ComponentName(context, (Class<?>) DreamOverlayService.class);
    }

    static String providesDreamOverlayWindowTitle(Resources resources) {
        return resources.getString(com.android.systemui.R.string.app_label);
    }

    static boolean providesDreamSupported(Resources resources) {
        return resources.getBoolean(R.bool.config_enableNetworkLocationOverlay);
    }

    @Nullable
    static ComponentName providesHomeControlPanelComponent(Context context) throws Resources.NotFoundException {
        String string = context.getResources().getString(com.android.systemui.R.string.config_homePanelDreamComponent);
        if (string.isEmpty()) {
            return null;
        }
        return ComponentName.unflattenFromString(string);
    }

    static ComponentName providesLowLightClockDream(Context context) {
        return new ComponentName(context, (Class<?>) LowLightClockDreamService.class);
    }

    static LowLightDreamComponent providesLowLightDreamComponent(LowLightDreamComponent.Factory factory, DreamManager dreamManager, ComponentName componentName) {
        factory.create();
        return null;
    }

    @Nullable
    static ComponentName providesLowLightDreamService(Context context, ComponentName componentName) {
        return componentName;
    }

    static SystemDialogsCloser providesSystemDialogsCloser(Context context) {
        DreamModule$$ExternalSyntheticLambda0 dreamModule$$ExternalSyntheticLambda0 = new DreamModule$$ExternalSyntheticLambda0();
        dreamModule$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        return dreamModule$$ExternalSyntheticLambda0;
    }

    static TouchInsetManager providesTouchInsetManager(Executor executor) {
        TouchInsetManager touchInsetManager = new TouchInsetManager();
        touchInsetManager.mSessionRegions = new HashMap();
        touchInsetManager.mLastAffectedSurfaces = new HashMap();
        touchInsetManager.mExecutor = executor;
        VarHandle.storeStoreFence();
        return touchInsetManager;
    }

    static UserScopedService providesUserScopedDreamManager(Context context) {
        return new UserScopedServiceImpl(context, DreamManager.class);
    }
}
