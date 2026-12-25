package com.oplus.systemui.privacy;

import com.android.systemui.R;
import com.android.systemui.privacy.PrivacyType;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class OplusPrivacyConfigKind {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OplusPrivacyConfigKind[] $VALUES;
    public static final OplusPrivacyConfigKind CAMERA;
    public static final Companion Companion;
    public static final OplusPrivacyConfigKind LOCATION;
    public static final OplusPrivacyConfigKind MEDIA_PROJECTION;
    public static final OplusPrivacyConfigKind MICROPHONE;
    public static final OplusPrivacyConfigKind NONE;
    private final int locationFillColorRes;
    private final int microphoneFillColorRes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusPrivacyConfigKind fromPrivacyType(PrivacyType privacyType) {
            int iOrdinal = privacyType.ordinal();
            if (iOrdinal == 0) {
                return OplusPrivacyConfigKind.CAMERA;
            }
            if (iOrdinal == 1) {
                return OplusPrivacyConfigKind.MICROPHONE;
            }
            if (iOrdinal == 2) {
                return OplusPrivacyConfigKind.LOCATION;
            }
            if (iOrdinal == 3) {
                return OplusPrivacyConfigKind.MEDIA_PROJECTION;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    static {
        OplusPrivacyConfigKind oplusPrivacyConfigKind = new OplusPrivacyConfigKind("CAMERA", 0, 3);
        CAMERA = oplusPrivacyConfigKind;
        OplusPrivacyConfigKind oplusPrivacyConfigKind2 = new OplusPrivacyConfigKind("MICROPHONE", 1, 2);
        MICROPHONE = oplusPrivacyConfigKind2;
        OplusPrivacyConfigKind oplusPrivacyConfigKind3 = new OplusPrivacyConfigKind("LOCATION", 2, 1);
        LOCATION = oplusPrivacyConfigKind3;
        OplusPrivacyConfigKind oplusPrivacyConfigKind4 = new OplusPrivacyConfigKind("MEDIA_PROJECTION", 3, 3);
        MEDIA_PROJECTION = oplusPrivacyConfigKind4;
        OplusPrivacyConfigKind oplusPrivacyConfigKind5 = new OplusPrivacyConfigKind("NONE", 4, 3);
        NONE = oplusPrivacyConfigKind5;
        OplusPrivacyConfigKind[] oplusPrivacyConfigKindArr = {oplusPrivacyConfigKind, oplusPrivacyConfigKind2, oplusPrivacyConfigKind3, oplusPrivacyConfigKind4, oplusPrivacyConfigKind5};
        $VALUES = oplusPrivacyConfigKindArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oplusPrivacyConfigKindArr);
        Companion = new Companion();
    }

    public OplusPrivacyConfigKind(String str, int i, int i2) {
        int i3 = i2 & 1;
        int i4 = R.color.privacy_chip_background;
        int i5 = i3 != 0 ? R.color.privacy_chip_background : R.color.privacy_chip_microphone_background;
        i4 = (i2 & 2) == 0 ? R.color.privacy_chip_location_only_background : i4;
        this.microphoneFillColorRes = i5;
        this.locationFillColorRes = i4;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OplusPrivacyConfigKind valueOf(String str) {
        return (OplusPrivacyConfigKind) Enum.valueOf(OplusPrivacyConfigKind.class, str);
    }

    public static OplusPrivacyConfigKind[] values() {
        return (OplusPrivacyConfigKind[]) $VALUES.clone();
    }

    public final int fillColorRes() {
        int iOrdinal = ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? R.color.privacy_chip_background : this.locationFillColorRes : this.microphoneFillColorRes;
    }

    public final int getLocationFillColorRes() {
        return this.locationFillColorRes;
    }

    public final int getMicrophoneFillColorRes() {
        return this.microphoneFillColorRes;
    }
}
