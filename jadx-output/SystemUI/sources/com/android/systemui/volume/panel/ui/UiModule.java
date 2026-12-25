package com.android.systemui.volume.panel.ui;

import com.android.systemui.media.dialog.MediaOutputDialogManager;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface UiModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final String provideBottomBarKey() {
            return "bottom_bar";
        }

        public final Collection<String> provideFooterComponents() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"anc", "mnc", "spatial_audio", "captioning"});
        }

        public final Collection<String> provideHeaderComponents() {
            return SetsKt__SetsJVMKt.setOf(MediaOutputDialogManager.INTERACTION_JANK_TAG);
        }
    }
}
