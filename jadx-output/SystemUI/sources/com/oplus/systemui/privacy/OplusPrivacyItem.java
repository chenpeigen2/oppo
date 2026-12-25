package com.oplus.systemui.privacy;

import com.android.systemui.privacy.PrivacyApplication;
import com.android.systemui.privacy.PrivacyItem;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPrivacyItem {
    public static final Companion Companion = new Companion();
    private final PrivacyApplication application;
    private final OplusPrivacyType privacyType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusPrivacyItem copy(PrivacyItem privacyItem) {
            int nameId = privacyItem.getPrivacyType().getNameId();
            OplusPrivacyType oplusPrivacyType = OplusPrivacyType.TYPE_CAMERA;
            if (nameId == oplusPrivacyType.getNameId()) {
                return new OplusPrivacyItem(oplusPrivacyType, privacyItem.getApplication());
            }
            OplusPrivacyType oplusPrivacyType2 = OplusPrivacyType.TYPE_MICROPHONE;
            if (nameId == oplusPrivacyType2.getNameId()) {
                return new OplusPrivacyItem(oplusPrivacyType2, privacyItem.getApplication());
            }
            OplusPrivacyType oplusPrivacyType3 = OplusPrivacyType.TYPE_LOCATION;
            if (nameId == oplusPrivacyType3.getNameId()) {
                return new OplusPrivacyItem(oplusPrivacyType3, privacyItem.getApplication());
            }
            return null;
        }
    }

    public OplusPrivacyItem(OplusPrivacyType oplusPrivacyType, PrivacyApplication privacyApplication) {
        this.privacyType = oplusPrivacyType;
        this.application = privacyApplication;
    }

    public final OplusPrivacyType component1() {
        return this.privacyType;
    }

    public final PrivacyApplication component2() {
        return this.application;
    }

    public final OplusPrivacyItem copy(OplusPrivacyType oplusPrivacyType, PrivacyApplication privacyApplication) {
        return new OplusPrivacyItem(oplusPrivacyType, privacyApplication);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusPrivacyItem)) {
            return false;
        }
        OplusPrivacyItem oplusPrivacyItem = (OplusPrivacyItem) obj;
        return this.privacyType == oplusPrivacyItem.privacyType && Intrinsics.areEqual(this.application, oplusPrivacyItem.application);
    }

    public final PrivacyApplication getApplication() {
        return this.application;
    }

    public final OplusPrivacyType getPrivacyType() {
        return this.privacyType;
    }

    public final int hashCode() {
        return this.application.hashCode() + (this.privacyType.hashCode() * 31);
    }

    public String toString() {
        return "OplusPrivacyItem(privacyType=" + this.privacyType + ", application=" + this.application + ")";
    }
}
