package androidx.window.layout.adapter;

import android.content.Context;
import androidx.core.util.Consumer;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.layout.SupportedPosture;
import androidx.window.layout.WindowLayoutInfo;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface WindowBackend {
    @RequiresWindowSdkExtension
    static /* synthetic */ void getSupportedPostures$annotations() {
    }

    @RequiresWindowSdkExtension
    WindowLayoutInfo getCurrentWindowLayoutInfo(Context context);

    @RequiresWindowSdkExtension
    List<SupportedPosture> getSupportedPostures();

    void registerLayoutChangeCallback(Context context, Executor executor, Consumer consumer);

    void unregisterLayoutChangeCallback(Consumer consumer);
}
