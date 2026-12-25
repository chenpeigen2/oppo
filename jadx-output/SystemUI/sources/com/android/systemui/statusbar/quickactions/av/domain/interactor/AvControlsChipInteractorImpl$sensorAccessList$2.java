package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AvControlsChipInteractorImpl$sensorAccessList$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AvControlsChipInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvControlsChipInteractorImpl$sensorAccessList$2(AvControlsChipInteractorImpl avControlsChipInteractorImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = avControlsChipInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AvControlsChipInteractorImpl$sensorAccessList$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AvControlsChipInteractorImpl$sensorAccessList$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r1 = 0
            if (r0 != 0) goto Lb5
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl r11 = r10.this$0
            android.permission.PermissionManager r11 = com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl.access$getPermissionManager$p(r11)
            r0 = 0
            java.util.List r11 = r11.getIndicatorAppOpUsageData(r0)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl r10 = r10.this$0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r11 = r11.iterator()
        L23:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto Lb4
            java.lang.Object r3 = r11.next()
            android.permission.PermissionGroupUsage r3 = (android.permission.PermissionGroupUsage) r3
            java.lang.String r4 = r3.getPermissionGroupName()
            int r5 = r4.hashCode()
            r6 = -1140935117(0xffffffffbbfeb633, float:-0.0077731847)
            if (r5 == r6) goto L4e
            r6 = 1581272376(0x5e404d38, float:3.4641983E18)
            if (r5 == r6) goto L42
            goto L59
        L42:
            java.lang.String r5 = "android.permission-group.MICROPHONE"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4b
            goto L59
        L4b:
            com.android.systemui.statusbar.quickactions.av.shared.model.Sensor r4 = com.android.systemui.statusbar.quickactions.av.shared.model.Sensor.MICROPHONE
            goto L5a
        L4e:
            java.lang.String r5 = "android.permission-group.CAMERA"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L59
            com.android.systemui.statusbar.quickactions.av.shared.model.Sensor r4 = com.android.systemui.statusbar.quickactions.av.shared.model.Sensor.CAMERA
            goto L5a
        L59:
            r4 = r1
        L5a:
            if (r4 != 0) goto L5e
            r7 = r1
            goto Lad
        L5e:
            java.lang.String r5 = r3.getPackageName()
            com.android.systemui.notifications.content.icon.AppIconProvider r6 = com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl.access$getAppIconProvider$p(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            java.lang.String r7 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            com.android.systemui.user.domain.interactor.SelectedUserInteractor r8 = com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl.access$getSelectedUserInteractor$p(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            int r8 = r8.getSelectedUserId()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            android.os.UserHandle r8 = android.os.UserHandle.of(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            java.lang.String r9 = "AvControlsChipInteractor"
            android.graphics.drawable.Drawable r6 = r6.getOrFetchAppIcon(r7, r8, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7d
            goto L7e
        L7d:
            r6 = r1
        L7e:
            boolean r7 = r3.isPhoneCall()
            if (r7 != 0) goto La4
            android.content.pm.PackageManager r7 = com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl.access$getPackageManager$p(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
            java.lang.String r8 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
            int r9 = r3.getUid()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
            int r9 = android.os.UserHandle.getUserId(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
            android.content.pm.ApplicationInfo r7 = r7.getApplicationInfoAsUser(r8, r0, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
            android.content.pm.PackageManager r8 = com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl.access$getPackageManager$p(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
            java.lang.CharSequence r7 = r7.loadLabel(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
            java.lang.String r5 = r7.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> La4
        La4:
            com.android.systemui.statusbar.quickactions.av.shared.model.SensorAccess r7 = new com.android.systemui.statusbar.quickactions.av.shared.model.SensorAccess
            java.lang.String r3 = r3.getPackageName()
            r7.<init>(r3, r5, r4, r6)
        Lad:
            if (r7 == 0) goto L23
            r2.add(r7)
            goto L23
        Lb4:
            return r2
        Lb5:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractorImpl$sensorAccessList$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
