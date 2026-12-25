package com.oplus.systemui.notification.notificationcenter.antivoyeur;

import com.oplus.systemui.notification.notificationcenter.antivoyeur.UriProviderObserver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AonConfigMangerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AonConfigMangerImpl f$0;

    public /* synthetic */ AonConfigMangerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AonConfigMangerImpl aonConfigMangerImpl = this.f$0;
        switch (i) {
            case 0:
                UriProviderObserver.Companion companion = UriProviderObserver.Companion;
                AonConfigMangerImpl$$ExternalSyntheticLambda3 aonConfigMangerImpl$$ExternalSyntheticLambda3 = new AonConfigMangerImpl$$ExternalSyntheticLambda3(2);
                aonConfigMangerImpl$$ExternalSyntheticLambda3.f$0 = aonConfigMangerImpl;
                VarHandle.storeStoreFence();
                return companion.createFaceForEncryptAppObserver(aonConfigMangerImpl$$ExternalSyntheticLambda3);
            case 1:
                UriProviderObserver.Companion companion2 = UriProviderObserver.Companion;
                AonConfigMangerImpl$$ExternalSyntheticLambda3 aonConfigMangerImpl$$ExternalSyntheticLambda32 = new AonConfigMangerImpl$$ExternalSyntheticLambda3(1);
                aonConfigMangerImpl$$ExternalSyntheticLambda32.f$0 = aonConfigMangerImpl;
                VarHandle.storeStoreFence();
                return companion2.createEncryptAppsObserver(aonConfigMangerImpl$$ExternalSyntheticLambda32);
            default:
                UriProviderObserver.Companion companion3 = UriProviderObserver.Companion;
                AonConfigMangerImpl$$ExternalSyntheticLambda3 aonConfigMangerImpl$$ExternalSyntheticLambda33 = new AonConfigMangerImpl$$ExternalSyntheticLambda3(0);
                aonConfigMangerImpl$$ExternalSyntheticLambda33.f$0 = aonConfigMangerImpl;
                VarHandle.storeStoreFence();
                return companion3.createFaceEnrollObserver(aonConfigMangerImpl$$ExternalSyntheticLambda33);
        }
    }
}
