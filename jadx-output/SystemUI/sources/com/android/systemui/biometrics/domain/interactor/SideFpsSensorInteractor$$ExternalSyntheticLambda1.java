package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.biometrics.domain.model.SideFpsSensorLocation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SideFpsSensorInteractor$$ExternalSyntheticLambda1 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SideFpsSensorLocation sideFpsSensorLocation = (SideFpsSensorLocation) obj;
        SideFpsSensorLocation sideFpsSensorLocation2 = (SideFpsSensorLocation) obj2;
        return Boolean.valueOf(sideFpsSensorLocation.getLeft() == sideFpsSensorLocation2.getLeft() && sideFpsSensorLocation.getTop() == sideFpsSensorLocation2.getTop() && sideFpsSensorLocation.getLength() == sideFpsSensorLocation2.getLength() && sideFpsSensorLocation.isSensorVerticalInDefaultOrientation == sideFpsSensorLocation2.isSensorVerticalInDefaultOrientation);
    }
}
