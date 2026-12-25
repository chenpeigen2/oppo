package com.android.systemui.volume.dialog.dagger.module;

import com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder;
import com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder;
import com.android.systemui.volume.dialog.settings.ui.binder.VolumeDialogSettingsButtonViewBinder;
import com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlidersViewBinder;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final List<ViewBinder> provideViewBinders(VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder, VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, VolumeDialogSettingsButtonViewBinder volumeDialogSettingsButtonViewBinder, VolumeDialogCaptionsButtonViewBinder volumeDialogCaptionsButtonViewBinder) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ViewBinder[]{volumeDialogSlidersViewBinder, volumeDialogRingerViewBinder, volumeDialogSettingsButtonViewBinder, volumeDialogCaptionsButtonViewBinder});
        }
    }
}
