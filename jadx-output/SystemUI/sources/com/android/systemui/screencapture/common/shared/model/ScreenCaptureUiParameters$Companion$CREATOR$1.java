package com.android.systemui.screencapture.common.shared.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureRegion;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureUiParameters$Companion$CREATOR$1 implements Parcelable.Creator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScreenCaptureUiParameters$Companion$CREATOR$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.$r8$classId) {
            case 0:
                ClassLoader classLoader = ScreenCaptureType.class.getClassLoader();
                classLoader.getClass();
                ScreenCaptureType screenCaptureType = (ScreenCaptureType) parcel.readSerializable(classLoader, ScreenCaptureType.class);
                if (screenCaptureType == null) {
                    return null;
                }
                int iOrdinal = screenCaptureType.ordinal();
                if (iOrdinal == 0) {
                    return ScreenCaptureUiParameters.Cast.INSTANCE;
                }
                if (iOrdinal == 1) {
                    return new ScreenCaptureUiParameters.Record(parcel);
                }
                if (iOrdinal == 2) {
                    return new ScreenCaptureUiParameters.ShareScreen(parcel);
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            default:
                ClassLoader classLoader2 = com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType.class.getClassLoader();
                classLoader2.getClass();
                com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType screenCaptureType2 = (com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType) parcel.readSerializable(classLoader2, com.android.systemui.screencapture.record.largescreen.shared.model.ScreenCaptureType.class);
                ClassLoader classLoader3 = ScreenCaptureRegion.class.getClassLoader();
                classLoader3.getClass();
                return new ScreenCaptureUiParameters.Record.LargeScreenCaptureUiParameters(screenCaptureType2, (ScreenCaptureRegion) parcel.readSerializable(classLoader3, ScreenCaptureRegion.class));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.$r8$classId) {
            case 0:
                return new ScreenCaptureUiParameters[i];
            default:
                return new ScreenCaptureUiParameters.Record.LargeScreenCaptureUiParameters[i];
        }
    }
}
