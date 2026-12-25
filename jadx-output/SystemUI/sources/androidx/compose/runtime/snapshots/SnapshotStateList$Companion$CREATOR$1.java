package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SnapshotStateList$Companion$CREATOR$1 implements Parcelable.ClassLoaderCreator {
    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = SnapshotStateList$Companion$CREATOR$1.class.getClassLoader();
        }
        int i = parcel.readInt();
        SnapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0 snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0 = new SnapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0();
        snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0.f$0 = parcel;
        snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0.f$1 = classLoader;
        VarHandle.storeStoreFence();
        return SnapshotStateListKt.SnapshotStateList(i, snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new SnapshotStateList[i];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ClassLoader classLoader = SnapshotStateList$Companion$CREATOR$1.class.getClassLoader();
        int i = parcel.readInt();
        SnapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0 snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0 = new SnapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0();
        snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0.f$0 = parcel;
        snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0.f$1 = classLoader;
        VarHandle.storeStoreFence();
        return SnapshotStateListKt.SnapshotStateList(i, snapshotStateList$Companion$CREATOR$1$$ExternalSyntheticLambda0);
    }
}
