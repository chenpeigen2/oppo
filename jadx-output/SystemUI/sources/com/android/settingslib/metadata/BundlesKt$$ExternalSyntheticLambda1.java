package com.android.settingslib.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BundlesKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ byte[] f$0;
    public /* synthetic */ Parcelable.Creator f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte[] bArr = this.f$0;
        Parcelable.Creator creator = this.f$1;
        Parcel parcel = (Parcel) obj;
        parcel.unmarshall(bArr, 0, bArr.length);
        parcel.setDataPosition(0);
        return creator.createFromParcel(parcel);
    }
}
