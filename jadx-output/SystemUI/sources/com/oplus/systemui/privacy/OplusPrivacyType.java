package com.oplus.systemui.privacy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPrivacyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OplusPrivacyType[] $VALUES;
    public static final OplusPrivacyType TYPE_CAMERA;
    public static final OplusPrivacyType TYPE_LOCATION;
    public static final OplusPrivacyType TYPE_MICROPHONE;
    private final int iconId;
    private final int nameId;

    static {
        OplusPrivacyType oplusPrivacyType = new OplusPrivacyType("TYPE_CAMERA", 0, R.string.privacy_type_camera, R.drawable.privacy_icon_camera);
        TYPE_CAMERA = oplusPrivacyType;
        OplusPrivacyType oplusPrivacyType2 = new OplusPrivacyType("TYPE_MICROPHONE", 1, R.string.privacy_type_microphone, R.drawable.privacy_icon_microphone);
        TYPE_MICROPHONE = oplusPrivacyType2;
        OplusPrivacyType oplusPrivacyType3 = new OplusPrivacyType("TYPE_LOCATION", 2, R.string.privacy_type_location, R.drawable.privcay_icon_location);
        TYPE_LOCATION = oplusPrivacyType3;
        OplusPrivacyType[] oplusPrivacyTypeArr = {oplusPrivacyType, oplusPrivacyType2, oplusPrivacyType3};
        $VALUES = oplusPrivacyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oplusPrivacyTypeArr);
    }

    public OplusPrivacyType(String str, int i, int i2, int i3) {
        this.nameId = i2;
        this.iconId = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OplusPrivacyType valueOf(String str) {
        return (OplusPrivacyType) Enum.valueOf(OplusPrivacyType.class, str);
    }

    public static OplusPrivacyType[] values() {
        return (OplusPrivacyType[]) $VALUES.clone();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final Drawable getIcon(Context context) {
        return context.getResources().getDrawable(this.iconId, context.getTheme());
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final String getName(Context context) {
        return context.getResources().getString(this.nameId);
    }

    public final int getNameId() {
        return this.nameId;
    }
}
