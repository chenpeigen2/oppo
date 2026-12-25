package com.android.wm.shell.desktopmode.education.data;

import com.android.wm.shell.desktopmode.education.data.WindowingEducationProto;
import com.google.protobuf.MessageLiteOrBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WindowingEducationProtoOrBuilder extends MessageLiteOrBuilder {
    WindowingEducationProto.AppHandleEducation getAppHandleEducation();

    long getAppHandleHintUsedTimestampMillis();

    long getAppHandleHintViewedTimestampMillis();

    WindowingEducationProto.AppToWebEducation getAppToWebEducation();

    WindowingEducationProto.EducationDataCase getEducationDataCase();

    @Deprecated
    long getEducationViewedTimestampMillis();

    long getEnterDesktopModeHintViewedTimestampMillis();

    long getExitDesktopModeHintViewedTimestampMillis();

    @Deprecated
    long getFeatureUsedTimestampMillis();

    boolean hasAppHandleEducation();

    boolean hasAppHandleHintUsedTimestampMillis();

    boolean hasAppHandleHintViewedTimestampMillis();

    boolean hasAppToWebEducation();

    @Deprecated
    boolean hasEducationViewedTimestampMillis();

    boolean hasEnterDesktopModeHintViewedTimestampMillis();

    boolean hasExitDesktopModeHintViewedTimestampMillis();

    @Deprecated
    boolean hasFeatureUsedTimestampMillis();
}
