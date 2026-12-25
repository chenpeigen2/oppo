package com.android.systemui.screenrecord;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.screenrecord.data.repository.ScreenRecordingPreferenceRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordingCoreStartable implements CoreStartable {
    private final ScreenRecordingPreferenceRepository screenRecordingPreferenceRepository;

    public ScreenRecordingCoreStartable(Context context) {
        this.screenRecordingPreferenceRepository = new ScreenRecordingPreferenceRepository(context);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.screenRecordingPreferenceRepository.maybeRestoreSetting();
    }
}
