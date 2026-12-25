package com.android.systemui.qs.dagger;

import com.android.systemui.privacy.OplusPrivacyDialogEx;
import com.android.systemui.qs.OplusQsFragmentStartableEx;
import com.android.systemui.qs.tile.TileServicesEx;
import com.android.systemui.security.SecurityViewInteractor;
import com.android.systemui.statusbar.phone.OplusSplitShadeHeaderControllerEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface QSModuleBaseEx {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final OplusPrivacyDialogEx provideOplusPrivacyDialogEx() {
            return OplusPrivacyDialogEx.Companion.getEMPTY();
        }

        public final OplusQsFragmentStartableEx provideOplusQsFragmentStartable() {
            return new OplusQsFragmentStartableEx();
        }

        public final OplusSplitShadeHeaderControllerEx provideOplusSpitShadeHeaderController() {
            return new OplusSplitShadeHeaderControllerEx();
        }

        public final SecurityViewInteractor provideSecurityViewInteractor() {
            return SecurityViewInteractor.Companion.getEMPTY();
        }

        public final TileServicesEx provideTileServicesEx() {
            return new TileServicesEx();
        }
    }
}
