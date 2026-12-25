package com.android.settingslib.metadata;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BundlesKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean contentEquals(android.os.Bundle r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.metadata.BundlesKt.contentEquals(android.os.Bundle, android.os.Bundle):boolean");
    }

    public static final byte[] marshallParcel(Parcelable parcelable) {
        BundlesKt$$ExternalSyntheticLambda0 bundlesKt$$ExternalSyntheticLambda0 = new BundlesKt$$ExternalSyntheticLambda0();
        bundlesKt$$ExternalSyntheticLambda0.f$0 = parcelable;
        VarHandle.storeStoreFence();
        return (byte[]) useParcel(bundlesKt$$ExternalSyntheticLambda0);
    }

    public static final Bundle unmarshallBundle(byte[] bArr) {
        return (Bundle) unmarshallParcel(bArr, Bundle.CREATOR);
    }

    public static final <T> T unmarshallParcel(byte[] bArr, Parcelable.Creator<T> creator) {
        BundlesKt$$ExternalSyntheticLambda1 bundlesKt$$ExternalSyntheticLambda1 = new BundlesKt$$ExternalSyntheticLambda1();
        bundlesKt$$ExternalSyntheticLambda1.f$0 = bArr;
        bundlesKt$$ExternalSyntheticLambda1.f$1 = creator;
        VarHandle.storeStoreFence();
        return (T) useParcel(bundlesKt$$ExternalSyntheticLambda1);
    }

    public static final <R> R useParcel(Function1 function1) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            return (R) function1.invoke(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }
}
