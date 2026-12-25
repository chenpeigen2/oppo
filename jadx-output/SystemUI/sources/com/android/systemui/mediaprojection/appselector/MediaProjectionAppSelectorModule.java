package com.android.systemui.mediaprojection.appselector;

import android.content.ComponentName;
import android.content.Context;
import com.android.launcher3.icons.IconFactory;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaProjectionAppSelectorModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final ConfigurationController bindConfigurationController(Context context, ConfigurationControllerImpl.Factory factory) {
            return factory.create(context);
        }

        public final IconFactory bindIconFactory(Context context) {
            return IconFactory.obtain(context);
        }

        public final ComponentName provideAppSelectorComponentName(Context context) {
            return new ComponentName(context, (Class<?>) MediaProjectionAppSelectorActivity.class);
        }

        public final CoroutineScope provideCoroutineScope(CoroutineScope coroutineScope) {
            return CoroutineScopeKt.CoroutineScope(coroutineScope.getCoroutineContext().plus(SupervisorKt.SupervisorJob(null)).plus(TracingKt.newTracingContext("MediaProjectionAppSelectorScope")));
        }
    }
}
