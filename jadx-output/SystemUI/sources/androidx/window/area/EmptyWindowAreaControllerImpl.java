package androidx.window.area;

import android.app.Activity;
import androidx.core.util.Consumer;
import androidx.window.core.ExperimentalWindowApi;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmptyWindowAreaControllerImpl extends WindowAreaController {
    public static final /* synthetic */ int $r8$clinit = 0;

    @Override // androidx.window.area.WindowAreaController
    public void addWindowAreasListener(Executor executor, Consumer consumer) {
        EmptyWindowAreaControllerImpl$$ExternalSyntheticLambda0 emptyWindowAreaControllerImpl$$ExternalSyntheticLambda0 = new EmptyWindowAreaControllerImpl$$ExternalSyntheticLambda0();
        emptyWindowAreaControllerImpl$$ExternalSyntheticLambda0.f$0 = consumer;
        VarHandle.storeStoreFence();
        executor.execute(emptyWindowAreaControllerImpl$$ExternalSyntheticLambda0);
    }

    @Override // androidx.window.area.WindowAreaController
    @ExperimentalWindowApi
    public WindowAreaSessionPresenter getActivePresentationSession(WindowAreaToken windowAreaToken) {
        return null;
    }

    @Override // androidx.window.area.WindowAreaController
    @ExperimentalWindowApi
    public void presentContentOnWindowArea(WindowAreaToken windowAreaToken, Activity activity, Executor executor, WindowAreaPresentationSessionCallback windowAreaPresentationSessionCallback) {
        windowAreaPresentationSessionCallback.onSessionEnded(new IllegalStateException("There are no WindowAreas"));
    }

    @Override // androidx.window.area.WindowAreaController
    public void removeWindowAreasListener(Consumer consumer) {
    }

    @Override // androidx.window.area.WindowAreaController
    public void transferToWindowArea(WindowAreaToken windowAreaToken, Activity activity) {
        throw new IllegalStateException("There are no WindowAreas");
    }
}
