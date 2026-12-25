package com.android.systemui.statusbar.notification;

import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationOnboardingAffordanceManagerModule {
    public static final NotificationOnboardingAffordanceManagerModule INSTANCE = new NotificationOnboardingAffordanceManagerModule();

    public final OnboardingAffordanceManager provideBundleAffordanceManager(SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider) {
        return new OnboardingAffordanceManager("bundle onboarding", sectionHeaderVisibilityProvider);
    }

    public final OnboardingAffordanceManager provideSummaryAffordanceManager(SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider) {
        return new OnboardingAffordanceManager("summary onboarding", sectionHeaderVisibilityProvider);
    }
}
