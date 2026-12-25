package com.android.systemui.mediaprojection.devicepolicy;

import android.app.admin.DevicePolicyManager;
import android.os.UserHandle;
import android.os.UserManager;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureDevicePolicyResolver {
    private final DevicePolicyManager devicePolicyManager;
    private final Lazy disallowSharingIntoManagedProfile$delegate;
    private final Lazy personalProfileScreenCaptureDisabled$delegate;
    private final UserHandle personalProfileUserHandle;
    private final UserManager userManager;
    private final Lazy workProfileScreenCaptureDisabled$delegate;
    private final UserHandle workProfileUserHandle;

    /* renamed from: $r8$lambda$A9Wp0Hn7otjzI-7paQUpre1aVNI, reason: not valid java name */
    public static boolean m6122$r8$lambda$A9Wp0Hn7otjzI7paQUpre1aVNI(ScreenCaptureDevicePolicyResolver screenCaptureDevicePolicyResolver) {
        UserHandle userHandle = screenCaptureDevicePolicyResolver.workProfileUserHandle;
        if (userHandle != null) {
            return screenCaptureDevicePolicyResolver.userManager.hasUserRestrictionForUser("no_sharing_into_profile", userHandle);
        }
        return false;
    }

    public static boolean $r8$lambda$pe2m3s4p3k9_FFoD43dfjxAbj38(ScreenCaptureDevicePolicyResolver screenCaptureDevicePolicyResolver) {
        UserHandle userHandle = screenCaptureDevicePolicyResolver.workProfileUserHandle;
        if (userHandle != null) {
            return screenCaptureDevicePolicyResolver.devicePolicyManager.getScreenCaptureDisabled(null, userHandle.getIdentifier());
        }
        return false;
    }

    public ScreenCaptureDevicePolicyResolver(DevicePolicyManager devicePolicyManager, UserManager userManager, UserHandle userHandle, UserHandle userHandle2) {
        this.devicePolicyManager = devicePolicyManager;
        this.userManager = userManager;
        this.personalProfileUserHandle = userHandle;
        this.workProfileUserHandle = userHandle2;
        ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 = new ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0(0);
        screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.personalProfileScreenCaptureDisabled$delegate = LazyKt__LazyJVMKt.lazy(screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0);
        ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda02 = new ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0(1);
        screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.workProfileScreenCaptureDisabled$delegate = LazyKt__LazyJVMKt.lazy(screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda02);
        ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda03 = new ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0(2);
        screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.disallowSharingIntoManagedProfile$delegate = LazyKt__LazyJVMKt.lazy(screenCaptureDevicePolicyResolver$$ExternalSyntheticLambda03);
    }

    private final boolean getDisallowSharingIntoManagedProfile() {
        return ((Boolean) this.disallowSharingIntoManagedProfile$delegate.getValue()).booleanValue();
    }

    private final boolean getPersonalProfileScreenCaptureDisabled() {
        return ((Boolean) this.personalProfileScreenCaptureDisabled$delegate.getValue()).booleanValue();
    }

    private final boolean getWorkProfileScreenCaptureDisabled() {
        return ((Boolean) this.workProfileScreenCaptureDisabled$delegate.getValue()).booleanValue();
    }

    public final boolean isScreenCaptureAllowed(UserHandle userHandle, UserHandle userHandle2) {
        if ((Intrinsics.areEqual(userHandle2, this.workProfileUserHandle) && getWorkProfileScreenCaptureDisabled()) || getPersonalProfileScreenCaptureDisabled()) {
            return false;
        }
        return Intrinsics.areEqual(userHandle, this.workProfileUserHandle) ? !getWorkProfileScreenCaptureDisabled() : ((Intrinsics.areEqual(userHandle2, this.workProfileUserHandle) && getDisallowSharingIntoManagedProfile()) || getPersonalProfileScreenCaptureDisabled()) ? false : true;
    }

    public final boolean isScreenCaptureCompletelyDisabled(UserHandle userHandle) {
        UserHandle userHandle2 = this.workProfileUserHandle;
        return (userHandle2 == null || !isScreenCaptureAllowed(userHandle2, userHandle)) && !isScreenCaptureAllowed(this.personalProfileUserHandle, userHandle);
    }
}
