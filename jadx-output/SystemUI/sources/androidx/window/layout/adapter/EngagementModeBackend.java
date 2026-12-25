package androidx.window.layout.adapter;

import android.content.Context;
import androidx.core.util.Consumer;
import androidx.window.layout.WindowLayoutInfo;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface EngagementModeBackend {
    void addEngagementLayoutChangeCallback(Context context, Executor executor, Consumer consumer);

    WindowLayoutInfo.EngagementMode engagementMode(Context context);

    WindowLayoutInfo.EngagementMode getCurrentEngagementLayoutMode(Context context);

    void removeEngagementLayoutChangeCallback(Consumer consumer);
}
