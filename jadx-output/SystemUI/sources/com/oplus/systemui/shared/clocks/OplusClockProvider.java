package com.oplus.systemui.shared.clocks;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPickerConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.heytap.accessory.constant.AFConstants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusClockProvider implements ClockProvider {
    private final Context context;
    private ClockMessageBuffers messageBuffers;

    public OplusClockProvider(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public abstract ClockController createClock(Context context, ClockSettings clockSettings);

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public ClockPickerConfig getClockPickerConfig(ClockSettings clockSettings) {
        return new ClockPickerConfig("", "", "", getContext().getResources().getDrawable(R.drawable.clock_default_thumbnail, null), false, null, null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, null);
    }

    public final Drawable getClockThumbnail(String str) {
        return getContext().getResources().getDrawable(R.drawable.clock_default_thumbnail, null);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public List<ClockMetadata> getClocks() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public Context getContext() {
        return this.context;
    }

    public final ClockMessageBuffers getMessageBuffers() {
        return this.messageBuffers;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public void initialize(ClockMessageBuffers clockMessageBuffers) {
        this.messageBuffers = clockMessageBuffers;
    }

    public final void setMessageBuffers(ClockMessageBuffers clockMessageBuffers) {
        this.messageBuffers = clockMessageBuffers;
    }
}
