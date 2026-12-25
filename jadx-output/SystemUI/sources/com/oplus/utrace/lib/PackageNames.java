package com.oplus.utrace.lib;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PackageNames {
    public static final String ASSISTANT_SCREEN = "com.coloros.assistantscreen";
    public static final String LAUNCHER = "com.android.launcher";
    public static final String METIS = "com.oplus.metis";
    public static final String SCENE_SERVICE = "com.coloros.sceneservice";
    public static final String SECONDARY_HOME = "com.oplus.secondaryhome";
    public static final String SYSTEM_UI = "com.android.systemui";
    public static final String UMS = "com.oplus.pantanal.ums";
    public static final PackageNames INSTANCE = new PackageNames();
    public static final String UTRACE_MGR = "com.oplus.utrace.agent";
    private static final String[] CORE_APPS = {UTRACE_MGR, "com.oplus.pantanal.ums"};
    public static final String UTRACE_APP = "com.oplus.utrace";
    private static final String[] UTRACE_DEMO_APPS = {UTRACE_APP, UTRACE_MGR};

    public final String[] getCORE_APPS() {
        return CORE_APPS;
    }

    public final String[] getUTRACE_DEMO_APPS() {
        return UTRACE_DEMO_APPS;
    }
}
