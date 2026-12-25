package com.coui.appcompat.seekbar.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.coui.appcompat.seekbar.core.COUISeekBarCore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUISeekBarCore$SavedState$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public COUISeekBarCore.SavedState createFromParcel(Parcel parcel) {
        COUISeekBarCore.SavedState savedState = new COUISeekBarCore.SavedState(parcel);
        savedState.mSaveProgress = parcel.readInt();
        savedState.mSaveInteractionMin = parcel.readInt();
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public COUISeekBarCore.SavedState[] newArray(int i) {
        return new COUISeekBarCore.SavedState[i];
    }
}
