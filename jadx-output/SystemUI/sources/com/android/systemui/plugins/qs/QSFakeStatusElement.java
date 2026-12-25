package com.android.systemui.plugins.qs;

import android.view.View;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes3.dex */
public interface QSFakeStatusElement {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        @Deprecated
        public static int getOffsetX(QSFakeStatusElement qSFakeStatusElement) {
            return QSFakeStatusElement.super.getOffsetX();
        }

        @Deprecated
        public static boolean shouldAnimation(QSFakeStatusElement qSFakeStatusElement) {
            return QSFakeStatusElement.super.shouldAnimation();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes6.dex */
    public @interface Type {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String FAKE_CARRIER = "fake_carrier";
        public static final String FAKE_CLOCK = "fake_clock";
        public static final String FAKE_NOTIFICATION = "fake_notification";
        public static final String FAKE_PRIVACY = "fake_pricacy";
        public static final String FAKE_STATUS = "fake_status";
        public static final String KEYGUARD_FAKE_CARRIER = "keyguard_fake_carrier";
        public static final String KEYGUARD_FAKE_STATUS = "keyguard_fake_status";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String FAKE_CARRIER = "fake_carrier";
            public static final String FAKE_CLOCK = "fake_clock";
            public static final String FAKE_NOTIFICATION = "fake_notification";
            public static final String FAKE_PRIVACY = "fake_pricacy";
            public static final String FAKE_STATUS = "fake_status";
            public static final String KEYGUARD_FAKE_CARRIER = "keyguard_fake_carrier";
            public static final String KEYGUARD_FAKE_STATUS = "keyguard_fake_status";

            private Companion() {
            }
        }
    }

    View getElementView();

    default int getOffsetX() {
        return 0;
    }

    float getRealStatusElementLocX();

    float getRealStatusElementLocY();

    int getRealStatusElementPaddingStart();

    Pair<Integer, Integer> getRealStatusElementParams();

    default boolean shouldAnimation() {
        return true;
    }
}
