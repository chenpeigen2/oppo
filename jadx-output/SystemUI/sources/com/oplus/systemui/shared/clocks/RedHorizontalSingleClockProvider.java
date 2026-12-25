package com.oplus.systemui.shared.clocks;

import android.content.Context;
import android.view.LayoutInflater;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class RedHorizontalSingleClockProvider extends OplusClockProvider {
    private final SysuiColorExtractor colorExtractor;
    private final Context context;
    private final LayoutInflater layoutInflater;

    public RedHorizontalSingleClockProvider(Context context, LayoutInflater layoutInflater, SysuiColorExtractor sysuiColorExtractor) {
        super(context);
        this.context = context;
        this.layoutInflater = layoutInflater;
        this.colorExtractor = sysuiColorExtractor;
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockProvider, com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public ClockController createClock(Context context, ClockSettings clockSettings) {
        return new RedHorizontalSingleClockController(getContext(), this.layoutInflater, this.colorExtractor);
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockProvider, com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public List<ClockMetadata> getClocks() {
        return CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata(RedHorizontalSingleClockProvider.class.getName(), false, null, 6, null));
    }

    public final SysuiColorExtractor getColorExtractor() {
        return this.colorExtractor;
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockProvider
    public Context getContext() {
        return this.context;
    }

    public final LayoutInflater getLayoutInflater() {
        return this.layoutInflater;
    }
}
