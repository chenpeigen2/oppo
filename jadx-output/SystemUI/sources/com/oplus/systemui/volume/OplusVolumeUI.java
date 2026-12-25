package com.oplus.systemui.volume;

import android.content.Context;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.volume.VolumeDialogComponent;
import com.android.systemui.volume.VolumeUI;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import com.android.systemui.volume.shared.VolumeLogger;
import com.android.systemui.volume.ui.navigation.VolumeNavigator;
import com.oplus.systemui.opthreekey.dagger.OpThreekeyComponent;
import com.oplus.systemui.volume.subDisplay.OplusVolumeDialogComponentSubDisplay;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeUI extends VolumeUI {
    private final Context context;
    private final VolumeDialogComponent volumeDialogComponent;

    public OplusVolumeUI(Context context, VolumeDialogComponent volumeDialogComponent, OplusVolumeDialogComponentSubDisplay oplusVolumeDialogComponentSubDisplay, OpThreekeyComponent opThreekeyComponent, AudioRepository audioRepository, AudioSharingInteractor audioSharingInteractor, JavaAdapter javaAdapter, VolumeLogger volumeLogger, VolumeNavigator volumeNavigator) {
        super(context, volumeDialogComponent, audioRepository, audioSharingInteractor, javaAdapter, volumeLogger, volumeNavigator);
        this.context = context;
        this.volumeDialogComponent = volumeDialogComponent;
    }

    @Override // com.android.systemui.volume.VolumeUI, com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
    }

    public final Context getContext() {
        return this.context;
    }

    public final VolumeDialogComponent getVolumeDialogComponent() {
        return this.volumeDialogComponent;
    }
}
