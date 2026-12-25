package com.android.systemui.screenshot.policy;

import android.content.Context;
import com.android.systemui.screenshot.data.repository.ProfileTypeRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WorkProfilePolicy implements CapturePolicy {
    public static final Companion Companion = new Companion();
    public static final String DESKTOP_MODE_ENABLED = "enable_desktop_windowing_mode is enabled and top RootTask has WINDOWING_MODE_FREEFORM";
    public static final String NAME = "WorkProfile";
    public static final String SHADE_EXPANDED = "Notification shade is expanded";
    public static final String WORK_TASK_IS_TOP = "The top-most non-PINNED task belongs to a work profile user";
    public static final String WORK_TASK_NOT_TOP = "The top-most non-PINNED task does not belong to a work profile user";
    private final Context context;
    private final ProfileTypeRepository profileTypes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.policy.WorkProfilePolicy$check$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkProfilePolicy.this.check(null, this);
        }
    }

    public WorkProfilePolicy(ProfileTypeRepository profileTypeRepository, Context context) {
        this.profileTypes = profileTypeRepository;
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0124 -> B:46:0x0129). Please report as a decompilation issue!!! */
    @Override // com.android.systemui.screenshot.policy.CapturePolicy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object check(com.android.systemui.screenshot.data.model.DisplayContentModel r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.policy.WorkProfilePolicy.check(com.android.systemui.screenshot.data.model.DisplayContentModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
