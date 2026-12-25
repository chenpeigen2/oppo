package com.oplus.systemui.statusbar.phone.dagger;

import com.android.systemui.statusbar.policy.ShouldShowForDisplay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface PerDisplayStatusBarReferenceModuleExImpl {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final ShouldShowForDisplay provideShouldShowForDisplay(int i) {
            return new ShouldShowForDisplay(i);
        }
    }
}
