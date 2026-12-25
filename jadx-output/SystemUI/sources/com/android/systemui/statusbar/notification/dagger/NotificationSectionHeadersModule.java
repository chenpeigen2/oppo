package com.android.systemui.statusbar.notification.dagger;

import com.android.systemui.R;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import com.android.systemui.statusbar.notification.dagger.SectionHeaderControllerSubcomponent;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationSectionHeadersModule {
    public static final NotificationSectionHeadersModule INSTANCE = new NotificationSectionHeadersModule();

    public static final SectionHeaderController providesAlertingHeaderController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getHeaderController();
    }

    public static final NodeController providesAlertingHeaderNodeController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getNodeController();
    }

    public static final SectionHeaderControllerSubcomponent providesAlertingHeaderSubcomponent(Provider provider) {
        return ((SectionHeaderControllerSubcomponent.Builder) provider.get()).nodeLabel("alerting header").headerText(R.string.notification_section_header_alerting).clickIntentAction("android.settings.NOTIFICATION_SETTINGS").build();
    }

    public static final SectionHeaderController providesHighlightsHeaderController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getHeaderController();
    }

    public static final NodeController providesHighlightsHeaderNodeController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getNodeController();
    }

    public static final SectionHeaderControllerSubcomponent providesHighlightsHeaderSubcomponent(Provider provider) {
        return ((SectionHeaderControllerSubcomponent.Builder) provider.get()).nodeLabel("highlights header").clickIntentAction("android.settings.NOTIFICATION_SETTINGS").headerText(R.string.notification_section_header_highlights).build();
    }

    public static final SectionHeaderController providesIncomingHeaderController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getHeaderController();
    }

    public static final NodeController providesIncomingHeaderNodeController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getNodeController();
    }

    public static final SectionHeaderControllerSubcomponent providesIncomingHeaderSubcomponent(Provider provider) {
        return ((SectionHeaderControllerSubcomponent.Builder) provider.get()).nodeLabel("incoming header").headerText(R.string.notification_section_header_incoming).clickIntentAction("android.settings.NOTIFICATION_SETTINGS").build();
    }

    public static final SectionHeaderController providesPeopleHeaderController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getHeaderController();
    }

    public static final NodeController providesPeopleHeaderNodeController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getNodeController();
    }

    public static final SectionHeaderControllerSubcomponent providesPeopleHeaderSubcomponent(Provider provider) {
        return ((SectionHeaderControllerSubcomponent.Builder) provider.get()).nodeLabel("people header").headerText(R.string.notification_section_header_conversations).clickIntentAction("android.settings.CONVERSATION_SETTINGS").build();
    }

    public static final SectionHeaderController providesSilentHeaderController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getHeaderController();
    }

    public static final NodeController providesSilentHeaderNodeController(SectionHeaderControllerSubcomponent sectionHeaderControllerSubcomponent) {
        return sectionHeaderControllerSubcomponent.getNodeController();
    }

    public static final SectionHeaderControllerSubcomponent providesSilentHeaderSubcomponent(Provider provider) {
        return ((SectionHeaderControllerSubcomponent.Builder) provider.get()).nodeLabel("silent header").headerText(R.string.notification_section_header_gentle).clickIntentAction("android.settings.NOTIFICATION_SETTINGS").build();
    }
}
