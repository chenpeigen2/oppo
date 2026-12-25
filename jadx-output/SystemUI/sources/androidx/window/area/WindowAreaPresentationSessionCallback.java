package androidx.window.area;

import androidx.window.core.ExperimentalWindowApi;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExperimentalWindowApi
/* loaded from: classes5.dex */
public interface WindowAreaPresentationSessionCallback {
    void onContainerVisibilityChanged();

    void onSessionEnded(Throwable th);

    void onSessionStarted(WindowAreaSessionPresenter windowAreaSessionPresenter);
}
