package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockMetadata;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ClockRegistryKt {
    private static final String KEY_TIMESTAMP = "appliedTimestamp";
    private static final Map<String, List<ClockMetadata>> KNOWN_PLUGINS = MapsKt__MapsKt.mapOf(TuplesKt.to("com.android.systemui.clocks.bignum", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("ANALOG_CLOCK_BIGNUM", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.calligraphy", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_CALLIGRAPHY", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.flex", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_FLEX", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.growth", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_GROWTH", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.handwritten", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_HANDWRITTEN", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.inflate", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_INFLATE", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.metro", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_METRO", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.numoverlap", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_NUMBEROVERLAP", false, null, 6, null))), TuplesKt.to("com.android.systemui.clocks.weather", CollectionsKt__CollectionsJVMKt.listOf(new ClockMetadata("DIGITAL_CLOCK_WEATHER", false, null, 6, null))));
    private static final String TRACE_CLOCK_CHANGE = "LOCKSCREEN_CLOCK_CHANGE";
    private static final String TRACE_STYLE_CHANGE = "LOCKSCREEN_CLOCK_STYLE_CHANGE";
}
