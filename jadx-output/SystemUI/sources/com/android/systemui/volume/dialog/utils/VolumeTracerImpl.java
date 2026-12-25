package com.android.systemui.volume.dialog.utils;

import android.os.Trace;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeTracerImpl implements VolumeTracer {
    public static String getMethodName(VolumeDialogVisibilityModel volumeDialogVisibilityModel) {
        if (volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Visible) {
            return "VolumeDialog#show";
        }
        if (volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Dismissed) {
            return "VolumeDialog#dismiss";
        }
        if (volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Invisible) {
            Path$$ExternalSyntheticBUOutline0.m$1("Invisible is unsupported");
            return null;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    @Override // com.android.systemui.volume.dialog.utils.VolumeTracer
    public void traceVisibilityEnd(VolumeDialogVisibilityModel volumeDialogVisibilityModel) {
        Trace.endAsyncSection(getMethodName(volumeDialogVisibilityModel), volumeDialogVisibilityModel.hashCode());
    }

    @Override // com.android.systemui.volume.dialog.utils.VolumeTracer
    public void traceVisibilityStart(VolumeDialogVisibilityModel volumeDialogVisibilityModel) {
        Trace.beginAsyncSection(getMethodName(volumeDialogVisibilityModel), volumeDialogVisibilityModel.hashCode());
    }
}
