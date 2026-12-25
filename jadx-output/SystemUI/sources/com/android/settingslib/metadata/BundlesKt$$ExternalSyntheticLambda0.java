package com.android.settingslib.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BundlesKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Parcelable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Parcel parcel = (Parcel) obj;
        this.f$0.writeToParcel(parcel, 0);
        return parcel.marshall();
    }
}
