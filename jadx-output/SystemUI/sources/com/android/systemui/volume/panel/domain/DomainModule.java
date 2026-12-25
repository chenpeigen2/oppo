package com.android.systemui.volume.panel.domain;

import com.android.systemui.media.dialog.MediaOutputDialogManager;
import java.util.Collection;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DomainModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final Collection<String> provideEnabledComponents() {
            return SetsKt__SetsKt.setOf((Object[]) new String[]{"anc", "mnc", "spatial_audio", "captioning", "volume_sliders", MediaOutputDialogManager.INTERACTION_JANK_TAG, "media_input", "bottom_bar"});
        }
    }
}
