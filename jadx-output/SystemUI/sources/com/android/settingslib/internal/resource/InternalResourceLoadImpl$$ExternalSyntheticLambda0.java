package com.android.settingslib.internal.resource;

import android.content.res.Resources;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class InternalResourceLoadImpl$$ExternalSyntheticLambda0 implements Function {
    public /* synthetic */ Resources f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int iIntValue;
        Object identifierByReflect;
        Resources resources = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        boolean zEquals = "styleable".equals(str);
        ChildHelper$$ExternalSyntheticOutline0.m("InternalResourceLoad", ExifInterface$$ExternalSyntheticOutline1.m("getInternalId: resType: ", str, ", resName: ", str2, ", isStyleableType: "), zEquals);
        if (zEquals) {
            iIntValue = 0;
        } else {
            iIntValue = resources.getIdentifier(str2, str, "android");
            ExifInterface$$ExternalSyntheticOutline1.m(iIntValue, "getInternalId: android: identifier: ", "InternalResourceLoad");
            if (iIntValue == 0) {
                iIntValue = resources.getIdentifier(str2, str, "com.android.internal");
                ExifInterface$$ExternalSyntheticOutline1.m(iIntValue, "getInternalId: internal: identifier: ", "InternalResourceLoad");
            }
        }
        if (iIntValue == 0 && (identifierByReflect = InternalResourceLoadImpl.getIdentifierByReflect(str2, str)) != null) {
            iIntValue = ((Integer) identifierByReflect).intValue();
            ExifInterface$$ExternalSyntheticOutline1.m(iIntValue, "getInternalId: reflect: identifier: ", "InternalResourceLoad");
        }
        return Integer.valueOf(iIntValue);
    }
}
