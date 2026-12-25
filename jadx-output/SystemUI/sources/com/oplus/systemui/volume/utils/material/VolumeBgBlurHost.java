package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface VolumeBgBlurHost {
    Context context();

    View dialogView();

    List<OplusVolumeRow> panelRows();

    View settingsButton();

    List<View> sideAccessoryHosts();

    List<OplusVolumeRow> sideRows();

    List<OplusVolumeRow> volumeRows();
}
