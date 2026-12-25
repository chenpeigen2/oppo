package com.android.settingslib.core.instrumentation;

import android.view.View;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.TwoStatePreference;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.jank.InteractionJankMonitor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SettingsJankMonitor {
    public static final SettingsJankMonitor INSTANCE = new SettingsJankMonitor();
    public static final InteractionJankMonitor jankMonitor = InteractionJankMonitor.getInstance();
    public static final ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();

    public static final void detectSwitchPreferenceClickJank(RecyclerView recyclerView, TwoStatePreference twoStatePreference) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        PreferenceGroupAdapter preferenceGroupAdapter = adapter instanceof PreferenceGroupAdapter ? (PreferenceGroupAdapter) adapter : null;
        if (preferenceGroupAdapter == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(preferenceGroupAdapter.getPreferenceAdapterPosition(twoStatePreference))) == null) {
            return;
        }
        detectToggleJank(twoStatePreference.getKey(), viewHolderFindViewHolderForAdapterPosition.itemView);
    }

    public static final void detectToggleJank(String str, View view) {
        InteractionJankMonitor.Configuration.Builder builderWithView = InteractionJankMonitor.Configuration.Builder.withView(57, view);
        if (str != null) {
            builderWithView.setTag(str);
        }
        if (jankMonitor.begin(builderWithView)) {
            scheduledExecutorService.schedule(new SettingsJankMonitor$$ExternalSyntheticLambda0(), 300L, TimeUnit.MILLISECONDS);
        }
    }

    public static /* synthetic */ void getMONITORED_ANIMATION_DURATION_MS$annotations() {
    }
}
