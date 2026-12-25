package com.android.systemui.plugins.keyguard.ui.clocks;

import android.content.Context;
import com.android.systemui.plugins.annotations.GeneratedImport;
import com.android.systemui.plugins.annotations.ProtectedInterface;
import com.android.systemui.plugins.annotations.ProtectedReturn;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@GeneratedImport.Container({@GeneratedImport(extraImport = "java.util.List"), @GeneratedImport(extraImport = "java.util.ArrayList")})
@ProtectedInterface(exTypes = {})
/* loaded from: classes3.dex */
public interface ClockProvider {
    @ProtectedReturn(statement = "return null;")
    ClockController createClock(Context context, ClockSettings clockSettings);

    @ProtectedReturn(statement = "return new ClockPickerConfig(\"\", \"\", \"\", null);")
    ClockPickerConfig getClockPickerConfig(ClockSettings clockSettings);

    @ProtectedReturn(statement = "return new ArrayList<ClockMetadata>();")
    List<ClockMetadata> getClocks();

    void initialize(ClockMessageBuffers clockMessageBuffers);
}
