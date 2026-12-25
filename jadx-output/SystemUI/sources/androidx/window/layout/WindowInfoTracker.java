package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.core.util.Consumer;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.layout.adapter.EngagementModeBackendApi0;
import androidx.window.layout.adapter.WindowBackend;
import androidx.window.layout.adapter.sidecar.SidecarWindowBackend;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface WindowInfoTracker {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = Reflection.getOrCreateKotlinClass(WindowInfoTracker.class).getSimpleName();
        private static final Lazy extensionBackend$delegate = LazyKt__LazyJVMKt.lazy(new WindowInfoTracker$Companion$$ExternalSyntheticLambda0());
        private static WindowInfoTrackerDecorator decorator = EmptyDecorator.INSTANCE;

        private Companion() {
        }

        public static /* synthetic */ void getExtensionBackend$window$annotations() {
        }

        public final WindowBackend getExtensionBackend$window() {
            return (WindowBackend) extensionBackend$delegate.getValue();
        }

        public final WindowInfoTracker getOrCreate(Context context) {
            WindowBackend extensionBackend$window = getExtensionBackend$window();
            if (extensionBackend$window == null) {
                extensionBackend$window = SidecarWindowBackend.Companion.getInstance(context);
            }
            return decorator.decorate(new WindowInfoTrackerImpl(new WindowMetricsCalculatorCompat(0), extensionBackend$window, WindowSdkExtensions.Companion.getInstance(), EngagementModeBackendApi0.Companion.getInstance(context)));
        }

        public final void overrideDecorator(WindowInfoTrackerDecorator windowInfoTrackerDecorator) {
            decorator = windowInfoTrackerDecorator;
        }
    }

    static WindowInfoTracker getOrCreate(Context context) {
        return Companion.getOrCreate(context);
    }

    @RequiresWindowSdkExtension
    static /* synthetic */ void getSupportedPostures$annotations() {
    }

    static void overrideDecorator(WindowInfoTrackerDecorator windowInfoTrackerDecorator) {
        Companion.overrideDecorator(windowInfoTrackerDecorator);
    }

    @RequiresWindowSdkExtension
    default WindowLayoutInfo getCurrentWindowLayoutInfo(Context context) {
        throw new NotImplementedError("Method was not implemented.");
    }

    @RequiresWindowSdkExtension
    default List<SupportedPosture> getSupportedPostures() {
        throw new NotImplementedError("Method was not implemented.");
    }

    default void registerWindowLayoutInfoListener(Context context, Executor executor, Consumer consumer) {
        throw new NotImplementedError("Method was not implemented.");
    }

    default void unregisterWindowLayoutInfoListener(Consumer consumer) {
        throw new NotImplementedError("Method was not implemented.");
    }

    Flow windowLayoutInfo(Activity activity);

    default Flow windowLayoutInfo(Context context) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Flow flowWindowLayoutInfo = activity != null ? windowLayoutInfo(activity) : null;
        if (flowWindowLayoutInfo != null) {
            return flowWindowLayoutInfo;
        }
        throw new NotImplementedError("Must override windowLayoutInfo(context) and provide an implementation.");
    }
}
