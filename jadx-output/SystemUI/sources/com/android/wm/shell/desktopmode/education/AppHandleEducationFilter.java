package com.android.wm.shell.desktopmode.education;

import android.app.ActivityManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.SystemClock;
import android.provider.Settings;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import com.android.wm.shell.desktopmode.education.data.WindowingEducationProto;
import java.time.Duration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppHandleEducationFilter {
    private final AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository;
    private final Context context;
    private final UsageStatsManager usageStatsManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$getAndCacheAppUsageStats$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppHandleEducationFilter.this.getAndCacheAppUsageStats(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$hasMinAppUsage$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C18761(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppHandleEducationFilter.this.hasMinAppUsage(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$shouldShowDesktopModeEducation$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppHandleEducationFilter.this.shouldShowDesktopModeEducation((ActivityManager.RunningTaskInfo) null, this);
        }
    }

    public AppHandleEducationFilter(Context context, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository) {
        this.context = context;
        this.appHandleEducationDatastoreRepository = appHandleEducationDatastoreRepository;
        this.usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
    }

    private final Duration convertIntegerResourceToDuration(int i) {
        return Duration.ofSeconds(this.context.getResources().getInteger(i));
    }

    private final Duration currentTimeInDuration() {
        return Duration.ofMillis(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAndCacheAppUsageStats(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$getAndCacheAppUsageStats$1 r0 = (com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$getAndCacheAppUsageStats$1 r0 = new com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$getAndCacheAppUsageStats$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r0 = r0.L$0
            java.time.Duration r0 = (java.time.Duration) r0
            kotlin.ResultKt.throwOnFailure(r6)
            return r5
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            java.time.Duration r6 = r5.currentTimeInDuration()
            java.util.Map r2 = r5.queryAppUsageStats()
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository r5 = r5.appHandleEducationDatastoreRepository
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r4
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r5 = r5.updateAppUsageStats(r2, r6, r0)
            if (r5 != r1) goto L56
            return r1
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.getAndCacheAppUsageStats(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hasMinAppUsage(com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.C18761
            if (r0 == 0) goto L13
            r0 = r7
            com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$hasMinAppUsage$1 r0 = (com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.C18761) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$hasMinAppUsage$1 r0 = new com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$hasMinAppUsage$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.L$0
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r5 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L32:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r7
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r4.launchCountByPackageName(r5, r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r5 = r7.get(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            r6 = 0
            if (r5 == 0) goto L5d
            int r5 = r5.intValue()
            goto L5e
        L5d:
            r5 = r6
        L5e:
            android.content.Context r4 = r4.context
            android.content.res.Resources r4 = r4.getResources()
            int r7 = com.android.wm.shell.R.integer.desktop_windowing_education_min_app_launch_count
            int r4 = r4.getInteger(r7)
            if (r5 < r4) goto L6d
            goto L6e
        L6d:
            r3 = r6
        L6e:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.hasMinAppUsage(com.android.wm.shell.desktopmode.education.data.WindowingEducationProto, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean hasSufficientTimeSinceSetup() {
        return Duration.ofMillis(SystemClock.elapsedRealtime()).compareTo(convertIntegerResourceToDuration(R.integer.desktop_windowing_education_required_time_since_setup_seconds)) > 0;
    }

    private final boolean isAppUsageCacheStale(WindowingEducationProto windowingEducationProto) {
        return currentTimeInDuration().minus(Duration.ofMillis(windowingEducationProto.getAppHandleEducation().getAppUsageStatsLastUpdateTimestampMillis())).compareTo(convertIntegerResourceToDuration(R.integer.desktop_windowing_education_app_usage_cache_interval_seconds)) > 0;
    }

    private final boolean isFocusAppInAllowlist(String str) {
        return ArraysKt___ArraysKt.contains(this.context.getResources().getStringArray(R.array.desktop_windowing_app_handle_education_allowlist_apps), str);
    }

    private final boolean isOtherEducationShowing() {
        return isTaskbarEducationShowing();
    }

    private final boolean isTaskbarEducationShowing() {
        return Settings.Secure.getInt(this.context.getContentResolver(), "launcher_taskbar_education_showing", 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchCountByPackageName(WindowingEducationProto windowingEducationProto, Continuation continuation) {
        if (isAppUsageCacheStale(windowingEducationProto)) {
            return getAndCacheAppUsageStats(continuation);
        }
        Map<String, Integer> appUsageStatsMap = windowingEducationProto.getAppHandleEducation().getAppUsageStatsMap();
        appUsageStatsMap.getClass();
        return appUsageStatsMap;
    }

    private final Map<String, Integer> queryAppUsageStats() {
        Duration durationCurrentTimeInDuration = currentTimeInDuration();
        Map<String, UsageStats> mapQueryAndAggregateUsageStats = this.usageStatsManager.queryAndAggregateUsageStats(durationCurrentTimeInDuration.minus(convertIntegerResourceToDuration(R.integer.desktop_windowing_education_app_launch_interval_seconds)).toMillis(), durationCurrentTimeInDuration.toMillis());
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapQueryAndAggregateUsageStats.size()));
        Iterator<T> it = mapQueryAndAggregateUsageStats.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), Integer.valueOf(((UsageStats) entry.getValue()).getAppLaunchCount()));
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object shouldShowDesktopModeEducation(android.app.ActivityManager.RunningTaskInfo r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r10
            com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$shouldShowDesktopModeEducation$3 r0 = (com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$shouldShowDesktopModeEducation$3 r0 = new com.android.wm.shell.desktopmode.education.AppHandleEducationFilter$shouldShowDesktopModeEducation$3
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L40
            if (r2 != r4) goto L39
            java.lang.Object r8 = r0.L$2
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r8 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r8
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r8 = r0.L$0
            android.app.ActivityManager$RunningTaskInfo r8 = (android.app.ActivityManager.RunningTaskInfo) r8
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L39:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L40:
            java.lang.Object r9 = r0.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r2 = r0.L$0
            android.app.ActivityManager$RunningTaskInfo r2 = (android.app.ActivityManager.RunningTaskInfo) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7c
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.wm.shell.desktopmode.education.AppHandleEducationController$Companion r10 = com.android.wm.shell.desktopmode.education.AppHandleEducationController.Companion
            boolean r10 = r10.getFORCE_SHOW_DESKTOP_MODE_EDUCATION()
            if (r10 == 0) goto L5c
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r8
        L5c:
            android.content.pm.ActivityInfo r10 = r9.topActivityInfo
            if (r10 == 0) goto Lb1
            java.lang.String r10 = r10.packageName
            if (r10 != 0) goto L65
            goto Lb1
        L65:
            com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository r2 = r8.appHandleEducationDatastoreRepository
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r6
            r0.L$1 = r10
            r0.label = r5
            java.lang.Object r2 = r2.windowingEducationProto(r0)
            if (r2 != r1) goto L78
            goto Laa
        L78:
            r7 = r2
            r2 = r9
            r9 = r10
            r10 = r7
        L7c:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r10 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r10
            boolean r5 = r8.isFocusAppInAllowlist(r9)
            if (r5 == 0) goto Lac
            boolean r5 = r8.isOtherEducationShowing()
            if (r5 != 0) goto Lac
            boolean r5 = r8.hasSufficientTimeSinceSetup()
            if (r5 == 0) goto Lac
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$2 = r2
            r0.label = r4
            java.lang.Object r8 = r8.hasMinAppUsage(r10, r9, r0)
            if (r8 != r1) goto Lab
        Laa:
            return r1
        Lab:
            return r8
        Lac:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r8
        Lb1:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppHandleEducationFilter.shouldShowDesktopModeEducation(android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object shouldShowDesktopModeEducation(CaptionState.AppHandle appHandle, Continuation continuation) {
        return shouldShowDesktopModeEducation(appHandle.getRunningTaskInfo(), continuation);
    }

    public final Object shouldShowDesktopModeEducation(CaptionState.AppHeader appHeader, Continuation continuation) {
        return shouldShowDesktopModeEducation(appHeader.getRunningTaskInfo(), continuation);
    }
}
