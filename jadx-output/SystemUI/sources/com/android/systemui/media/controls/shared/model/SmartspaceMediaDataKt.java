package com.android.systemui.media.controls.shared.model;

import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SmartspaceMediaDataKt {
    public static final String EXTRA_KEY_TRIGGER_RESUME = "SHOULD_TRIGGER_RESUME";
    public static final String EXTRA_KEY_TRIGGER_SOURCE = "MEDIA_RECOMMENDATION_TRIGGER_SOURCE";
    public static final String EXTRA_VALUE_TRIGGER_HEADPHONE = "HEADPHONE_CONNECTION";
    public static final String EXTRA_VALUE_TRIGGER_PERIODIC = "PERIODIC_TRIGGER";
    public static final String KEY_SMARTSPACE_APP_NAME = "KEY_SMARTSPACE_APP_NAME";
    private static final String TAG;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(SmartspaceMediaData.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public static /* synthetic */ void getKEY_SMARTSPACE_APP_NAME$annotations() {
    }
}
