package com.android.systemui.statusbar.phone.fragment.dagger;

import android.content.Context;
import com.android.systemui.statusbar.phone.OplusPhoneStatusBarViewTouchHandlerEx;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface OplusHomeStatusBarExModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final OplusHomeStatusBarExInitializer provideOplusHomeStatusBarExInitializer() {
            return new OplusHomeStatusBarExInitializer();
        }

        public final OplusPhoneStatusBarViewTouchHandlerEx provideOplusPhoneStatusBarViewTouchHandlerEx() {
            return new OplusPhoneStatusBarViewTouchHandlerEx();
        }

        public final PhoneStatusBarViewEx providePhoneStatusBarViewEx(Context context) {
            return new PhoneStatusBarViewEx(context);
        }
    }
}
