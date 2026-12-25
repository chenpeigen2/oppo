package com.android.systemui.media.dialog;

import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaOutputAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MediaOutputAdapter f$0;
    public /* synthetic */ MediaDevice f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaOutputAdapter mediaOutputAdapter = this.f$0;
        MediaDevice mediaDevice = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        int i = MediaOutputAdapter.MediaDeviceViewHolder.$r8$clinit;
        mediaOutputAdapter.getMController().adjustVolume(mediaDevice, iIntValue);
        return Unit.INSTANCE;
    }
}
