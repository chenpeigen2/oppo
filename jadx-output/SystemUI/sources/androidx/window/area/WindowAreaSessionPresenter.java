package androidx.window.area;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.window.core.ExperimentalWindowApi;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExperimentalWindowApi
/* loaded from: classes5.dex */
public interface WindowAreaSessionPresenter extends AutoCloseable {
    Context getContext();

    Window getWindow();

    void setContentView(View view);
}
