package com.android.wm.shell.desktopmode.education;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import com.android.wm.shell.R;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.desktopmode.education.data.WindowingEducationProto;
import com.android.wm.shell.transition.FocusTransitionObserver;
import java.time.Duration;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppToWebEducationFilter {
    private static final int MAXIMUM_TIMES_EDUCATION_SHOWN = 2;
    private final AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository;
    private final AppToWebRepository appToWebRepository;
    private final Context context;
    private final FocusTransitionObserver focusTransitionObserver;
    public static final Companion Companion = new Companion(null);
    private static final boolean REMOVE_APP_TO_WEB_EDUCATION_LIMIT = SystemProperties.getBoolean("persist.wm.debug.remove_app_to_web_education_limit_for_testing", false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationFilter$shouldShowAppToWebEducation$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppToWebEducationFilter.this.shouldShowAppToWebEducation(null, this);
        }
    }

    public AppToWebEducationFilter(Context context, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, AppToWebRepository appToWebRepository, FocusTransitionObserver focusTransitionObserver) {
        this.context = context;
        this.appToWebEducationDatastoreRepository = appToWebEducationDatastoreRepository;
        this.appToWebRepository = appToWebRepository;
        this.focusTransitionObserver = focusTransitionObserver;
    }

    private final Duration convertIntegerResourceToDuration(int i) {
        return Duration.ofSeconds(this.context.getResources().getInteger(i));
    }

    private final ActivityManager.RunningTaskInfo getTaskInfo(CaptionState captionState) {
        ActivityManager.RunningTaskInfo taskInfo = captionState.getTaskInfo();
        if (taskInfo != null) {
            return taskInfo;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(" Expected non-null task info");
        return null;
    }

    private final boolean hasSufficientTimeSinceSetup() {
        return Duration.ofMillis(SystemClock.elapsedRealtime()).compareTo(convertIntegerResourceToDuration(R.integer.desktop_windowing_education_required_time_since_setup_seconds)) > 0;
    }

    private final boolean isAppToWebEducationRequested(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.appToWebRepository.updateAppToWebEducationRequestTimestamp(runningTaskInfo.taskId, runningTaskInfo.topActivityRequestOpenInBrowserEducationTimestamp);
    }

    private final boolean isBrowserApp(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName = runningTaskInfo.baseActivity;
        if (componentName == null) {
            return false;
        }
        return AppToWebUtils.isBrowserApp(this.context, componentName.getPackageName(), runningTaskInfo.userId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isBrowserSessionAvailable(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        return this.appToWebRepository.isBrowserSessionAvailable(runningTaskInfo, continuation);
    }

    private final boolean isCapturedLinkAvailable(int i) {
        return this.appToWebRepository.isCapturedLinkAvailable(i);
    }

    private final boolean isCompatUiEducationShowing() {
        return Settings.Secure.getInt(this.context.getContentResolver(), "compat_ui_education_showing", 0) == 1;
    }

    private final boolean isFeatureUsedBefore(WindowingEducationProto windowingEducationProto) {
        return windowingEducationProto.hasFeatureUsedTimestampMillis();
    }

    private final boolean isFocusAppInAllowlist(String str) {
        return ArraysKt___ArraysKt.contains(this.context.getResources().getStringArray(R.array.desktop_windowing_app_to_web_education_allowlist_apps), str);
    }

    private final boolean isOtherEducationShowing() {
        return isTaskbarEducationShowing() || isCompatUiEducationShowing();
    }

    private final boolean isTaskbarEducationShowing() {
        return Settings.Secure.getInt(this.context.getContentResolver(), "launcher_taskbar_education_showing", 0) == 1;
    }

    public final boolean isEducationViewLimitReached(WindowingEducationProto windowingEducationProto) {
        return !REMOVE_APP_TO_WEB_EDUCATION_LIMIT && windowingEducationProto.getAppToWebEducation().getEducationShownCount() >= 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x011f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object shouldShowAppToWebEducation(com.android.wm.shell.desktopmode.CaptionState r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationFilter.shouldShowAppToWebEducation(com.android.wm.shell.desktopmode.CaptionState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
