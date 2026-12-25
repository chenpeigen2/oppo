package androidx.window.area;

import android.app.Activity;
import android.util.Log;
import androidx.core.util.Consumer;
import androidx.window.core.BuildConfig;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.core.ExtensionsUtil;
import androidx.window.core.VerificationMode;
import androidx.window.extensions.area.WindowAreaComponent;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowAreaController {
    public static final Companion Companion = new Companion(0);
    private static final String TAG = Reflection.getOrCreateKotlinClass(WindowAreaController.class).getSimpleName();
    private static WindowAreaControllerDecorator decorator = EmptyDecorator.INSTANCE;
    private static final Lazy windowAreaController$delegate = LazyKt__LazyJVMKt.lazy(new WindowAreaController$$ExternalSyntheticLambda0());

    public static WindowAreaController $r8$lambda$j7Kx8yAInJcI3zwNOZ3u47W79R4() {
        WindowAreaComponent windowAreaComponent = null;
        try {
            ClassLoader classLoader = Companion.getClass().getClassLoader();
            if (classLoader != null) {
                windowAreaComponent = new SafeWindowAreaComponentProvider(classLoader).getWindowAreaComponent();
            }
        } catch (Throwable th) {
            if (BuildConfig.INSTANCE.getVerificationMode() == VerificationMode.LOG) {
                Log.d(TAG, "Failed to load WindowExtensions: " + th.getMessage());
            }
        }
        return (windowAreaComponent == null || ExtensionsUtil.INSTANCE.getSafeVendorApiLevel() < 3) ? new EmptyWindowAreaControllerImpl() : new WindowAreaControllerImpl(windowAreaComponent);
    }

    public static final WindowAreaController getOrCreate() {
        return Companion.getOrCreate();
    }

    public static final void overrideDecorator(WindowAreaControllerDecorator windowAreaControllerDecorator) {
        Companion.overrideDecorator(windowAreaControllerDecorator);
    }

    public abstract void addWindowAreasListener(Executor executor, Consumer consumer);

    @ExperimentalWindowApi
    public abstract WindowAreaSessionPresenter getActivePresentationSession(WindowAreaToken windowAreaToken);

    @ExperimentalWindowApi
    public abstract void presentContentOnWindowArea(WindowAreaToken windowAreaToken, Activity activity, Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback);

    public abstract void removeWindowAreasListener(Consumer consumer);

    public abstract void transferToWindowArea(WindowAreaToken windowAreaToken, Activity activity);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private final WindowAreaController getWindowAreaController() {
            return (WindowAreaController) WindowAreaController.windowAreaController$delegate.getValue();
        }

        public final WindowAreaController getOrCreate() {
            return WindowAreaController.decorator.decorate(getWindowAreaController());
        }

        public final void overrideDecorator(WindowAreaControllerDecorator windowAreaControllerDecorator) {
            WindowAreaController.decorator = windowAreaControllerDecorator;
        }

        private Companion() {
        }
    }
}
