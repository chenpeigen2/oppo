package com.android.systemui.mediaprojection.appselector.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.WindowManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TaskPreviewSizeProvider implements CallbackController, ConfigurationController.ConfigurationListener, DefaultLifecycleObserver {
    private final ConfigurationController configurationController;
    private final Context context;
    private final WindowManager windowManager;
    private final WindowMetricsProvider windowMetricsProvider;
    private final Rect size = calculateSize();
    private final ArrayList<TaskPreviewSizeListener> listeners = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface TaskPreviewSizeListener {
        void onTaskSizeChanged(Rect rect);
    }

    public TaskPreviewSizeProvider(Context context, WindowMetricsProvider windowMetricsProvider, ConfigurationController configurationController, WindowManager windowManager) {
        this.context = context;
        this.windowMetricsProvider = windowMetricsProvider;
        this.configurationController = configurationController;
        this.windowManager = windowManager;
    }

    public final Rect calculateSize() {
        Rect maximumWindowBounds = this.windowMetricsProvider.getMaximumWindowBounds();
        int iHeight = maximumWindowBounds.height();
        int iWidth = maximumWindowBounds.width();
        int i = Utilities.isLargeScreen(this.windowManager, this.context.getResources()) ? iHeight - this.windowMetricsProvider.getCurrentWindowInsets().bottom : iHeight;
        Rect rect = new Rect(0, 0, iWidth, i);
        rect.scale((i / iHeight) / 4.0f);
        return rect;
    }

    public final Rect getSize() {
        return this.size;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        Rect rectCalculateSize = calculateSize();
        if (rectCalculateSize.equals(this.size)) {
            return;
        }
        this.size.set(rectCalculateSize);
        ArrayList<TaskPreviewSizeListener> arrayList = this.listeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TaskPreviewSizeListener taskPreviewSizeListener = arrayList.get(i);
            i++;
            taskPreviewSizeListener.onTaskSizeChanged(this.size);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        this.configurationController.addCallback(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        this.configurationController.removeCallback(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(TaskPreviewSizeListener taskPreviewSizeListener) {
        this.listeners.add(taskPreviewSizeListener);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(TaskPreviewSizeListener taskPreviewSizeListener) {
        this.listeners.remove(taskPreviewSizeListener);
    }
}
