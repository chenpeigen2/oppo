package com.android.systemui.plugins;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemProperties;
import com.android.systemui.R;
import com.android.systemui.dagger.PluginModule;
import com.android.systemui.shared.plugins.PackageConfig;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginEnvironment;
import com.android.systemui.shared.plugins.PluginManagerImpl;
import com.android.systemui.shared.plugins.PluginPrefs;
import com.android.systemui.shared.plugins.VersionChecker;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import java.util.Arrays;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PluginsModule {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    public abstract VersionChecker bindVersionCheckerImpl(VersionChecker.Impl impl);

    public abstract PluginEnabler bindsPluginEnablerImpl(PluginEnablerImpl pluginEnablerImpl);

    public abstract PluginManager providesPluginManager(PluginManagerImpl pluginManagerImpl);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClassLoader provideClassLoader() {
            ClassLoader classLoader = PluginModule.class.getClassLoader();
            classLoader.getClass();
            return classLoader;
        }

        public final PluginEnvironment providesEnvironment(boolean z) {
            return new PluginEnvironment(3, z, SystemProperties.getBoolean("debug.sysui.plugins", false));
        }

        public final PackageConfig providesPackageConfig(Context context) throws Resources.NotFoundException {
            String[] stringArray = context.getResources().getStringArray(R.array.config_pluginAllowlist);
            return new PackageConfig((String[]) Arrays.copyOf(stringArray, stringArray.length));
        }

        public final Executor providesPluginExecutor(ThreadFactory threadFactory) {
            return ((ThreadFactoryImpl) threadFactory).buildExecutorOnNewThread("plugin");
        }

        public final PluginPrefs providesPluginPrefs(Context context) {
            return new PluginPrefs(context);
        }

        private Companion() {
        }
    }
}
